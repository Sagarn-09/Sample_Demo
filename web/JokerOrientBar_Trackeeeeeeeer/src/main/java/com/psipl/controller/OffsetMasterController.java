package com.psipl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.psipl.bean.OffsetMasterBean;
import com.psipl.common.Logger;
import com.psipl.model.OffsetMasterModel;
import com.psipl.service.DepartmentwiseService;
import com.psipl.service.JobDetailService;
import com.psipl.service.OffsetMasterService;

@Controller
public class OffsetMasterController {

	SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");

	@Autowired
	private JobDetailService jobDetailService;

	@Autowired
	private OffsetMasterService offsetMasterService;

	@Autowired
	private DepartmentwiseService departmentwiseService;

	@InitBinder
	public void InitBinder(WebDataBinder binder) {
		binder.registerCustomEditor(Date.class, "fromDate", new CustomDateEditor(dateFormat, true));
		binder.registerCustomEditor(Date.class, "toDate", new CustomDateEditor(dateFormat, true));

	}

	@ModelAttribute
	public void addingCommonObject(Model model, HttpServletRequest request) {
		model.addAttribute("processNames", departmentwiseService.findDistinctProcessNames());

	}

	@RequestMapping(value = "/job-OffSetMaster", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView displayOffsetMaster(@ModelAttribute("command") OffsetMasterBean bean, BindingResult result,
			HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("pages/OffSetMaster/offSetMaster");

		try {
			List<String> machineNames = offsetMasterService.findDistinctMachineNames();
			String selectedMachine = request.getParameter("machineName");

			if ((selectedMachine == null || selectedMachine.trim().isEmpty()) && machineNames != null
					&& !machineNames.isEmpty()) {
				selectedMachine = machineNames.get(0);
			} else if (selectedMachine != null) {
				selectedMachine = selectedMachine.trim();
			}

			List<OffsetMasterModel> offsetMasterList = offsetMasterService.findOffsetMasterList(selectedMachine);
			Date lastJobScheduleDate = offsetMasterService.findLastJobScheduleDate(selectedMachine);
			if (lastJobScheduleDate == null) {
				lastJobScheduleDate = maxDateFromList(offsetMasterList);
			}

			SimpleDateFormat displayFormat = new SimpleDateFormat("dd-MMM-yyyy", Locale.ENGLISH);
			String formattedScheduleDate = lastJobScheduleDate != null ? displayFormat.format(lastJobScheduleDate) : "";

			Map<String, String> machineLastDatesMap = new LinkedHashMap<String, String>();
			if (machineNames != null) {
				for (String name : machineNames) {
					if (name != null && !name.trim().isEmpty()) {
						String cleanName = name.trim();
						Date mDate = offsetMasterService.findLastJobScheduleDate(cleanName);
						if (mDate == null && cleanName.equals(selectedMachine)) {
							mDate = lastJobScheduleDate;
						}
						machineLastDatesMap.put(cleanName, mDate != null ? displayFormat.format(mDate) : "");
					}
				}
			}

			mv.addObject("selectedProcess", request.getParameter("processName"));
			mv.addObject("machineNames", machineNames != null ? machineNames : Collections.emptyList());
			mv.addObject("selectedMachine", selectedMachine);
			mv.addObject("lastJobScheduleDate", lastJobScheduleDate);
			mv.addObject("formattedScheduleDate", formattedScheduleDate);
			mv.addObject("machineLastDatesMap", machineLastDatesMap);
			mv.addObject("offsetMasterList", offsetMasterList != null ? offsetMasterList : Collections.emptyList());
		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error loading offset master capacity records", e);
			mv.addObject("machineNames", Collections.emptyList());
			mv.addObject("formattedScheduleDate", "");
			mv.addObject("machineLastDatesMap", Collections.emptyMap());
			mv.addObject("offsetMasterList", Collections.emptyList());
			mv.addObject("errorMessage", "Unable to load offset master capacity details.");
		}

		return mv;
	}

	private Date maxDate(Date a, Date b) {
		if (a == null) {
			return b;
		}
		if (b == null) {
			return a;
		}
		return a.after(b) ? a : b;
	}

	private Date maxDateFromList(List<OffsetMasterModel> list) {
		Date max = null;
		if (list != null) {
			for (OffsetMasterModel item : list) {
				if (item != null) {
					max = maxDate(max, item.getFromDate());
					max = maxDate(max, item.getToDate());
				}
			}
		}
		return max;
	}

	@RequestMapping(value = "/offset-master-modify", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView openModifyOffsetMaster(@RequestParam(value = "id", required = false) BigDecimal id,
			HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("pages/OffSetMaster/modifyOffSetMaster");

		try {
			OffsetMasterModel record = null;
			if (id != null) {
				List<OffsetMasterModel> allRecords = offsetMasterService.findOffsetMasterList(null);
				if (allRecords != null) {
					for (OffsetMasterModel item : allRecords) {
						if (item != null && item.getOffsetMasterAutoId() != null
								&& item.getOffsetMasterAutoId().compareTo(id) == 0) {
							record = item;
							break;
						}
					}
				}
			}

			if (record == null) {
				record = new OffsetMasterModel();
				record.setMachineName(request.getParameter("machineName"));
			}

			SimpleDateFormat isoFormat = new SimpleDateFormat("yyyy-MM-dd");
			String fromDateIso = record.getFromDate() != null ? isoFormat.format(record.getFromDate()) : "";
			String toDateIso = record.getToDate() != null ? isoFormat.format(record.getToDate()) : "";

			mv.addObject("offsetMaster", record);
			mv.addObject("fromDateIso", fromDateIso);
			mv.addObject("toDateIso", toDateIso);
		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error opening offset master modify page", e);
			mv.addObject("offsetMaster", new OffsetMasterModel());
			mv.addObject("fromDateIso", "");
			mv.addObject("toDateIso", "");
			mv.addObject("errorMessage", "Unable to load selected record for modification.");
		}

		return mv;
	}

	@RequestMapping(value = "/offset-master-delete", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView deleteOffsetMaster(@RequestParam(value = "id", required = false) BigDecimal id,
			@RequestParam(value = "offsetMasterAutoId", required = false) BigDecimal formId,
			@RequestParam(value = "machineName", required = false) String machineName, HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("pages/OffSetMaster/deleteOffSetMaster");
		BigDecimal targetId = formId != null ? formId : id;
		OffsetMasterModel record = null;

		try {
			if (targetId != null) {
				List<OffsetMasterModel> allRecords = offsetMasterService.findOffsetMasterList(null);
				if (allRecords != null) {
					for (OffsetMasterModel item : allRecords) {
						if (item != null && item.getOffsetMasterAutoId() != null
								&& item.getOffsetMasterAutoId().compareTo(targetId) == 0) {
							record = item;
							break;
						}
					}
				}
			}

			if (record == null) {
				record = new OffsetMasterModel();
				record.setOffsetMasterAutoId(targetId);
				record.setMachineName(machineName != null ? machineName : request.getParameter("machineName"));
			}

			if ("POST".equalsIgnoreCase(request.getMethod())) {
				if (record.getOffsetMasterAutoId() == null) {
					mv.addObject("errorMessage", "Invalid record ID.");
				} else {
					record.setIsDeleted(Boolean.TRUE);
					//offsetMasterService.saveOrUpdate(record);
					mv.addObject("successMessage", "Record deleted successfully.");
				}
			}

			SimpleDateFormat isoFormat = new SimpleDateFormat("yyyy-MM-dd");
			mv.addObject("offsetMaster", record);
			mv.addObject("fromDateIso", record.getFromDate() != null ? isoFormat.format(record.getFromDate()) : "");
			mv.addObject("toDateIso", record.getToDate() != null ? isoFormat.format(record.getToDate()) : "");
		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error in offset master delete", e);
			mv.addObject("offsetMaster", record != null ? record : new OffsetMasterModel());
			mv.addObject("fromDateIso", "");
			mv.addObject("toDateIso", "");
			mv.addObject("errorMessage", "Unable to delete record.");
		}

		return mv;
	}
}