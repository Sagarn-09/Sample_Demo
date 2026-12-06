package com.psipl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Arrays;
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

import com.psipl.bean.CapacityMasterBean;
import com.psipl.common.Logger;
import com.psipl.model.CapacityMasterModel;
import com.psipl.service.CapacityMasterService;
import com.psipl.service.DepartmentwiseService;

@Controller
public class CapacityMasterController {

	SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");


	@Autowired
	private CapacityMasterService capacityMasterService;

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

	@RequestMapping(value = "/job-DigitalMaster", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView displayDigitalCapacityMaster(@ModelAttribute("command") CapacityMasterBean bean, BindingResult result,
			HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("pages/CapacityMaster/digitalCapacityMaster");

		try {
			List<String> processNames = capacityMasterService.findDistinctProcessNames();
			String selectedProcess = request.getParameter("processName");
			if (selectedProcess == null || selectedProcess.trim().isEmpty()) {
				selectedProcess = request.getParameter("selectedTypeName");
			}

			if ((selectedProcess == null || selectedProcess.trim().isEmpty()) && processNames != null
					&& !processNames.isEmpty()) {
				selectedProcess = processNames.get(0);
			} else if (selectedProcess != null) {
				selectedProcess = selectedProcess.trim();
			}

			if ("POST".equalsIgnoreCase(request.getMethod()) && bean != null
					&& (bean.getTotalCapacity() != null || bean.getRoutineCapacity() != null
							|| request.getParameter("totalCapacity") != null)) {
				CapacityMasterModel newModel = CapacityMasterBean.prepareModel(bean);
				if (newModel.getProcessName() == null || newModel.getProcessName().trim().isEmpty()) {
					newModel.setProcessName(selectedProcess);
				}
				if (newModel.getFromDate() == null) {
					Date parsedFrom = parseIsoDate(request.getParameter("fromDate"));
					if (parsedFrom != null) {
						newModel.setFromDate(parsedFrom);
					}
				}
				if (newModel.getToDate() == null) {
					Date parsedTo = parseIsoDate(request.getParameter("toDate"));
					if (parsedTo != null) {
						newModel.setToDate(parsedTo);
					}
				}
				if (newModel.getIsDeleted() == null) {
					newModel.setIsDeleted(Boolean.FALSE);
				}
				capacityMasterService.saveOrUpdate(newModel);
				mv.addObject("successMessage", "Capacity master saved successfully.");
			}

			List<CapacityMasterModel> capacityMasterList = capacityMasterService.findCapacityMasterList(selectedProcess);
			Date lastJobScheduleDate = capacityMasterService.findLastJobScheduleDate(selectedProcess);
			if (lastJobScheduleDate == null) {
				lastJobScheduleDate = maxDateFromList(capacityMasterList);
			}

			SimpleDateFormat displayFormat = new SimpleDateFormat("dd-MMM-yyyy", Locale.ENGLISH);
			String formattedScheduleDate = lastJobScheduleDate != null ? displayFormat.format(lastJobScheduleDate) : "";

			Map<String, String> processLastDatesMap = new LinkedHashMap<String, String>();
			if (processNames != null) {
				for (String name : processNames) {
					if (name != null && !name.trim().isEmpty()) {
						String cleanName = name.trim();
						Date pDate = capacityMasterService.findLastJobScheduleDate(cleanName);
						if (pDate == null && cleanName.equals(selectedProcess)) {
							pDate = lastJobScheduleDate;
						}
						processLastDatesMap.put(cleanName, pDate != null ? displayFormat.format(pDate) : "");
					}
				}
			}

			mv.addObject("processNames", processNames != null ? processNames : Collections.emptyList());
			mv.addObject("selectedProcess", selectedProcess);
			mv.addObject("lastJobScheduleDate", lastJobScheduleDate);
			mv.addObject("formattedScheduleDate", formattedScheduleDate);
			mv.addObject("processLastDatesMap", processLastDatesMap);
			mv.addObject("capacityMasterList", capacityMasterList != null ? capacityMasterList : Collections.emptyList());
		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error loading capacity master records", e);
			mv.addObject("processNames", Arrays.asList("Digital Printing Color", "Digital Printing B/W"));
			mv.addObject("formattedScheduleDate", "");
			mv.addObject("processLastDatesMap", Collections.emptyMap());
			mv.addObject("capacityMasterList", Collections.emptyList());
			mv.addObject("errorMessage", "Unable to load capacity master details.");
		}

		return mv;
	}

	@RequestMapping(value = "/digital-master-delete", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView deleteDigitalMaster(@RequestParam(value = "id", required = false) BigDecimal id,
			@RequestParam(value = "capacityMasterAutoId", required = false) BigDecimal formId,
			@RequestParam(value = "processName", required = false) String processName,
			HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("pages/CapacityMaster/deleteDigitalMaster");
		BigDecimal targetId = formId != null ? formId : id;
		CapacityMasterModel record = null;

		try {
			if (targetId != null) {
				record = capacityMasterService.findById(targetId);
			}

			if (record == null) {
				record = new CapacityMasterModel();
				record.setCapacityMasterAutoId(targetId);
				record.setProcessName(processName != null ? processName : request.getParameter("processName"));
			}

			if ("POST".equalsIgnoreCase(request.getMethod())) {
				if (record.getCapacityMasterAutoId() == null) {
					mv.addObject("errorMessage", "Invalid record ID.");
				} else {
					record.setIsDeleted(Boolean.TRUE);
					capacityMasterService.saveOrUpdate(record);
					mv.addObject("successMessage", "Record deleted successfully.");
				}
			}

			SimpleDateFormat isoFormat = new SimpleDateFormat("yyyy-MM-dd");
			mv.addObject("capacityMaster", record);
			mv.addObject("fromDateIso", record.getFromDate() != null ? isoFormat.format(record.getFromDate()) : "");
			mv.addObject("toDateIso", record.getToDate() != null ? isoFormat.format(record.getToDate()) : "");
		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error in capacity master delete", e);
			mv.addObject("capacityMaster", record != null ? record : new CapacityMasterModel());
			mv.addObject("fromDateIso", "");
			mv.addObject("toDateIso", "");
			mv.addObject("errorMessage", "Unable to delete record.");
		}

		return mv;
	}

	private Date parseIsoDate(String raw) {
		if (raw == null || raw.trim().isEmpty()) {
			return null;
		}
		try {
			return new SimpleDateFormat("yyyy-MM-dd").parse(raw.trim());
		} catch (Exception e) {
			return null;
		}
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

	private Date maxDateFromList(List<CapacityMasterModel> list) {
		Date max = null;
		if (list != null) {
			for (CapacityMasterModel item : list) {
				if (item != null) {
					max = maxDate(max, item.getFromDate());
					max = maxDate(max, item.getToDate());
				}
			}
		}
		return max;
	}
	
	@RequestMapping(value = "/digital-master-modify", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView modifyCapacityMaster(@RequestParam(value = "id", required = false) BigDecimal id,
			@RequestParam(value = "capacityMasterAutoId", required = false) BigDecimal formId,
			@RequestParam(value = "processName", required = false) String processName,
			@RequestParam(value = "fromDate", required = false) String fromDateRaw,
			@RequestParam(value = "toDate", required = false) String toDateRaw,
			@RequestParam(value = "totalCapacity", required = false) BigDecimal totalCapacity,
			@RequestParam(value = "routineCapacity", required = false) BigDecimal routineCapacity,
			HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("pages/CapacityMaster/modifyDigitalMaster");
		BigDecimal targetId = formId != null ? formId : id;
		CapacityMasterModel record = null;

		try {
			if (targetId != null) {
				record = capacityMasterService.findById(targetId);
			}

			if (record == null) {
				record = new CapacityMasterModel();
				record.setCapacityMasterAutoId(targetId);
				record.setProcessName(processName != null ? processName : request.getParameter("processName"));
			}

			if ("POST".equalsIgnoreCase(request.getMethod())) {
				if (record.getCapacityMasterAutoId() == null) {
					mv.addObject("errorMessage", "Invalid record ID for modification.");
				} else {
					Date parsedFrom = parseIsoDate(fromDateRaw);
					Date parsedTo = parseIsoDate(toDateRaw);
					if (parsedFrom != null) {
						record.setFromDate(parsedFrom);
					}
					if (parsedTo != null) {
						record.setToDate(parsedTo);
					}
					if (totalCapacity != null) {
						record.setTotalCapacity(totalCapacity);
					}
					if (routineCapacity != null) {
						record.setRoutineCapacity(routineCapacity);
					}
					capacityMasterService.saveOrUpdate(record);
					mv.addObject("successMessage", "Capacity master updated successfully.");
				}
			}

			SimpleDateFormat isoFormat = new SimpleDateFormat("yyyy-MM-dd");
			mv.addObject("capacityMaster", record);
			mv.addObject("fromDateIso", record.getFromDate() != null ? isoFormat.format(record.getFromDate()) : "");
			mv.addObject("toDateIso", record.getToDate() != null ? isoFormat.format(record.getToDate()) : "");
		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error in capacity master modify", e);
			mv.addObject("capacityMaster", record != null ? record : new CapacityMasterModel());
			mv.addObject("fromDateIso", "");
			mv.addObject("toDateIso", "");
			mv.addObject("errorMessage", "Unable to update capacity master record.");
		}

		return mv;
	}
	
	private static final String FUSING_LAMINATION_PROCESS_NAME = "Fusing / Lamination";

	@RequestMapping(value = "/job-FusingLaminationMaster", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView displayFusingLaminationCapacityMaster(
			@ModelAttribute("command") CapacityMasterBean bean,
			BindingResult result,
			HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("pages/CapacityMaster/fusingLaminationCapacityMaster");
		String processName = FUSING_LAMINATION_PROCESS_NAME;

		try {
			if ("POST".equalsIgnoreCase(request.getMethod()) && bean != null
					&& (bean.getTotalCapacity() != null || bean.getRoutineCapacity() != null
							|| request.getParameter("totalCapacity") != null)) {
				CapacityMasterModel newModel = CapacityMasterBean.prepareModel(bean);
				newModel.setProcessName(processName);
				if (newModel.getFromDate() == null) {
					Date parsedFrom = parseIsoDate(request.getParameter("fromDate"));
					if (parsedFrom != null) {
						newModel.setFromDate(parsedFrom);
					}
				}
				if (newModel.getToDate() == null) {
					Date parsedTo = parseIsoDate(request.getParameter("toDate"));
					if (parsedTo != null) {
						newModel.setToDate(parsedTo);
					}
				}
				if (newModel.getIsDeleted() == null) {
					newModel.setIsDeleted(Boolean.FALSE);
				}
				capacityMasterService.saveOrUpdate(newModel);
				mv.addObject("successMessage", "Capacity master saved successfully.");
			}

			List<CapacityMasterModel> capacityMasterList = capacityMasterService.findFusingLaminationList();
			Date lastJobScheduleDate = capacityMasterService.findLastFusingLaminationScheduleDate();
			if (lastJobScheduleDate == null) {
				lastJobScheduleDate = maxDateFromList(capacityMasterList);
			}

			SimpleDateFormat displayFormat = new SimpleDateFormat("dd-MMM-yyyy", Locale.ENGLISH);
			String formattedScheduleDate = lastJobScheduleDate != null ? displayFormat.format(lastJobScheduleDate) : "";

			mv.addObject("selectedProcess", processName);
			mv.addObject("lastJobScheduleDate", lastJobScheduleDate);
			mv.addObject("formattedScheduleDate", formattedScheduleDate);
			mv.addObject("capacityMasterList", capacityMasterList != null ? capacityMasterList : Collections.emptyList());
		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error loading Fusing / Lamination capacity master records", e);
			mv.addObject("selectedProcess", processName);
			mv.addObject("formattedScheduleDate", "");
			mv.addObject("capacityMasterList", Collections.emptyList());
			mv.addObject("errorMessage", "Unable to load capacity master details.");
		}

		return mv;
	}

	@RequestMapping(value = "/fusing-lamination-master-modify", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView modifyFusingLaminationMaster(
			@RequestParam(value = "id", required = false) BigDecimal id,
			@RequestParam(value = "capacityMasterAutoId", required = false) BigDecimal formId,
			@RequestParam(value = "fromDate", required = false) String fromDateRaw,
			@RequestParam(value = "toDate", required = false) String toDateRaw,
			@RequestParam(value = "totalCapacity", required = false) BigDecimal totalCapacity,
			@RequestParam(value = "routineCapacity", required = false) BigDecimal routineCapacity,
			HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("pages/CapacityMaster/modifyFusingLaminationMaster");
		BigDecimal targetId = formId != null ? formId : id;
		CapacityMasterModel record = null;

		try {
			if (targetId != null) {
				record = capacityMasterService.findById(targetId);
			}

			if (record == null) {
				record = new CapacityMasterModel();
				record.setCapacityMasterAutoId(targetId);
			}
			record.setProcessName(FUSING_LAMINATION_PROCESS_NAME);

			if ("POST".equalsIgnoreCase(request.getMethod())) {
				if (record.getCapacityMasterAutoId() == null) {
					mv.addObject("errorMessage", "Invalid record ID for modification.");
				} else {
					Date parsedFrom = parseIsoDate(fromDateRaw);
					Date parsedTo = parseIsoDate(toDateRaw);
					if (parsedFrom != null) {
						record.setFromDate(parsedFrom);
					}
					if (parsedTo != null) {
						record.setToDate(parsedTo);
					}
					if (totalCapacity != null) {
						record.setTotalCapacity(totalCapacity);
					}
					if (routineCapacity != null) {
						record.setRoutineCapacity(routineCapacity);
					}
					if (record.getIsDeleted() == null) {
						record.setIsDeleted(Boolean.FALSE);
					}
					capacityMasterService.saveOrUpdate(record);
					mv.addObject("successMessage", "Capacity master updated successfully.");
				}
			}

			SimpleDateFormat isoFormat = new SimpleDateFormat("yyyy-MM-dd");
			mv.addObject("capacityMaster", record);
			mv.addObject("fromDateIso", record.getFromDate() != null ? isoFormat.format(record.getFromDate()) : "");
			mv.addObject("toDateIso", record.getToDate() != null ? isoFormat.format(record.getToDate()) : "");
		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error in Fusing / Lamination capacity master modify", e);
			if (record == null) {
				record = new CapacityMasterModel();
			}
			record.setProcessName(FUSING_LAMINATION_PROCESS_NAME);
			mv.addObject("capacityMaster", record);
			mv.addObject("fromDateIso", "");
			mv.addObject("toDateIso", "");
			mv.addObject("errorMessage", "Unable to update capacity master record.");
		}

		return mv;
	}

	@RequestMapping(value = "/fusing-lamination-master-delete", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView deleteFusingLaminationMaster(
			@RequestParam(value = "id", required = false) BigDecimal id,
			@RequestParam(value = "capacityMasterAutoId", required = false) BigDecimal formId,
			HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("pages/CapacityMaster/deleteFusingLaminationMaster");
		BigDecimal targetId = formId != null ? formId : id;
		CapacityMasterModel record = null;

		try {
			if (targetId != null) {
				record = capacityMasterService.findById(targetId);
			}

			if (record == null) {
				record = new CapacityMasterModel();
				record.setCapacityMasterAutoId(targetId);
			}
			record.setProcessName(FUSING_LAMINATION_PROCESS_NAME);

			if ("POST".equalsIgnoreCase(request.getMethod())) {
				if (record.getCapacityMasterAutoId() == null) {
					mv.addObject("errorMessage", "Invalid record ID.");
				} else {
					record.setIsDeleted(Boolean.TRUE);
					capacityMasterService.saveOrUpdate(record);
					mv.addObject("successMessage", "Record deleted successfully.");
				}
			}

			SimpleDateFormat isoFormat = new SimpleDateFormat("yyyy-MM-dd");
			mv.addObject("capacityMaster", record);
			mv.addObject("fromDateIso", record.getFromDate() != null ? isoFormat.format(record.getFromDate()) : "");
			mv.addObject("toDateIso", record.getToDate() != null ? isoFormat.format(record.getToDate()) : "");
		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error in Fusing / Lamination capacity master delete", e);
			if (record == null) {
				record = new CapacityMasterModel();
			}
			record.setProcessName(FUSING_LAMINATION_PROCESS_NAME);
			mv.addObject("capacityMaster", record);
			mv.addObject("fromDateIso", "");
			mv.addObject("toDateIso", "");
			mv.addObject("errorMessage", "Unable to delete record.");
		}

		return mv;
	}
	
	private static final String PVC_CARD_CUTTING_PROCESS_NAME = "PVC Card Cutting";

	@RequestMapping(value = "/job-PvcCardCuttingMaster", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView displayPvcCardCuttingCapacityMaster(
			@ModelAttribute("command") CapacityMasterBean bean,
			BindingResult result,
			HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("pages/CapacityMaster/pvcCardCuttingCapacityMaster");
		String processName = PVC_CARD_CUTTING_PROCESS_NAME;

		try {
			if ("POST".equalsIgnoreCase(request.getMethod()) && bean != null
					&& (bean.getTotalCapacity() != null || bean.getRoutineCapacity() != null
							|| request.getParameter("totalCapacity") != null)) {
				CapacityMasterModel newModel = CapacityMasterBean.prepareModel(bean);
				newModel.setProcessName(processName);
				if (newModel.getFromDate() == null) {
					Date parsedFrom = parseIsoDate(request.getParameter("fromDate"));
					if (parsedFrom != null) {
						newModel.setFromDate(parsedFrom);
					}
				}
				if (newModel.getToDate() == null) {
					Date parsedTo = parseIsoDate(request.getParameter("toDate"));
					if (parsedTo != null) {
						newModel.setToDate(parsedTo);
					}
				}
				if (newModel.getIsDeleted() == null) {
					newModel.setIsDeleted(Boolean.FALSE);
				}
				capacityMasterService.saveOrUpdate(newModel);
				mv.addObject("successMessage", "Capacity master saved successfully.");
			}

			List<CapacityMasterModel> capacityMasterList = capacityMasterService.findPvcCardCuttingList();
			Date lastJobScheduleDate = capacityMasterService.findLastPvcCardCuttingScheduleDate();
			if (lastJobScheduleDate == null) {
				lastJobScheduleDate = maxDateFromList(capacityMasterList);
			}

			SimpleDateFormat displayFormat = new SimpleDateFormat("dd-MMM-yyyy", Locale.ENGLISH);
			String formattedScheduleDate = lastJobScheduleDate != null ? displayFormat.format(lastJobScheduleDate) : "";

			mv.addObject("selectedProcess", processName);
			mv.addObject("lastJobScheduleDate", lastJobScheduleDate);
			mv.addObject("formattedScheduleDate", formattedScheduleDate);
			mv.addObject("capacityMasterList", capacityMasterList != null ? capacityMasterList : Collections.emptyList());
		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error loading PVC Card Cutting capacity master records", e);
			mv.addObject("selectedProcess", processName);
			mv.addObject("formattedScheduleDate", "");
			mv.addObject("capacityMasterList", Collections.emptyList());
			mv.addObject("errorMessage", "Unable to load capacity master details.");
		}

		return mv;
	}

	@RequestMapping(value = "/pvc-card-cutting-master-modify", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView modifyPvcCardCuttingMaster(
			@RequestParam(value = "id", required = false) BigDecimal id,
			@RequestParam(value = "capacityMasterAutoId", required = false) BigDecimal formId,
			@RequestParam(value = "fromDate", required = false) String fromDateRaw,
			@RequestParam(value = "toDate", required = false) String toDateRaw,
			@RequestParam(value = "totalCapacity", required = false) BigDecimal totalCapacity,
			@RequestParam(value = "routineCapacity", required = false) BigDecimal routineCapacity,
			HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("pages/CapacityMaster/modifyPvcCardCuttingMaster");
		BigDecimal targetId = formId != null ? formId : id;
		CapacityMasterModel record = null;

		try {
			if (targetId != null) {
				record = capacityMasterService.findById(targetId);
			}

			if (record == null) {
				record = new CapacityMasterModel();
				record.setCapacityMasterAutoId(targetId);
			}
			record.setProcessName(PVC_CARD_CUTTING_PROCESS_NAME);

			if ("POST".equalsIgnoreCase(request.getMethod())) {
				if (record.getCapacityMasterAutoId() == null) {
					mv.addObject("errorMessage", "Invalid record ID for modification.");
				} else {
					Date parsedFrom = parseIsoDate(fromDateRaw);
					Date parsedTo = parseIsoDate(toDateRaw);
					if (parsedFrom != null) {
						record.setFromDate(parsedFrom);
					}
					if (parsedTo != null) {
						record.setToDate(parsedTo);
					}
					if (totalCapacity != null) {
						record.setTotalCapacity(totalCapacity);
					}
					if (routineCapacity != null) {
						record.setRoutineCapacity(routineCapacity);
					}
					if (record.getIsDeleted() == null) {
						record.setIsDeleted(Boolean.FALSE);
					}
					capacityMasterService.saveOrUpdate(record);
					mv.addObject("successMessage", "Capacity master updated successfully.");
				}
			}

			SimpleDateFormat isoFormat = new SimpleDateFormat("yyyy-MM-dd");
			mv.addObject("capacityMaster", record);
			mv.addObject("fromDateIso", record.getFromDate() != null ? isoFormat.format(record.getFromDate()) : "");
			mv.addObject("toDateIso", record.getToDate() != null ? isoFormat.format(record.getToDate()) : "");
		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error in PVC Card Cutting capacity master modify", e);
			if (record == null) {
				record = new CapacityMasterModel();
			}
			record.setProcessName(PVC_CARD_CUTTING_PROCESS_NAME);
			mv.addObject("capacityMaster", record);
			mv.addObject("fromDateIso", "");
			mv.addObject("toDateIso", "");
			mv.addObject("errorMessage", "Unable to update capacity master record.");
		}

		return mv;
	}

	@RequestMapping(value = "/pvc-card-cutting-master-delete", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView deletePvcCardCuttingMaster(
			@RequestParam(value = "id", required = false) BigDecimal id,
			@RequestParam(value = "capacityMasterAutoId", required = false) BigDecimal formId,
			HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("pages/CapacityMaster/deletePvcCardCuttingMaster");
		BigDecimal targetId = formId != null ? formId : id;
		CapacityMasterModel record = null;

		try {
			if (targetId != null) {
				record = capacityMasterService.findById(targetId);
			}

			if (record == null) {
				record = new CapacityMasterModel();
				record.setCapacityMasterAutoId(targetId);
			}
			record.setProcessName(PVC_CARD_CUTTING_PROCESS_NAME);

			if ("POST".equalsIgnoreCase(request.getMethod())) {
				if (record.getCapacityMasterAutoId() == null) {
					mv.addObject("errorMessage", "Invalid record ID.");
				} else {
					record.setIsDeleted(Boolean.TRUE);
					capacityMasterService.saveOrUpdate(record);
					mv.addObject("successMessage", "Record deleted successfully.");
				}
			}

			SimpleDateFormat isoFormat = new SimpleDateFormat("yyyy-MM-dd");
			mv.addObject("capacityMaster", record);
			mv.addObject("fromDateIso", record.getFromDate() != null ? isoFormat.format(record.getFromDate()) : "");
			mv.addObject("toDateIso", record.getToDate() != null ? isoFormat.format(record.getToDate()) : "");
		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error in PVC Card Cutting capacity master delete", e);
			if (record == null) {
				record = new CapacityMasterModel();
			}
			record.setProcessName(PVC_CARD_CUTTING_PROCESS_NAME);
			mv.addObject("capacityMaster", record);
			mv.addObject("fromDateIso", "");
			mv.addObject("toDateIso", "");
			mv.addObject("errorMessage", "Unable to delete record.");
		}

		return mv;
	}
}