package com.psipl.controller;

import java.util.Date;
import java.util.Objects;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.psipl.bean.RoleBean;
import com.psipl.bean.UserBean;
import com.psipl.common.Logger;
import com.psipl.model.RoleModel;
import com.psipl.service.RoleService;

@Controller
public class RoleController {

	@Autowired
	private RoleService roleService;

	@RequestMapping(value = "/add-role", method = RequestMethod.GET)
	public ModelAndView addRole() {
		ModelAndView mv = new ModelAndView("pages/role/addrole");
		mv.addObject("role", new RoleBean());
		return mv;
	}

	@RequestMapping(value = "/save-role", method = RequestMethod.POST)
	public ModelAndView saveRole(@ModelAttribute("role") RoleBean roleBean, HttpServletRequest request,
			RedirectAttributes redirectAttributes) {

		ModelAndView mv = new ModelAndView("pages/role/addrole");

		try {
			if (roleBean.getRoleName() == null || roleBean.getRoleName().trim().isEmpty()) {
				mv.addObject("errorMessage", "Role name is required.");
				mv.addObject("role", roleBean);
				return mv;
			}

			String roleName = roleBean.getRoleName().trim();
			roleBean.setRoleName(roleName);

			boolean newRole = roleBean.getId() == null || roleBean.getId() <= 0;
			RoleModel existingRole = roleService.findByRoleName(roleName);

			if (existingRole != null) {
				boolean differentRecord = newRole || !Objects.equals(existingRole.getId(), roleBean.getId());
				if (differentRecord) {
					mv.addObject("errorMessage", "Role name already exists.");
					mv.addObject("role", roleBean);
					return mv;
				}
			}

			UserBean loggedInUser = getLoggedInUser(request);
			if (newRole) {
				roleBean.setCreatedOn(new Date());
				if (loggedInUser != null) {
					roleBean.setCreatedBy(loggedInUser.getId());
				}
			}

			RoleModel model = RoleBean.prepareModel(roleBean);
			roleService.save(model);
			redirectAttributes.addFlashAttribute("successMessage", "Role successfully saved.");
			return new ModelAndView("redirect:/display-role?mm=display-role");

		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error saving role", e);
			mv.addObject("errorMessage", "Unable to save role.");
			mv.addObject("role", roleBean);
			return mv;
		}
	}

	@RequestMapping(value = "/display-role", method = RequestMethod.GET)
	public ModelAndView displayRoles() {

		ModelAndView mv = new ModelAndView("pages/role/displayrole");

		try {
			mv.addObject("roleList", RoleBean.prepareListBean(roleService.findAll()));
		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error loading roles", e);
			mv.addObject("errorMessage", "Unable to load roles.");
		}
		return mv;
	}

	@RequestMapping(value = "/edit-role", method = RequestMethod.GET)
	public ModelAndView editRole(@ModelAttribute("command") RoleBean bean, BindingResult result) {

		ModelAndView mv = new ModelAndView("pages/role/addrole");

		try {
			if (result.hasErrors()) {
				return mv;
			}

			if (bean.getId() == null || bean.getId() <= 0) {
				return new ModelAndView("redirect:/display-role?mm=display-role");
			}

			RoleModel role = roleService.findById(bean.getId());
			if (role == null) {
				return new ModelAndView("redirect:/display-role?mm=display-role");
			}

			mv.addObject("role", RoleBean.prepareBean(role));
		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error loading role", e);
			return new ModelAndView("redirect:/display-role?mm=display-role");
		}
		return mv;
	}

	@RequestMapping(value = "/delete-role/{id}", method = RequestMethod.POST)
	public ModelAndView deleteRole(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
		try {
			roleService.deleteById(id);
			redirectAttributes.addFlashAttribute("successMessage", "Role successfully deleted.");
		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error deleting role", e);
		}

		return new ModelAndView("redirect:/display-role?mm=display-role");
	}

	// Helper - Logged In User
	private UserBean getLoggedInUser(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		if (session == null) {
			return null;
		}
		Object user = session.getAttribute("loggedInUser");
		if (user instanceof UserBean) {
			return (UserBean) user;
		}
		return null;
	}
}