package com.psipl.config;

import java.io.IOException;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.web.filter.OncePerRequestFilter;

public class SecurityHeadersFilter extends OncePerRequestFilter {

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		// 1. Content Security Policy (CSP) - Controls resources the browser is allowed to load
		response.setHeader("Content-Security-Policy", 
				"default-src 'self'; " +
				"script-src 'self' http://localhost:5252/nfc; " +
				"style-src 'self' 'unsafe-inline'; " +
				"img-src 'self' data:;");

		// 2. Prevent Clickjacking attacks (Disallow framing from other sites)
		response.setHeader("X-Frame-Options", "SAMEORIGIN");

		// 3. Prevent MIME-type sniffing (Forces browser to respect declared Content-Type)
		response.setHeader("X-Content-Type-Options", "nosniff");

		// 4. HTTP Strict Transport Security (HSTS) - Enforces HTTPS connections (Enable only if using HTTPS)
		response.setHeader("Strict-Transport-Security", "max-age=31536000; includeSubDomains");

		// 5. Referrer Policy - Controls how much referrer information is sent with requests
		response.setHeader("Referrer-Policy", "strict-origin-when-cross-origin");

		// 6. Permissions Policy (formerly Feature-Policy) - Restricts browser features/APIs (camera, geolocation, etc.)
		response.setHeader("Permissions-Policy", "geolocation=(self), microphone=(), camera=()");

		filterChain.doFilter(request, response);
	}
}