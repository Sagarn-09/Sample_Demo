package com.psipl.config;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import com.psipl.bean.UserBean;

@Component
public class AuthenticationInterceptor implements HandlerInterceptor {

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {

		String uri = request.getRequestURI();
		request.getSession().setAttribute("mm", request.getParameter("mm"));
		request.getSession().setAttribute("uri", uri);

		// Bypass checks for Ajax, Mobile, APIs, resources, and auth pages
		boolean isAjax = "XMLHttpRequest".equals(request.getHeader("X-Requested-With"));
		String ua = request.getHeader("User-Agent");
		boolean isMobile = ua != null
				&& (ua.contains("Mobile") || ua.contains("Android") || ua.contains("Apache-HttpClient"));

		if (isAjax || isMobile || uri.contains("log") || uri.contains("resource") || uri.contains("api")
				|| uri.endsWith("login") || uri.endsWith("logout") || uri.contains("students")
				|| uri.contains("viewFile") || uri.contains("downloadFile")) {
			return true;
		}

		// Enforce authentication
		UserBean user = (UserBean) request.getSession().getAttribute("loggedInUser");
		if (user == null) {
			response.sendRedirect("login");
			return false;
		}

		return true;
	}

	@Override
	public void afterCompletion(HttpServletRequest arg0, HttpServletResponse arg1, Object arg2, Exception arg3)
			throws Exception {
		// TODO Auto-generated method stub

	}

	@Override
	public void postHandle(HttpServletRequest arg0, HttpServletResponse arg1, Object arg2, ModelAndView arg3)
			throws Exception {
		// TODO Auto-generated method stub

	}
}