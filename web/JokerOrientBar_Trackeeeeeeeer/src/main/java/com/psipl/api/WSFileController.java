package com.psipl.api;

import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.psipl.common.Common;

@CrossOrigin(maxAge = 3600L)
@ComponentScan({ "com.psipl" })
@RestController
public class WSFileController {

	@RequestMapping({ "/viewFile/{fileName:.+}" })
	public void viewFile(HttpServletRequest request, HttpServletResponse response,
			@PathVariable("fileName") String fileName) {

		try {
			if (fileName != null) {
				Path file = Paths.get(Common.ducumentPath, fileName);
				if (Files.exists(file, new LinkOption[0])) {
					String contentType = request.getServletContext().getMimeType(file.toString());
					if (contentType == null) {
						contentType = "application/octet-stream";
					}
					response.setContentType(contentType);
					response.addHeader("Content-Disposition", "inline; filename=" + fileName);
					Files.copy(file, response.getOutputStream());
					response.getOutputStream().flush();
				} else {
					response.setStatus(404);
					response.getWriter().write("File not found: " + file.toString());
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			response.setStatus(500);
		}
	}

	@RequestMapping({ "/downloadFile/{fileName:.+}" })
	public void downloadFile(HttpServletRequest request, HttpServletResponse response,
			@PathVariable("fileName") String fileName) {

		try {
			if (fileName != null) {
				Path file = Paths.get(Common.ducumentPath, fileName);
				if (Files.exists(file, new LinkOption[0])) {
					response.setContentType("application/octet-stream");
					response.addHeader("Content-Disposition", "attachment; filename=" + fileName);
					Files.copy(file, response.getOutputStream());
					response.getOutputStream().flush();
				} else {
					response.setStatus(404);
					response.getWriter().write("File not found: " + file.toString());
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			response.setStatus(500);
		}
	}

}