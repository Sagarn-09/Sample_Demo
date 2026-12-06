package com.psipl.controller;

import java.text.SimpleDateFormat;
import java.util.Collections;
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

import com.psipl.DTO.JobCategorySubcategoryDTO;
import com.psipl.DTO.JobDetailDTO;
import com.psipl.bean.JobCategoryMasterBean;
import com.psipl.bean.JobDetailBean;
import com.psipl.common.Logger;
import com.psipl.service.ClientService;
import com.psipl.service.DepartmentwiseService;
import com.psipl.service.JobCategoryService;
import com.psipl.service.JobDetailService;
import com.psipl.service.PoMasterService;
import com.psipl.service.SecurityFeaturesService;

@Controller
public class JobCategoryTreeController {

	SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");

	@Autowired
	private JobDetailService jobDetailService;

	@Autowired
	private JobCategoryService jobCategoryService;

	@InitBinder
	public void InitBinder(WebDataBinder binder) {
		binder.registerCustomEditor(Date.class, "fromDate", new CustomDateEditor(dateFormat, true));
		binder.registerCustomEditor(Date.class, "toDate", new CustomDateEditor(dateFormat, true));

	}

	@ModelAttribute
	public void addingCommonObject(Model model, HttpServletRequest request) {

		model.addAttribute("categoryList", jobCategoryService.getJobCategoryList());

		model.addAttribute("salesList", jobDetailService.findUsersByType("Sales"));
		model.addAttribute("inchargeList", jobDetailService.findInchargeUsers());

	}

	@RequestMapping(value = "/jobTracker-help", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView displayProcessMaster(@ModelAttribute("command") JobCategoryMasterBean bean,
			BindingResult result, HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("pages/Help/help");

		try {
			if ("POST".equalsIgnoreCase(request.getMethod())) {
				String selectedCategoryId = request.getParameter("selectedCategoryId");
				String selectedSubCategoryId = request.getParameter("selectedSubCategoryId");
				mv.addObject("selectedCategoryId", selectedCategoryId);
				mv.addObject("selectedSubCategoryId", selectedSubCategoryId);
				mv.addObject("successMessage", "Job category/subcategory selection submitted.");
			}

			mv.addObject("selectedProcess", request.getParameter("processName"));

			List<JobCategorySubcategoryDTO> jobCategorySubcategoryList = jobCategoryService
					.findJobCategorySubcategoryList();
			mv.addObject("jobCategorySubcategoryList", jobCategorySubcategoryList);
		} catch (Exception e) {
			e.printStackTrace();
			mv.addObject("jobCategorySubcategoryList", Collections.emptyList());
			mv.addObject("errorMessage", "Unable to load job category tree records.");
		}

		return mv;
	}
}