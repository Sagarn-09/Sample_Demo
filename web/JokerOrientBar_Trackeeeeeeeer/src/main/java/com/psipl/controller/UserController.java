package com.psipl.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.psipl.bean.RoleBean;
import com.psipl.bean.UserBean;
import com.psipl.common.Logger;
import com.psipl.model.UserModel;
import com.psipl.service.RoleService;
import com.psipl.service.UserService;

@Controller
public class UserController {

	@Autowired
	private UserService userService;

	@Autowired
	RoleService roleService;

//	@Autowired
//	private BCryptPasswordEncoder passwordEncoder;

	@ModelAttribute
	public void addingCommonObject(Model model, HttpServletRequest request) {
		model.addAttribute("userRoll", RoleBean.prepareListBean(roleService.findAll()));
	}

	@RequestMapping(value = "/display-user", method = RequestMethod.GET)
	public ModelAndView displayUsers() {

		ModelAndView mv = new ModelAndView("pages/user/displayuser");

		try {
			List<UserModel> users = userService.findAll();
			mv.addObject("userList", UserBean.prepareListBean(users));
		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error loading users", e);
			mv.addObject("errorMessage", "Unable to load users.");
		}

		return mv;
	}

	
	
	@RequestMapping(value = "/change-password", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView changePassword(@ModelAttribute("command") UserBean bean, BindingResult result,
	        HttpServletRequest request) {

	    ModelAndView mv = new ModelAndView("pages/user/changePassword");

	    try {
	        String method = request.getMethod();
	        String action = request.getParameter("mm");

	        if ("GET".equalsIgnoreCase(method)) {
	            // Clear password fields on GET so database values are never pre-filled/exposed
	            bean.setPassword(null);
	            
	        } else if ("POST".equalsIgnoreCase(method) && "save-password".equals(action)) {
	            
	            String userName = bean.getUserName();
	            String currentPassword = request.getParameter("currentPassword");
	            String newPassword = bean.getPassword();
	            String confirmPassword = request.getParameter("confirmPassword");

	            // Basic validation checks
	            if (userName == null || userName.trim().isEmpty()) {
	                mv.addObject("errorMessage", "User Name is required.");
	                return mv;
	            }

	            if (currentPassword == null || currentPassword.isEmpty()) {
	                mv.addObject("errorMessage", "Current Password is required.");
	                return mv;
	            }

	            // 1. Verify current password against database record
	            boolean isValidPassword = userService.verifyCurrentPassword(userName, currentPassword);
	            if (!isValidPassword) {
	                mv.addObject("errorMessage", "Incorrect current password.");
	                return mv;
	            }

	            // 2. Validate new password matching
	            if (newPassword == null || !newPassword.equals(confirmPassword)) {
	                mv.addObject("errorMessage", "New Password and Re-Entered Password do not match.");
	                return mv;
	            }

	            // Prevent setting the same password again
	            if (currentPassword.equals(newPassword)) {
	                mv.addObject("errorMessage", "New password cannot be the same as your current password.");
	                return mv;
	            }

	            // 3. Update the new password in the database
	            boolean isUpdated = userService.updatePassword(userName, newPassword);
	            
	            if (isUpdated) {
	                mv.addObject("successMessage", "Password changed successfully!");
	                bean.setPassword(null); // Clear bean password field
	            } else {
	                mv.addObject("errorMessage", "Failed to update password. User not found or database error.");
	            }
	        }

	        mv.addObject("selectedProcess", request.getParameter("processName"));

	    } catch (Exception e) {
	        e.printStackTrace();
	        mv.addObject("errorMessage", "Unable to process password change request due to a system error.");
	    }
	    
	    return mv;
	}
	
//	@RequestMapping(value = "/add-user", method = RequestMethod.GET)
//	public ModelAndView addUserPage() {
//		ModelAndView mv = new ModelAndView("pages/user/adduser");
//		mv.addObject("user", new UserBean());
//		return mv;
//	}

//	@RequestMapping(value = "/save-user", method = RequestMethod.POST)
//	public ModelAndView saveUser(@ModelAttribute("user") @Validated UserBean userBean, BindingResult result,
//			HttpServletRequest request, RedirectAttributes redirectAttributes) {
//
//		ModelAndView mv = new ModelAndView("pages/user/adduser");
//
//		try {
//			if (result.hasErrors()) {
//				return mv;
//			}
//
//			// Validate and clean email
//			if (userBean.getUserName() == null || userBean.getUserName().trim().isEmpty()) {
//				mv.addObject("errorMessage", "UserName is required.");
//				mv.addObject("user", userBean);
//				return mv;
//			}
//
//			String userName = userBean.getUserName().trim().toLowerCase();
//			userBean.setUserName(userName);
//
//			boolean newUser = userBean.getId() == null || userBean.getId() <= 0;
//			UserModel existingUser = userService.findByEmail(userName);
//
//			if (existingUser != null) {
//				boolean differentRecord = newUser || !Objects.equals(existingUser.getId(), userBean.getId());
//				if (differentRecord) {
//					mv.addObject("errorMessage", "User Name already in use. Please try another User Name.");
//					mv.addObject("user", userBean);
//					return mv;
//				}
//			}
//
//			UserBean loggedInUser = getLoggedInUser(request);
//			Date now = new Date();
//
//			if (newUser) {
//				userBean.setCreatedOn(now);
//				if (loggedInUser != null) {
//					userBean.setCreatedBy(loggedInUser.getId());
//				}
//				if (userBean.getPassword() != null && !userBean.getPassword().trim().isEmpty()) {
//					userBean.setPassword(passwordEncoder.encode(userBean.getPassword()));
//				}
//			} else {
//				if (userBean.getPassword() == null || userBean.getPassword().trim().isEmpty()) {
//					UserModel dbUser = userService.findById(userBean.getId());
//					if (dbUser != null) {
//						userBean.setPassword(dbUser.getPassword());
//					}
//				} else {
//					userBean.setPassword(passwordEncoder.encode(userBean.getPassword()));
//				}
//			}
//
//			UserModel model = UserBean.prepareModel(userBean);
//			userService.save(model);
//
//			redirectAttributes.addFlashAttribute("successMessage", "User successfully saved.");
//			return new ModelAndView("redirect:/display-user?mm=display-user");
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			Logger.logError("Error saving user", e);
//			mv.addObject("errorMessage", "Unable to save user.");
//			mv.addObject("user", userBean);
//			return mv;
//		}
//	}

//	@RequestMapping(value = "/edit-user", method = RequestMethod.GET)
//	public ModelAndView editUser(@ModelAttribute("command") UserBean bean, BindingResult result) {
//
//		ModelAndView mv = new ModelAndView("pages/user/adduser");
//
//		try {
//			if (result.hasErrors()) {
//				return mv;
//			}
//
//			if (bean.getId() == null || bean.getId() <= 0) {
//				return new ModelAndView("redirect:/display-user?mm=display-user");
//			}
//
//			UserModel model = userService.findById(bean.getId());
//			if (model == null) {
//				return new ModelAndView("redirect:/display-user?mm=display-user");
//			}
//
//			mv.addObject("user", UserBean.prepareBean(model));
//		} catch (Exception e) {
//			e.printStackTrace();
//			Logger.logError("Error loading user for edit", e);
//			return new ModelAndView("redirect:/display-user?mm=display-user");
//		}
//
//		return mv;
//	}

	@RequestMapping(value = "/view-user/{id}", method = RequestMethod.GET)
	public ModelAndView viewUser(@PathVariable("id") Integer id) {

		ModelAndView mv = new ModelAndView("pages/user/viewuser");

		try {
			if (id == null || id <= 0) {
				return new ModelAndView("redirect:/display-user?mm=display-user");
			}

			UserModel model = userService.findById(id);
			if (model == null) {
				return new ModelAndView("redirect:/display-user?mm=display-user");
			}

			mv.addObject("user", UserBean.prepareBean(model));
		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error loading user for view", e);
			return new ModelAndView("redirect:/display-user?mm=display-user");
		}

		return mv;
	}

//	@RequestMapping(value = "/delete-user/{id}", method = RequestMethod.POST)
//	public ModelAndView deleteUser(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
//		try {
//			if (id != null && id > 0) {
//				userService.delete(id);
//				redirectAttributes.addFlashAttribute("successMessage", "User successfully deleted.");
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//			Logger.logError("Error deleting user", e);
//		}
//
//		return new ModelAndView("redirect:/display-user?mm=display-user");
//	}
//
//	private UserBean getLoggedInUser(HttpServletRequest request) {
//		HttpSession session = request.getSession(false);
//		if (session == null) {
//			return null;
//		}
//		Object user = session.getAttribute("loggedInUser");
//		if (user instanceof UserBean) {
//			return (UserBean) user;
//		}
//		return null;
//	}
}