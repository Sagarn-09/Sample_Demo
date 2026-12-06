package com.psipl.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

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

import com.psipl.DTO.DepartmentwiseDTO;
import com.psipl.DTO.JobDetailDTO;
import com.psipl.bean.JobDetailBean;
import com.psipl.bean.UserBean;
import com.psipl.common.Logger;
import com.psipl.excel.WriteExcelFile;
import com.psipl.model.UserModel;
import com.psipl.service.ClientService;
import com.psipl.service.DepartmentwiseService;
import com.psipl.service.JobCategoryService;
import com.psipl.service.PoMasterService;
import com.psipl.service.UserService;

@Controller
public class AuthController {

	SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");

	@Autowired
	private UserService userService;

	@Autowired
	private DepartmentwiseService departmentwiseService;
	
	@Autowired
	private ClientService clientService;

	@Autowired
	private PoMasterService poMasterService;
	
	@Autowired
	private JobCategoryService jobCategoryService;

	@InitBinder
	public void InitBinder(WebDataBinder binder) {
		binder.registerCustomEditor(Date.class, "fromDate", new CustomDateEditor(dateFormat, true));
		binder.registerCustomEditor(Date.class, "toDate", new CustomDateEditor(dateFormat, true));
	}

	@ModelAttribute
	public void addCommonData(Model model) {
//		model.addAttribute("processNames", departmentwiseService.findDistinctProcessNames());
		
		model.addAttribute("clientList",  clientService.getClientList());
		model.addAttribute("categoryList", jobCategoryService.getJobCategoryList());
	}

	@RequestMapping(value = "/", method = RequestMethod.GET)
	public ModelAndView root(@ModelAttribute("command") UserBean bean) {
		return new ModelAndView("pages/login/login").addObject("bean", bean);
	}

	@RequestMapping(value = "/login", method = RequestMethod.GET)
	public ModelAndView loginPage(@ModelAttribute("command") UserBean bean) {
		return new ModelAndView("pages/login/login").addObject("bean", bean);
	}

	@RequestMapping(value = "/login", method = RequestMethod.POST)
	public ModelAndView login(@ModelAttribute("command") UserBean bean, BindingResult result,
			HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("pages/login/login");

		try {
			if (result.hasErrors()) {
				mv.addObject("bean", bean);
				return mv;
			}

			UserModel user = userService.findByEmail(bean.getUserName());

			// User not found
			if (user == null) {
				mv.addObject("errorMessage", "Invalid Username or Password!");
				mv.addObject("bean", bean);
				return mv;
			}

			// Password or account status check
			if (!bean.getPassword().equalsIgnoreCase(user.getPassword())) {
				mv.addObject("errorMessage", "Invalid Username or Password!");
				mv.addObject("bean", bean);
				return mv;
			}

			if (user.getActive().equalsIgnoreCase("1")) {
				mv.addObject("errorMessage", "Your account is inactive!. please contact administartor.");
				mv.addObject("bean", bean);
				return mv;
			}

			// Prepare logged-in user
			UserBean userBean = UserBean.prepareBean(user);

			String processName = null;
			String jobTypeRadio = null;
			String filterType = null;
			String data = null;

			List<String> processNames = departmentwiseService.findProcessNamesUserwise(userBean.getViewProcess());

			// 1. Fetch job details
			List<JobDetailDTO> allJobDetails = departmentwiseService.findJobDetailsCustomList(filterType, data);

			// 2. Safely collect IDs and fetch plan dates map (keyed by JobDetailAutoId)
			String jobDetailAutoIds = allJobDetails.stream()
					.filter(dto -> dto != null && dto.getJobDetailAutoId() != null)
					.map(dto -> String.valueOf(dto.getJobDetailAutoId())).collect(Collectors.joining(","));

			Map<Integer, Date> jobPlanDateMap = !jobDetailAutoIds.isEmpty()
					? departmentwiseService.getJobPlanDateMap(jobDetailAutoIds)
					: new HashMap<>();

			// 3. Normalize status filter
			String selectedStatus = jobTypeRadio == null ? "all" : jobTypeRadio.trim().toLowerCase(Locale.ROOT);
			if (!selectedStatus.equals("hold") && !selectedStatus.equals("regular")) {
				selectedStatus = "all";
			}

			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Date currentDate = sdf.parse(sdf.format(new Date()));

			// 4. Filter and style rows
			final String statusFilter = selectedStatus;
			List<JobDetailDTO> filteredJobDetails = allJobDetails.stream().filter(job -> {
				String status = job.getJobStatus();
				if ("hold".equals(statusFilter)) {
					return "Hold".equalsIgnoreCase(status);
				} else if ("regular".equals(statusFilter)) {
					return "Pending".equalsIgnoreCase(status) || "InProcess".equalsIgnoreCase(status);
				} else {
					return !"Done".equalsIgnoreCase(status);
				}
			}).peek(job -> {
				try {
					Date planDate = job.getJobDetailAutoId() != null ? jobPlanDateMap.get(job.getJobDetailAutoId())
							: null;
					if (planDate == null) {
						job.setRowStyle("color: black;");
					} else {
						Date normPlanDate = sdf.parse(sdf.format(planDate));
						if (!normPlanDate.before(currentDate)) {
							job.setRowStyle("color: green;");
						} else {
							job.setRowStyle("color: red;");
						}

					}
				} catch (Exception ex) {
					job.setRowStyle("color: black;");
				}
			}).collect(Collectors.toList());

			// 5. Departmentwise list setup (Defaults to the user's first assigned process
			// instead of "Dispatch")
			String defaultUserProcess = "";
			if (processNames != null && !processNames.isEmpty()) {
				defaultUserProcess = processNames.get(0);
			} else if (userBean != null && userBean.getViewProcess() != null
					&& !userBean.getViewProcess().trim().isEmpty()) {
				String[] processes = userBean.getViewProcess().split(",");
				defaultUserProcess = processes[0].trim();
			}

			String resolvedProcess = (processName == null || processName.trim().isEmpty()) ? defaultUserProcess
					: processName.trim();

			List<DepartmentwiseDTO> departmentwiseList = !resolvedProcess.isEmpty()
					? departmentwiseService.findDepartmentwiseList(resolvedProcess)
					: new ArrayList<>();

			// 6. Populate Model objects for JSP
			mv.addObject("jobDetailList", filteredJobDetails);
			mv.addObject("processNames", processNames);
			mv.addObject("bean", bean);
			mv.addObject("departmentwiseList", departmentwiseList);
			mv.addObject("selectedProcess", resolvedProcess);
			mv.addObject("jobTypeRadio", statusFilter);
			mv.addObject("filterType", filterType);
			mv.addObject("data", data);
			mv.addObject("currentDateTime", new Date());

			// Create session
			HttpSession session = request.getSession();
			session.setAttribute("loggedInUser", userBean);
			session.setAttribute("mm", "Home");
			mv.addObject("successMessage", "Login successfully! Welcome back, " + userBean.getName() + "!");
			mv.setViewName("pages/login/home");
		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Login error", e);
			mv.addObject("errorMessage", "An error occurred while processing login.");
		}

		return mv;
	}

	private UserBean getLoggedInUser(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		if (session == null) {
			return null;
		}
		return (UserBean) session.getAttribute("loggedInUser");
	}

	@RequestMapping(value = "/home", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView homePage(@ModelAttribute("command") JobDetailBean bean, BindingResult result,
			@RequestParam(value = "processName", required = false) String processName,
			@RequestParam(value = "jobTypeRadio", defaultValue = "all") String jobTypeRadio,
			@RequestParam(value = "filterType", required = false) String filterType,
			@RequestParam(value = "data", required = false) String data, HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("pages/login/home");

		try {
			UserBean userBean = getLoggedInUser(request);
			List<String> processNames = departmentwiseService.findProcessNamesUserwise(userBean.getViewProcess());

			// 1. Fetch job details
			List<JobDetailDTO> allJobDetails = departmentwiseService.findJobDetailsCustomList(filterType, data);

			// 2. Safely collect IDs and fetch plan dates map (keyed by JobDetailAutoId)
			String jobDetailAutoIds = allJobDetails.stream()
					.filter(dto -> dto != null && dto.getJobDetailAutoId() != null)
					.map(dto -> String.valueOf(dto.getJobDetailAutoId())).collect(Collectors.joining(","));

			Map<Integer, Date> jobPlanDateMap = !jobDetailAutoIds.isEmpty()
					? departmentwiseService.getJobPlanDateMap(jobDetailAutoIds)
					: new HashMap<>();

			// 3. Normalize status filter
			String selectedStatus = jobTypeRadio == null ? "all" : jobTypeRadio.trim().toLowerCase(Locale.ROOT);
			if (!selectedStatus.equals("hold") && !selectedStatus.equals("regular")) {
				selectedStatus = "all";
			}

			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Date currentDate = sdf.parse(sdf.format(new Date()));

			// 4. Filter and style rows
			final String statusFilter = selectedStatus;
			List<JobDetailDTO> filteredJobDetails = allJobDetails.stream().filter(job -> {
				String status = job.getJobStatus();
				if ("hold".equals(statusFilter)) {
					return "Hold".equalsIgnoreCase(status);
				} else if ("regular".equals(statusFilter)) {
					return "Pending".equalsIgnoreCase(status) || "InProcess".equalsIgnoreCase(status);
				} else {
					return !"Done".equalsIgnoreCase(status);
				}
			}).peek(job -> {
				try {
					Date planDate = job.getJobDetailAutoId() != null ? jobPlanDateMap.get(job.getJobDetailAutoId())
							: null;
					if (planDate == null) {
						job.setRowStyle("color: black;");
					} else {
						Date normPlanDate = sdf.parse(sdf.format(planDate));
						if (!normPlanDate.before(currentDate)) {
							job.setRowStyle("color: green;");
						} else {
							job.setRowStyle("color: red;");
						}

					}
				} catch (Exception ex) {
					job.setRowStyle("color: black;");
				}
			}).collect(Collectors.toList());

			// 5. Departmentwise list setup (Defaults to the user's first assigned process
			// instead of "Dispatch")
			String defaultUserProcess = "";
			if (processNames != null && !processNames.isEmpty()) {
				defaultUserProcess = processNames.get(0);
			} else if (userBean != null && userBean.getViewProcess() != null
					&& !userBean.getViewProcess().trim().isEmpty()) {
				String[] processes = userBean.getViewProcess().split(",");
				defaultUserProcess = processes[0].trim();
			}

			String resolvedProcess = (processName == null || processName.trim().isEmpty()) ? defaultUserProcess
					: processName.trim();

			List<DepartmentwiseDTO> departmentwiseList = !resolvedProcess.isEmpty()
					? departmentwiseService.findDepartmentwiseList(resolvedProcess)
					: new ArrayList<>();

			// 6. Populate Model objects for JSP
			mv.addObject("processNames", processNames);
			mv.addObject("jobDetailList", filteredJobDetails);
			mv.addObject("bean", bean);
			mv.addObject("departmentwiseList", departmentwiseList);
			mv.addObject("selectedProcess", resolvedProcess);
			mv.addObject("jobTypeRadio", statusFilter);
			mv.addObject("filterType", filterType);
			mv.addObject("data", data);
			mv.addObject("currentDateTime", new Date());

		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error loading jobDetail records", e);
			mv.addObject("errorMessage", "Unable to load job detail list.");
		}
		return mv;
	}

	@RequestMapping(value = "/jobDetail-excel", method = RequestMethod.GET)
	public void jobDetailExcel(@RequestParam(value = "filterType", required = false) String filterType,
			@RequestParam(value = "data", required = false) String data,
			@RequestParam(value = "jobTypeRadio", defaultValue = "all") String jobTypeRadio, HttpServletRequest request,
			HttpServletResponse response) {
		try {
			// 1. Fetch job details using search filters directly
			List<JobDetailDTO> allJobDetails = departmentwiseService.findJobDetailsCustomList(filterType, data);

			// 2. Normalize status filter
			String selectedStatus = jobTypeRadio == null ? "all" : jobTypeRadio.trim().toLowerCase(Locale.ROOT);
			if (!selectedStatus.equals("hold") && !selectedStatus.equals("regular")) {
				selectedStatus = "all";
			}

			// 3. Filter rows based on the radio button status
			final String statusFilter = selectedStatus;
			List<JobDetailDTO> filteredJobDetails = allJobDetails.stream().filter(job -> {
				String status = job.getJobStatus();
				if ("hold".equals(statusFilter)) {
					return "Hold".equalsIgnoreCase(status);
				} else if ("regular".equals(statusFilter)) {
					return "Pending".equalsIgnoreCase(status) || "InProcess".equalsIgnoreCase(status);
				} else {
					return !"Done".equalsIgnoreCase(status);
				}
			}).collect(Collectors.toList());

			// 4. Pass the filtered DTO list directly to the Excel generator
			WriteExcelFile.writeExcelJobDetailList(filteredJobDetails, response, "JobDetail_List");

		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error exporting jobDetail excel list", e);
		}
	}

	@RequestMapping(value = "/departmentwise-excel", method = RequestMethod.GET)
	public void departmentwiseExcel(@RequestParam(value = "processName", required = false) String processName,
			HttpServletRequest request, HttpServletResponse response) {
		try {
			// 1. Fetch department-wise list based on the selected process
			List<DepartmentwiseDTO> departmentwiseList = !processName.isEmpty()
					? departmentwiseService.findDepartmentwiseList(processName)
					: new ArrayList<>();

			// 2. Pass the list directly to the Excel generator utility
			WriteExcelFile.writeExcelDepartmentwiseList(departmentwiseList, response, "Departmentwise_Planning_List");

		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error exporting departmentwise excel list", e);
		}
	}

	@RequestMapping(value = "/logout", method = RequestMethod.GET)
	public String logout(HttpServletRequest request, RedirectAttributes redirectAttributes) {
		HttpSession session = request.getSession(false);
		if (session != null) {
			session.invalidate();
		}
		redirectAttributes.addFlashAttribute("successMessage", "You have been successfully logged out.");
		return "redirect:/login";
	}
}
