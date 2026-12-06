package com.psipl.common;

import java.util.Calendar;
import java.util.Date;

import javax.naming.Context;
import javax.naming.InitialContext;

public class Common {
	public static String loggingPath = "C:\\Log";
	public static String ducumentPath = "C:\\Log";
	public static String loggingEnableFlag = "N";

	public Common() {
		try {

		} catch (Exception e) {
			System.err.println("Could not initialize :" + e.getMessage());
		}
	}

	static {
		try {
			Context env = (Context) (new InitialContext()).lookup("java:comp/env");
			loggingPath = (String) env.lookup("loggingPath");
			ducumentPath = (String) env.lookup("ducumentPath");
			loggingEnableFlag = (String) env.lookup("loggingEnableFlag");

		} catch (Exception ex) {
			System.err.println(ex.getMessage());
		}
	}

	public static Date getEndDate(Date date) {
		if (date == null) {
			return null;
		} else {
			Calendar cal = Calendar.getInstance();
			cal.setTime(date);
			cal.set(11, 23);
			cal.set(12, 59);
			cal.set(13, 58);
			cal.set(14, 999);
			return cal.getTime();
		}
	}

	public static Date geStartDate(Date date) {
		if (date == null) {
			return null;
		} else {
			Calendar cal = Calendar.getInstance();
			cal.setTime(date);
			cal.set(11, 0);
			cal.set(12, 0);
			cal.set(13, 0);
			cal.set(14, 999);
			return cal.getTime();
		}
	}

	// String → Hex
	public static String stringToHex(String input) {
		StringBuilder hex = new StringBuilder();
		for (byte b : input.getBytes(java.nio.charset.StandardCharsets.UTF_8)) {
			hex.append(String.format("%02x", b & 0xff));
		}
		return hex.toString();
	}

	// Hex → String
	public static String hexToString(String hex) {
		byte[] bytes = new byte[hex.length() / 2];
		for (int i = 0; i < hex.length(); i += 2) {
			bytes[i / 2] = (byte) Integer.parseInt(hex.substring(i, i + 2), 16);
		}
		return new String(bytes, java.nio.charset.StandardCharsets.UTF_8);
	}

	public static String generateStudentUrl(String serialNumber) {
		String serialNumber1 = serialNumber != null ? serialNumber : serialNumber;
		String hexSerialNumber = Common.stringToHex(serialNumber1);

		return "http://localhost:8080/StartApplication/students?id=" + hexSerialNumber;
	}

}
