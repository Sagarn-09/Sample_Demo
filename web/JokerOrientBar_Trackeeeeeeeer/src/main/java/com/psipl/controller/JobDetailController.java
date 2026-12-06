package com.psipl.controller;

import java.beans.PropertyEditorSupport;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.beans.propertyeditors.CustomNumberEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.psipl.DTO.JobProductionTrackingDTO;
import com.psipl.bean.ClientMasterBean;
import com.psipl.bean.JobCategoryMasterBean;
import com.psipl.bean.JobDetailBean;
import com.psipl.bean.JobSubCategoryMasterBean;
import com.psipl.bean.ProcessDetailBean;
import com.psipl.bean.RequisitionDetailBean;
import com.psipl.bean.UserBean;
import com.psipl.common.Logger;
import com.psipl.model.DeleteJobDetailModel;
import com.psipl.model.JobDetailModel;
import com.psipl.service.ClientService;
import com.psipl.service.DepartmentwiseService;
import com.psipl.service.HoldReasonMasterService;
import com.psipl.service.JobCategoryService;
import com.psipl.service.JobDetailService;
import com.psipl.service.PoMasterService;
import com.psipl.service.SecurityFeaturesService;

@Controller
public class JobDetailController {

	SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");

	@Autowired
	private JobDetailService jobDetailService;

	@Autowired
	private ClientService clientService;

	@Autowired
	private HoldReasonMasterService holdReasonMasterService;

	@Autowired
	private PoMasterService poMasterService;

	@Autowired
	private JobCategoryService jobCategoryService;

	@Autowired
	private DepartmentwiseService departmentwiseService;

	@Autowired
	private SecurityFeaturesService securityFeaturesService;

	@InitBinder
	public void InitBinder(WebDataBinder binder) {
//		binder.registerCustomEditor(Date.class, "fromDate", new CustomDateEditor(dateFormat, true));
//		binder.registerCustomEditor(Date.class, "toDate", new CustomDateEditor(dateFormat, true));

		// 1. Date Editor for flatpickr format ("dd-MMM-yyyy")
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy");
		dateFormat.setLenient(false);
		binder.registerCustomEditor(Date.class, new CustomDateEditor(dateFormat, true));

		// 2. Number Editors for empty strings converting to null
		binder.registerCustomEditor(Integer.class, new CustomNumberEditor(Integer.class, true));
		binder.registerCustomEditor(Long.class, new CustomNumberEditor(Long.class, true));

		// 3. Converter for ClientMasterBean (handles dropdown ID mapping)
		binder.registerCustomEditor(ClientMasterBean.class, new PropertyEditorSupport() {
			@Override
			public void setAsText(String text) {
				if (text == null || text.trim().isEmpty() || "ADD NEW".equals(text)) {
					setValue(null);
				} else {
					ClientMasterBean client = new ClientMasterBean();
					client.setClientMasterAutoId(Integer.valueOf(text)); // Adjust setter name if different
					setValue(client);
				}
			}
		});

		// 4. Converter for JobCategoryMasterBean (handles dropdown ID mapping)
		binder.registerCustomEditor(JobCategoryMasterBean.class, new PropertyEditorSupport() {
			@Override
			public void setAsText(String text) {
				if (text == null || text.trim().isEmpty()) {
					setValue(null);
				} else {
					JobCategoryMasterBean category = new JobCategoryMasterBean();
					category.setJobCategoryMasterAutoId(Integer.valueOf(text)); // Adjust setter name if different
					setValue(category);
				}
			}
		});

		// 5. Converter for JobSubCategoryMasterBean
		binder.registerCustomEditor(JobSubCategoryMasterBean.class, new PropertyEditorSupport() {
			@Override
			public void setAsText(String text) {
				if (text == null || text.trim().isEmpty()) {
					setValue(null);
				} else {
					JobSubCategoryMasterBean subCat = new JobSubCategoryMasterBean();
					subCat.setJobSubCategoryAutoId(Integer.valueOf(text)); // Adjust setter name if different
					setValue(subCat);
				}
			}
		});

		// 6. Converter for UserBean (Sales Person & Incharge)
		binder.registerCustomEditor(UserBean.class, new PropertyEditorSupport() {
			@Override
			public void setAsText(String text) {
				if (text == null || text.trim().isEmpty()) {
					setValue(null);
				} else {
					UserBean user = new UserBean();
					user.setId(Integer.valueOf(text)); // Adjust setter name if different (e.g., setUserId)
					setValue(user);
				}
			}
		});

	}

	@ModelAttribute
	public void addingCommonObject(Model model, HttpServletRequest request) {
		model.addAttribute("processNames", departmentwiseService.findDistinctProcessNames());
		model.addAttribute("clientList", clientService.getClientList());
		model.addAttribute("categoryList", jobCategoryService.getJobCategoryList());

		model.addAttribute("salesList", jobDetailService.findUsersByType("Sales"));
		model.addAttribute("inchargeList", jobDetailService.findInchargeUsers());
		model.addAttribute("securityFeaturesList", securityFeaturesService.getSecurityFeaturesList());
		model.addAttribute("holdReasonMasterList", holdReasonMasterService.getActiveHoldReasons());

	}

	@RequestMapping(value = "/job-detail-entry", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView displayJobDetailEntry(@ModelAttribute("command") JobDetailBean bean, BindingResult result,
			@RequestParam(value = "selectedProcesses", required = false) String[] selectedProcesses,
			HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("pages/JobDetails/addEntry");

		if (result.hasErrors()) {
			System.out.println("========== SPRING BINDING ERROR DETECTED ==========");
			result.getFieldErrors().forEach(error -> {
				System.out.println("Field: " + error.getField() + " | Rejected Value: " + error.getRejectedValue()
						+ " | Error Message: " + error.getDefaultMessage());
			});
			System.out.println("==================================================");
			mv.addObject("errorMessage", "Invalid data submitted. Check console for details.");
			mv.addObject("bean", bean);
			return mv;
		}

		try {
			if ("POST".equalsIgnoreCase(request.getMethod())) {
				JobDetailModel model = JobDetailBean.prepareModel(bean);

				if (model.getIsDeleted() == null) {
					model.setIsDeleted(false);
				}

				JobDetailModel existingModel = (bean.getJobId() != null && bean.getJobId() > 0)
						? jobDetailService.findByJobId(bean.getJobId())
						: null;

				boolean isUpdate = (existingModel != null);

				if (isUpdate) {
					model.setJobDetailAutoId(existingModel.getJobDetailAutoId());
					model.setJobId(existingModel.getJobId());
				} else {
					int nextJobId = (bean.getJobId() != null && bean.getJobId() > 0) ? bean.getJobId()
							: jobDetailService.getNextJobId();
					bean.setJobId(nextJobId);
					model.setJobId(nextJobId);
				}

				jobDetailService.saveJobDetailWithProcesses(model, selectedProcesses);

				if (isUpdate) {
					mv.addObject("successMessage", "Job details updated successfully for Job ID: " + model.getJobId());
					mv.addObject("command", bean);
					mv.addObject("isEditMode", true);
					mv.addObject("savedProcesses",
							selectedProcesses != null ? java.util.Arrays.asList(selectedProcesses)
									: java.util.Collections.emptyList());
					if (bean.getPoNo() != null && !bean.getPoNo().trim().isEmpty()) {
						java.math.BigDecimal bal = poMasterService.getPoBalanceByPoNo(bean.getPoNo().trim());
						mv.addObject("poBalance", bal != null ? bal : java.math.BigDecimal.ZERO);
					} else {
						mv.addObject("poBalance", java.math.BigDecimal.ZERO);
					}
				} else {
					mv.addObject("successMessage",
							"Job details saved successfully! Created Job ID: " + model.getJobId());
					JobDetailBean freshBean = new JobDetailBean();
					freshBean.setJobId(jobDetailService.getNextJobId());
					freshBean.setEntryDate(new Date());
					freshBean.setApprovalDate(new Date());
					freshBean.setExpectedDeliveyDate(new Date());
					freshBean.setSampleApprovedDate(getDefaultSampleApprovedDate());
					mv.addObject("command", freshBean);
					mv.addObject("isEditMode", false);
					mv.addObject("savedProcesses", java.util.Collections.emptyList());
					mv.addObject("poBalance", java.math.BigDecimal.ZERO);
					bean = freshBean;
				}

			} else {
				String jobIdParam = request.getParameter("jobId");

				if (jobIdParam != null && !jobIdParam.trim().isEmpty()) {
					bean = loadJobDetailForEdit(jobIdParam.trim(), mv);
					mv.addObject("isEditMode", bean.getJobId() != null && bean.getJobId() > 0);
				} else {
					bean.setJobId(jobDetailService.getNextJobId());
					bean.setEntryDate(new Date());
					bean.setApprovalDate(new Date());
					bean.setExpectedDeliveyDate(new Date());
					bean.setSampleApprovedDate(getDefaultSampleApprovedDate());
					mv.addObject("isEditMode", false);
					mv.addObject("savedProcesses", java.util.Collections.emptyList());
					mv.addObject("poBalance", java.math.BigDecimal.ZERO);
				}

				mv.addObject("command", bean);
				mv.addObject("selectedProcess", request.getParameter("processName"));
				mv.addObject("jobTypeRadio", request.getParameter("jobTypeRadio"));
				mv.addObject("filterType", request.getParameter("filterType"));
				mv.addObject("data", request.getParameter("data"));
			}

			mv.addObject("bean", bean);

		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error in job detail entry handler", e);
			mv.addObject("errorMessage", "Unable to process job detail entry. Please try again.");
		}

		return mv;
	}

	private Date getDefaultSampleApprovedDate() {
		java.util.Calendar cal = java.util.Calendar.getInstance();
		cal.set(2021, java.util.Calendar.SEPTEMBER, 14, 0, 0, 0);
		cal.set(java.util.Calendar.MILLISECOND, 0);
		return cal.getTime();

	}

	private JobDetailBean loadJobDetailForEdit(String jobIdParam, ModelAndView mv) {
		try {
			int jobId = Integer.parseInt(jobIdParam);
			JobDetailModel existingModel = jobDetailService.findByJobId(jobId);

			if (existingModel == null) {
				mv.addObject("errorMessage", "No record found for Job ID: " + jobId);
				mv.addObject("savedProcesses", java.util.Collections.emptyList());
				mv.addObject("poBalance", java.math.BigDecimal.ZERO);
				return new JobDetailBean();
			}

			JobDetailBean loadedBean = JobDetailBean.prepareBean(existingModel);
			if (loadedBean == null) {
				mv.addObject("savedProcesses", java.util.Collections.emptyList());
				mv.addObject("poBalance", java.math.BigDecimal.ZERO);
				return new JobDetailBean();
			}

			Integer autoId = existingModel.getJobDetailAutoId();
			if (autoId != null) {
				List<String> savedProcesses = jobDetailService.findActiveProcessNamesByJobAutoId(autoId);
				mv.addObject("savedProcesses",
						savedProcesses != null ? savedProcesses : java.util.Collections.emptyList());
			} else {
				mv.addObject("savedProcesses", java.util.Collections.emptyList());
			}

			if (loadedBean.getPoNo() != null && !loadedBean.getPoNo().trim().isEmpty()) {
				java.math.BigDecimal balance = poMasterService.getPoBalanceByPoNo(loadedBean.getPoNo().trim());
				mv.addObject("poBalance", balance != null ? balance : java.math.BigDecimal.ZERO);
			} else {
				mv.addObject("poBalance", java.math.BigDecimal.ZERO);
			}

			return loadedBean;
		} catch (NumberFormatException ex) {
			mv.addObject("errorMessage", "Invalid Job ID: " + jobIdParam);
			mv.addObject("savedProcesses", java.util.Collections.emptyList());
			mv.addObject("poBalance", java.math.BigDecimal.ZERO);
			return new JobDetailBean();
		}
	}

	@RequestMapping(value = "/job-holdReason", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView holdReason(@ModelAttribute("command") JobDetailBean bean, BindingResult result,
			HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("pages/JobDetails/holdReason");

		try {
			UserBean loggedInUser = (request.getSession(false) != null)
					? (UserBean) request.getSession(false).getAttribute("loggedInUser")
					: null;

			mv.addObject("userName",
					loggedInUser != null && loggedInUser.getUserName() != null ? loggedInUser.getUserName().trim()
							: "");

			String jobIdStr = request.getParameter("jobId");
			if (jobIdStr == null || jobIdStr.trim().isEmpty()) {
				mv.addObject("errorMessage", "Invalid Job ID.");
				return mv;
			}

			JobDetailModel existingModel = jobDetailService.findByJobId(Integer.parseInt(jobIdStr.trim()));
			if (existingModel == null) {
				mv.addObject("errorMessage", "No record found for Job ID: " + jobIdStr.trim());
				return mv;
			}

			mv.addObject("bean", existingModel);

			if ("POST".equalsIgnoreCase(request.getMethod())) {
				String holdReasonIdStr = request.getParameter("holdReasonId");
				String holdReasonTextStr = request.getParameter("holdReasonText");
				String reasonStr = request.getParameter("reason");

				if (holdReasonIdStr == null || holdReasonIdStr.trim().isEmpty()) {
					return returnHoldFormWithError(mv, "Please select Hold Reason.", holdReasonIdStr, reasonStr);
				}
				if (reasonStr == null || reasonStr.trim().isEmpty()) {
					return returnHoldFormWithError(mv, "Please enter Reason.", holdReasonIdStr, reasonStr);
				}

				String holdReasonValue = holdReasonTextStr != null ? holdReasonTextStr.trim() : "";
				String trimmedReason = reasonStr.trim();

				jobDetailService.saveUpdate("Hold", existingModel, loggedInUser, trimmedReason, holdReasonValue);

				mv.addObject("successMessage", "Job ID " + existingModel.getJobId() + " placed on Hold successfully.");
				mv.addObject("selectedHoldReasonId", holdReasonIdStr);
				mv.addObject("enteredReason", trimmedReason);
			}

		} catch (NumberFormatException ex) {
			mv.addObject("errorMessage", "Invalid Job ID parameter.");
		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error in job holdReason handler", e);
			mv.addObject("errorMessage", "Unable to process job hold reason.");
		}

		return mv;
	}

	private ModelAndView returnHoldFormWithError(ModelAndView mv, String message, String holdReasonId, String reason) {
		mv.addObject("errorMessage", message);
		mv.addObject("selectedHoldReasonId", holdReasonId);
		mv.addObject("enteredReason", reason);
		return mv;
	}

	@RequestMapping(value = "/job-delete", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView deleteJob(@ModelAttribute("command") JobDetailBean bean, BindingResult result,
			HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("pages/JobDetails/deleteJob");

		try {
			UserBean loggedInUser = (request.getSession(false) != null)
					? (UserBean) request.getSession(false).getAttribute("loggedInUser")
					: null;

			mv.addObject("userName",
					loggedInUser != null && loggedInUser.getUserName() != null ? loggedInUser.getUserName().trim()
							: "");

			String jobIdStr = request.getParameter("jobId");
			if (jobIdStr == null || jobIdStr.trim().isEmpty()) {
				mv.addObject("errorMessage", "Invalid Job ID.");
				return mv;
			}

			JobDetailModel existingModel = jobDetailService.findByJobId(Integer.parseInt(jobIdStr.trim()));
			if (existingModel == null) {
				mv.addObject("errorMessage", "No record found for Job ID: " + jobIdStr.trim());
				return mv;
			}

			mv.addObject("bean", existingModel);

			if ("POST".equalsIgnoreCase(request.getMethod())) {
				String reasonStr = request.getParameter("reason");

				if (reasonStr == null || reasonStr.trim().isEmpty()) {
					mv.addObject("errorMessage", "Please enter Reason.");
					mv.addObject("enteredReason", reasonStr);
					return mv;
				}

				String trimmedReason = reasonStr.trim();

				jobDetailService.saveUpdate("Delete", existingModel, loggedInUser, trimmedReason, null);

				mv.addObject("successMessage", "Job ID " + existingModel.getJobId() + " deleted successfully.");
				mv.addObject("enteredReason", trimmedReason);
			}

		} catch (NumberFormatException ex) {
			mv.addObject("errorMessage", "Invalid Job ID parameter.");
		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error in job delete handler", e);
			mv.addObject("errorMessage", "Unable to delete job.");
		}

		return mv;
	}

	@RequestMapping(value = "/job-resume", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView resumeJob(@ModelAttribute("command") JobDetailBean bean, BindingResult result,
			HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("pages/JobDetails/resumeJob");

		try {
			UserBean loggedInUser = (request.getSession(false) != null)
					? (UserBean) request.getSession(false).getAttribute("loggedInUser")
					: null;

			mv.addObject("userName",
					loggedInUser != null && loggedInUser.getUserName() != null ? loggedInUser.getUserName().trim()
							: "");

			String jobIdStr = request.getParameter("jobId");
			if (jobIdStr == null || jobIdStr.trim().isEmpty()) {
				mv.addObject("errorMessage", "Invalid Job ID.");
				return mv;
			}

			JobDetailModel existingModel = jobDetailService.findByJobId(Integer.parseInt(jobIdStr.trim()));
			if (existingModel == null) {
				mv.addObject("errorMessage", "No record found for Job ID: " + jobIdStr.trim());
				return mv;
			}

			mv.addObject("bean", existingModel);

			if ("POST".equalsIgnoreCase(request.getMethod())) {
				String reasonStr = request.getParameter("reason");

				if (reasonStr == null || reasonStr.trim().isEmpty()) {
					mv.addObject("errorMessage", "Please enter Reason.");
					mv.addObject("enteredReason", reasonStr);
					return mv;
				}

				String trimmedReason = reasonStr.trim();

				// saveUpdate("Resume", existingModel, loggedInUser, trimmedReason, null);

				jobDetailService.saveUpdate("Resume", existingModel, loggedInUser, trimmedReason, null);

				mv.addObject("successMessage", "Job ID " + existingModel.getJobId() + " resumed successfully.");
				mv.addObject("enteredReason", trimmedReason);
			}

		} catch (NumberFormatException ex) {
			mv.addObject("errorMessage", "Invalid Job ID parameter.");
		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error in job resume handler", e);
			mv.addObject("errorMessage", "Unable to resume job.");
		}

		return mv;
	}

	
//	@RequestMapping(value = "/po-master/get-pos-by-client", method = RequestMethod.GET)
//	@ResponseBody
//	public List<String> getPoNumbersByClient(@RequestParam("clientID") Long clientID) {
//		return poMasterService.findPoNumbersByClientId(clientID);
//	}
//
//	// to fetch PO balance when a PO number is selected
//	@RequestMapping(value = "/po-master/get-po-balance", method = RequestMethod.GET)
//	@ResponseBody
//	public BigDecimal getPoBalance(@RequestParam("poNo") String poNo) {
//		return poMasterService.getPoBalanceByPoNo(poNo);
//	}

	@RequestMapping(value = "/get-subcategories", method = RequestMethod.GET)
	@ResponseBody
	public List<JobSubCategoryMasterBean> getSubCategoriesByJobCategory(@RequestParam("categoryId") Long categoryId) {
		return jobCategoryService.findSubCategoriesByCategoryId(categoryId);
	}

	@RequestMapping(value = "/job-requisition", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView displayRequisition(@ModelAttribute("command") RequisitionDetailBean bean, BindingResult result,
			HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("pages/JobDetails/requisitionSlip");

		try {
			// Preserve selected process and radio filters if passed in request
			mv.addObject("selectedProcess", request.getParameter("processName"));
			mv.addObject("jobTypeRadio", request.getParameter("jobTypeRadio"));
			mv.addObject("filterType", request.getParameter("filterType"));
			mv.addObject("data", request.getParameter("data"));

		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error loading job detail entry records", e);
			mv.addObject("errorMessage", "Unable to load job detail entry form.");
		}
		return mv;
	}

	
	@RequestMapping(value = "/job-status-Report", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView jobProductionTracking(@ModelAttribute("command") JobDetailBean bean, BindingResult result,
			HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("pages/JobDetails/jobStatusReport");

		try {
			UserBean loggedInUser = (request.getSession(false) != null)
					? (UserBean) request.getSession(false).getAttribute("loggedInUser")
					: null;

			mv.addObject("userName",
					loggedInUser != null && loggedInUser.getUserName() != null ? loggedInUser.getUserName().trim()
							: "");

			String jobIdStr = request.getParameter("jobId");
			if (jobIdStr == null || jobIdStr.trim().isEmpty()) {
				mv.addObject("errorMessage", "Invalid Job ID.");
				return mv;
			}

			JobDetailModel existingModel = jobDetailService.findByJobId(Integer.parseInt(jobIdStr.trim()));
			if (existingModel == null) {
				mv.addObject("errorMessage", "No record found for Job ID: " + jobIdStr.trim());
				return mv;
			}

			Integer jobDetailAutoId = existingModel.getJobDetailAutoId();

			// 1. Process tracking rows from ProcessDetail + ProcessSubDetail +
			// PlanningSubDetail
			List<JobProductionTrackingDTO> trackingList = jobDetailService
					.findProductionTrackingDetailsByJobDetailAutoId(jobDetailAutoId);

			// 2. Hold status existence in [dbo].[DeleteJobDetail] for this JobDetailAutoId
			boolean hasHoldStatus = jobDetailService.holdStatusByJobDetailAutoId(jobDetailAutoId);

			mv.addObject("bean", existingModel);
			mv.addObject("trackingList", trackingList);
			mv.addObject("hasHoldStatus", hasHoldStatus);

		} catch (NumberFormatException ex) {
			mv.addObject("errorMessage", "Invalid Job ID parameter.");
		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error in job production tracking handler", e);
			mv.addObject("errorMessage", "Unable to load job production tracking details.");
		}

		return mv;
	}
	
	@RequestMapping(value = "/job-Hold-ResumeHistory", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView jobHoldStatus(@ModelAttribute("command") JobDetailBean bean, BindingResult result,
			HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("pages/JobDetails/holdResumeHistory");

		try {
			UserBean loggedInUser = (request.getSession(false) != null)
					? (UserBean) request.getSession(false).getAttribute("loggedInUser")
					: null;

			mv.addObject("userName", loggedInUser != null && loggedInUser.getUserName() != null
					? loggedInUser.getUserName().trim()
					: "");

			String jobIdStr = request.getParameter("jobId");
			if (jobIdStr == null || jobIdStr.trim().isEmpty()) {
				mv.addObject("errorMessage", "Invalid Job ID.");
				return mv;
			}

			JobDetailModel existingModel = jobDetailService.findByJobId(Integer.parseInt(jobIdStr.trim()));
			if (existingModel == null) {
				mv.addObject("errorMessage", "No record found for Job ID: " + jobIdStr.trim());
				return mv;
			}

			Integer jobDetailAutoId = existingModel.getJobDetailAutoId();
			List<DeleteJobDetailModel> holdStatusList = jobDetailService
					.findHoldStatusHistoryByJobDetailAutoId(jobDetailAutoId);

			
			mv.addObject("bean", existingModel);
		
			mv.addObject("holdStatusList", holdStatusList);

		} catch (NumberFormatException ex) {
			mv.addObject("errorMessage", "Invalid Job ID parameter.");
		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error in job hold status handler", e);
			mv.addObject("errorMessage", "Unable to load job hold status details.");
		}

		return mv;
	}
	
	@RequestMapping(value = "/job-procesMaster", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView displayProcessMaster(@ModelAttribute("command") ProcessDetailBean bean, BindingResult result,
			HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("pages/TaskManagement/processMaster");

		try {
			mv.addObject("selectedProcess", request.getParameter("processName"));
		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error loading job detail entry records", e);
			mv.addObject("errorMessage", "Unable to load job detail entry form.");
		}
		return mv;
	}
}