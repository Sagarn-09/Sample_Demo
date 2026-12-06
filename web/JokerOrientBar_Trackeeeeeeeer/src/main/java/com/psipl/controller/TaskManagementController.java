package com.psipl.controller;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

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
import org.springframework.web.servlet.ModelAndView;

import com.psipl.DTO.JobDetailDTO;
import com.psipl.bean.JobDetailBean;
import com.psipl.common.Logger;
import com.psipl.service.ClientService;
import com.psipl.service.DepartmentwiseService;
import com.psipl.service.JobCategoryService;
import com.psipl.service.JobDetailService;
import com.psipl.service.PoMasterService;
import com.psipl.service.SecurityFeaturesService;

@Controller
public class TaskManagementController {

	SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");

	@Autowired
	private JobDetailService jobDetailService;

	@Autowired
	private ClientService clientService;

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
		binder.registerCustomEditor(Date.class, "fromDate", new CustomDateEditor(dateFormat, true));
		binder.registerCustomEditor(Date.class, "toDate", new CustomDateEditor(dateFormat, true));	
		
	}

	@ModelAttribute
	public void addingCommonObject(Model model, HttpServletRequest request) {
		model.addAttribute("processNames", departmentwiseService.findDistinctProcessNames());
		model.addAttribute("clientList",  clientService.getClientList());
		model.addAttribute("categoryList", jobCategoryService.getJobCategoryList());
		
		model.addAttribute("salesList", jobDetailService.findUsersByType("Sales"));
		model.addAttribute("inchargeList", jobDetailService.findInchargeUsers());
		model.addAttribute("securityFeaturesList",  securityFeaturesService.getSecurityFeaturesList());
		
	}


	@RequestMapping(value = "/task-planning", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView displayTaskPlanningy(@ModelAttribute("command") JobDetailBean bean, BindingResult result,
	        HttpServletRequest request) {

	    ModelAndView mv = new ModelAndView("pages/TaskManagement/taskPlanning");

	    try {
	        String filterType = request.getParameter("filterType");
	        String data = request.getParameter("data");

	        // Fetch records using your query logic
	        List<JobDetailDTO> jobList = jobDetailService.findPendingRegularJobDetails(filterType, data);
	        
	        // Match the attribute name expected by your JSP (${jobDetailList})
	        mv.addObject("jobDetailList", jobList);

	        // Preserve selected process and radio filters if passed in request
	        mv.addObject("selectedProcess", request.getParameter("processName"));
	        mv.addObject("jobTypeRadio", request.getParameter("jobTypeRadio"));
	        mv.addObject("filterType", filterType);
	        mv.addObject("data", data);

	    } catch (Exception e) {
	        e.printStackTrace();
	        Logger.logError("Error loading job detail entry records", e);
	        mv.addObject("errorMessage", "Unable to load job detail entry form.");
	    }
	    return mv;
	}


}