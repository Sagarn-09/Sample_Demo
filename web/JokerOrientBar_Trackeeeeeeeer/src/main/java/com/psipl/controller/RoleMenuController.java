package com.psipl.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.psipl.bean.RoleBean;
import com.psipl.bean.RoleMenuBean;
import com.psipl.bean.UserBean;
import com.psipl.common.Logger;
import com.psipl.model.RoleMenuModel;
import com.psipl.service.RoleMenuService;
import com.psipl.service.RoleService;

@Controller
public class RoleMenuController {

	@Autowired
	private RoleService roleService;

	@Autowired
	private RoleMenuService roleMenuService;

	@ModelAttribute
	public void addingCommonObject(Model model, HttpServletRequest request) {
		model.addAttribute("roleList", RoleBean.prepareListBean(roleService.findAll()));
		model.addAttribute("menuParents", RoleMenuBean.prepareListBean(roleMenuService.findParentMenus()));
	}

	@RequestMapping(value = "/role-menu-access", method = RequestMethod.GET)
	public ModelAndView addRoleMenu() {
		ModelAndView mv = new ModelAndView("pages/rolemenu/rolemenuaccess");
		mv.addObject("roleMenu", new RoleMenuBean());
		return mv;
	}

	@RequestMapping(value = "/role-menu-access", method = RequestMethod.POST)
	public ModelAndView getMenusByRole(@ModelAttribute("command") RoleMenuBean roleMenuBean) {

		ModelAndView mv = new ModelAndView("pages/rolemenu/rolemenuaccess");

		try {
			List<RoleMenuBean> menuParents = getMenusForRole(roleMenuBean.getRoleId());
			mv.addObject("menuParents", menuParents);
			mv.addObject("roleMenu", roleMenuBean);

		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error loading role menus", e);
			mv.addObject("errorMessage", "Unable to load role menus.");
		}

		return mv;
	}

	@RequestMapping(value = "/save-role-menu-access", method = RequestMethod.POST)
	public ModelAndView saveRoleMenu(@ModelAttribute("command") RoleMenuBean roleMenuBean, HttpServletRequest request) {
		
		ModelAndView mv = new ModelAndView("pages/rolemenu/rolemenuaccess");

		try {

			UserBean loggedInUser = getLoggedInUser(request);
			Integer roleId = roleMenuBean.getRoleId();

			if (roleId == null || roleId <= 0) {
				mv.addObject("errorMessage", "Please select a role.");
				return mv;
			}

			roleMenuService.deleteByRoleId(roleId);

			if (roleMenuBean.getInsertList() != null) {
				for (RoleMenuBean selectedMenu : roleMenuBean.getInsertList()) {
					RoleMenuBean menuBean = new RoleMenuBean();
					menuBean.setRoleId(roleId);
					menuBean.setCreatedOn(new Date());

					if (loggedInUser != null) {
						menuBean.setCreatedBy(loggedInUser.getId());
					}

					menuBean.setActive(selectedMenu.getActive());
					menuBean.setMenuParent(selectedMenu);
					menuBean.setInsertRecord(selectedMenu.getInsertRecord());
					menuBean.setUpdateRecord(selectedMenu.getUpdateRecord());
					menuBean.setDisableRecord(selectedMenu.getDisableRecord());
					menuBean.setDisplayRecord(selectedMenu.getDisplayRecord());
					RoleMenuModel model = RoleMenuBean.prepareModel(menuBean);

					roleMenuService.save(model);
				}
			}

			// Reload saved permissions.
			List<RoleMenuBean> menuParents = getMenusForRole(roleId);
			mv.addObject("menuParents", menuParents);
			mv.addObject("roleMenu", roleMenuBean);
			mv.addObject("successMessage", "Role menu successfully saved.");

		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error saving role menu", e);
			mv.addObject("errorMessage", "Unable to save role menu.");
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

	// Helper: Load Menus For Role
	private List<RoleMenuBean> getMenusForRole(Integer roleId) {
		if (roleId == null || roleId <= 0) {
			return new ArrayList<>();
		}

		List<RoleMenuBean> assignedMenus = RoleMenuBean.prepareListBean(roleMenuService.findMenusByRoleId(roleId));
		List<RoleMenuBean> menuParents = RoleMenuBean.prepareListBean(roleMenuService.findParentMenus());

		// Apply existing permissions to parent menus.

		if (assignedMenus != null) {
			for (RoleMenuBean menuType : menuParents) {
				for (RoleMenuBean assigned : assignedMenus) {
					if (assigned.getMenuParent() != null && menuType.getId() == assigned.getMenuParent().getId()) {
						menuType.setInsertRecord(assigned.getInsertRecord());
						menuType.setUpdateRecord(assigned.getUpdateRecord());
						menuType.setDisableRecord(assigned.getDisableRecord());
						menuType.setDisplayRecord(assigned.getDisplayRecord());
						menuType.setActive(assigned.getActive());
						break;
					}
				}
			}
		}

		return menuParents;
	}
}
