package com.psipl.controller;

import java.io.File;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.psipl.bean.POMasterBean;
import com.psipl.common.Logger;
import com.psipl.model.ClientMasterModel;
import com.psipl.model.POMasterModel;
import com.psipl.service.ClientService;
import com.psipl.service.DepartmentwiseService;
import com.psipl.service.HoldReasonMasterService;
import com.psipl.service.JobCategoryService;
import com.psipl.service.JobDetailService;
import com.psipl.service.PoMasterService;
import com.psipl.service.SecurityFeaturesService;

@Controller
public class PoMasterController {

	SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");

	@Autowired
	private JobDetailService jobDetailService;

	@Autowired
	private ClientService clientService;

	@Autowired
	private HoldReasonMasterService holdReasonMasterService;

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
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy");
		dateFormat.setLenient(false);
		binder.registerCustomEditor(Date.class, new CustomDateEditor(dateFormat, true));
	}

	@ModelAttribute
	public void addingCommonObject(Model model, HttpServletRequest request) {
		model.addAttribute("processNames", departmentwiseService.findDistinctProcessNames());
		model.addAttribute("clientList", clientService.getClientList());
		model.addAttribute("categoryList", jobCategoryService.getJobCategoryList());

		model.addAttribute("salesList", jobDetailService.findUsersByType("Sales"));
		model.addAttribute("inchargeList", jobDetailService.findInchargeUsers());
		model.addAttribute("securityFeaturesList", securityFeaturesService.getSecurityFeaturesList());
		model.addAttribute("holdReasonMasterList", holdReasonMasterService.getActiveHoldReasons());

	}

//	@RequestMapping(value = "/po-master", method = { RequestMethod.GET, RequestMethod.POST })
//	public ModelAndView displayAndSavePOMaster(@ModelAttribute("poMaster") POMasterBean bean, BindingResult result,
//			@RequestParam(value = "newClientName", required = false) String newClientName, HttpServletRequest request,
//			RedirectAttributes redirectAttributes) {
//
//		ModelAndView mv = new ModelAndView("pages/JobDetails/poMaster");
//
//		try {
//			if ("POST".equalsIgnoreCase(request.getMethod())) {
//
//				MultipartHttpServletRequest multipartRequest = null;
//				if (request instanceof MultipartHttpServletRequest) {
//					multipartRequest = (MultipartHttpServletRequest) request;
//				}
//
//				// 1. Resolve Client Name (Selected Client Name OR Entered New Client Name)
//				String clientFolderName = null;
//				String typedNewClient = (newClientName != null && !newClientName.trim().isEmpty())
//						? newClientName.trim()
//						: (request.getParameter("newClientName") != null ? request.getParameter("newClientName").trim()
//								: null);
//
//				String rawClientId = request.getParameter("clientID.clientMasterAutoId");
//				FieldError clientFieldErr = result.getFieldError("clientID.clientMasterAutoId");
//				String rejectedClientVal = (clientFieldErr != null && clientFieldErr.getRejectedValue() != null)
//						? String.valueOf(clientFieldErr.getRejectedValue()).trim()
//						: null;
//
//				boolean isAddNew = "ADD NEW".equalsIgnoreCase(rawClientId) || "ADD_NEW".equalsIgnoreCase(rawClientId)
//						|| "ADD NEW".equalsIgnoreCase(rejectedClientVal)
//						|| "ADD_NEW".equalsIgnoreCase(rejectedClientVal)
//						|| (typedNewClient != null && !typedNewClient.isEmpty());
//
//				if (isAddNew && typedNewClient != null && !typedNewClient.isEmpty()) {
//					clientFolderName = typedNewClient;
//					bean.setClientName(clientFolderName);
//					bean.setClientID(null);
//				} else {
//					Integer clientId = (bean.getClientID() != null) ? bean.getClientID().getClientMasterAutoId() : null;
//					if (clientId == null && rawClientId != null && !rawClientId.trim().isEmpty()) {
//						try {
//							clientId = Integer.parseInt(rawClientId.trim());
//						} catch (NumberFormatException ignored) {
//						}
//					}
//
//					if (clientId != null) {
//						List<ClientMasterModel> allClients = clientService.getClientList();
//						if (allClients != null) {
//							for (ClientMasterModel c : allClients) {
//								if (c.getClientMasterAutoId() != null && c.getClientMasterAutoId().equals(clientId)) {
//									clientFolderName = c.getClientName();
//									bean.setClientName(clientFolderName);
//									break;
//								}
//							}
//						}
//					}
//				}
//
//				if (clientFolderName == null || clientFolderName.trim().isEmpty()) {
//					throw new IllegalArgumentException("Please select a Client Name or enter a New Client Name.");
//				}
//
//				// 2. Resolve Financial Year Folder Name (e.g., 2026-27 from PO Entry Date)
//				Date refDate = (bean.getPoEntryDate() != null) ? bean.getPoEntryDate() : new Date();
//				String fyFolderName = getFinancialYear(refDate);
//
//				// 3. Construct Directory Path: D:\PO\<ClientName>\<FinancialYear>\
//				String targetDirPath = "D:" + File.separator + "PO" + File.separator
//						+ sanitizeFolderName(clientFolderName) + File.separator + fyFolderName;
//
//				File uploadDir = new File(targetDirPath);
//				if (!uploadDir.exists()) {
//					uploadDir.mkdirs();
//				}
//
//				// 4. Save Files (or blank "" when not uploaded) and set file paths in the bean
//				String docPath = "";
//				String doc1Path = "";
//				String doc2Path = "";
//				String doc3Path = "";
//				String doc4Path = "";
//
//				if (multipartRequest != null) {
//					docPath = saveFile(multipartRequest.getFile("approvedDesignFile"), targetDirPath);
//					doc1Path = saveFile(multipartRequest.getFile("poTenderDoc1"), targetDirPath);
//					doc2Path = saveFile(multipartRequest.getFile("poTenderDoc2"), targetDirPath);
//					doc3Path = saveFile(multipartRequest.getFile("poTenderDoc3"), targetDirPath);
//					doc4Path = saveFile(multipartRequest.getFile("poTenderDoc4"), targetDirPath);
//				}
//
//				bean.setDocument(docPath != null ? docPath : "");
//				bean.setDocument1(doc1Path != null ? doc1Path : "");
//				bean.setDocument2(doc2Path != null ? doc2Path : "");
//				bean.setDocument3(doc3Path != null ? doc3Path : "");
//				bean.setDocument4(doc4Path != null ? doc4Path : "");
//
//				// 5. Set flags (0/1 booleans) and blank strings instead of null
//				String extCheckboxParam = request.getParameter("isExtendable");
//				boolean isExtendableChecked = "true".equalsIgnoreCase(extCheckboxParam)
//						|| "on".equalsIgnoreCase(extCheckboxParam) || "1".equalsIgnoreCase(extCheckboxParam);
//				bean.setIsExtendable(isExtendableChecked);
//
//				bean.setIsExtended(Boolean.FALSE);
//				bean.setIsDeleted(Boolean.FALSE);
//				bean.setIsTerminated(Boolean.FALSE);
//
//				bean.setNote(bean.getNote() == null ? "" : bean.getNote().trim());
//				bean.setTenderNo(bean.getTenderNo() == null ? "" : bean.getTenderNo().trim());
//
//				Date selectedToDate = bean.getPoEndDate();
//				if (selectedToDate != null) {
//					bean.setPoEndDate(selectedToDate);
//					bean.setActualPOEndDate(selectedToDate);
//				}
//
//				if (Boolean.TRUE.equals(bean.getIsExtendable())) {
//					Date extDate = bean.getActualPOEndDate();
//
//					String extYearsParam = request.getParameter("extensionYears");
//					if (extYearsParam != null && !extYearsParam.trim().isEmpty()) {
//						try {
//							int yearsToAdd = Integer.parseInt(extYearsParam.trim());
//							Date baseDate = (selectedToDate != null) ? selectedToDate
//									: ((bean.getPoEntryDate() != null) ? bean.getPoEntryDate() : new Date());
//
//							Calendar cal = Calendar.getInstance();
//							cal.setTime(baseDate);
//							cal.add(Calendar.YEAR, yearsToAdd);
//							extDate = cal.getTime();
//						} catch (NumberFormatException ignored) {
//						}
//					}
//
//					if (extDate != null) {
//						bean.setActualPOEndDate(extDate);
//					}
//				}
//
//				if (bean.getPoBalance() == null && bean.getPoQty() != null) {
//					bean.setPoBalance(bean.getPoQty());
//				}
//
//				if (bean.getCategoryID() != null && bean.getCategoryID().getJobCategoryMasterAutoId() == null) {
//					bean.setCategoryID(null);
//				}
//
//				System.out.println(bean.toString());
//				POMasterModel model = POMasterBean.prepareModel(bean);
//
//				if (model.getNote() == null) model.setNote("");
//				if (model.getTenderNo() == null) model.setTenderNo("");
//				if (model.getTerminationReason() == null) model.setTerminationReason("");
//				if (model.getDocument() == null) model.setDocument("");
//				if (model.getDocument1() == null) model.setDocument1("");
//				if (model.getDocument2() == null) model.setDocument2("");
//				if (model.getDocument3() == null) model.setDocument3("");
//				if (model.getDocument4() == null) model.setDocument4("");
//
//				if (isAddNew) {
//					ClientMasterModel clientModel = new ClientMasterModel();
//					clientModel.setClientName(clientFolderName.trim());
//					clientService.save(clientModel);
//					model.setClientID(clientModel);
//				}
//
//				poMasterService.savePOMaster(model);
//
//				redirectAttributes.addFlashAttribute("successMessage",
//						"PO Master saved successfully and files uploaded!");
//				return new ModelAndView("redirect:/po-master?mm=display-poMaster");
//			}
//
//			populateClientLists(mv);
//			mv.addObject("currentDate", new Date());
//			mv.addObject("poMaster", bean);
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			populateClientLists(mv);
//			mv.addObject("currentDate", new Date());
//			mv.addObject("poMaster", bean);
//			mv.addObject("errorMessage", "Error processing request: " + e.getMessage());
//		}
//
//		return mv;
//	}
//	
//	@RequestMapping(value = "/po-master/get-po-end-date", method = RequestMethod.GET)
//	@ResponseBody
//	public Map<String, String> getPoEndDate(@RequestParam("clientID") Long clientID,
//			@RequestParam("poNo") String poNo) {
//		Map<String, String> response = new HashMap<>();
//		Date poEndDate = poMasterService.getPoEndDateByClientAndPoNo(clientID, poNo);
//		if (poEndDate != null) {
//			java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd-MMM-yyyy", java.util.Locale.ENGLISH);
//			response.put("poEndDate", sdf.format(poEndDate));
//		} else {
//			response.put("poEndDate", "");
//		}
//		return response;
//	}
//	
//	@RequestMapping(value = "/po-master/extend-po", method = RequestMethod.POST)
//	@ResponseBody
//	public String extendPO(@RequestParam("clientID") Long clientID, @RequestParam("poNo") String poNo,
//			@RequestParam("years") Integer years, @RequestParam("extensionDate") String extensionDateStr) {
//		try {
//			if (clientID == null || poNo == null || poNo.trim().isEmpty() || years == null || years < 1) {
//				return "INVALID_INPUT";
//			}
//			if (extensionDateStr == null || extensionDateStr.trim().isEmpty()) {
//				return "INVALID_EXTENSION_DATE";
//			}
//
//			java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd-MMM-yyyy", java.util.Locale.ENGLISH);
//			sdf.setLenient(false);
//			Date extDate = sdf.parse(extensionDateStr.trim());
//
//			poMasterService.extendPO(clientID, poNo.trim(), years, extDate);
//			return "SUCCESS";
//		} catch (Exception e) {
//			e.printStackTrace();
//			return "ERROR: " + e.getMessage();
//		}
//	}
//
//	private void populateClientLists(ModelAndView mv) {
//		List<ClientMasterModel> clients = clientService.getClientList();
//		mv.addObject("clientList", clients != null ? clients : java.util.Collections.emptyList());
//
//		List<ClientMasterModel> extendableClients = poMasterService.getExtendableClientList();
//		mv.addObject("extendableClientList",
//				extendableClients != null ? extendableClients : java.util.Collections.emptyList());
//	}
//
//	private String getFinancialYear(Date date) {
//		Calendar cal = Calendar.getInstance();
//		cal.setTime(date);
//		int year = cal.get(Calendar.YEAR);
//		int month = cal.get(Calendar.MONTH);
//
//		int startYear = (month >= Calendar.APRIL) ? year : (year - 1);
//		int endYearTwoDigits = (startYear + 1) % 100;
//
//		return String.format("%d-%02d", startYear, endYearTwoDigits);
//	}
//
//	private String saveFile(MultipartFile file, String uploadDirPath) {
//		if (file != null && !file.isEmpty()) {
//			try {
//				String originalName = file.getOriginalFilename();
//				String safeName = (originalName != null) ? Paths.get(originalName).getFileName().toString() : "file";
//				String uniqueFilename = System.currentTimeMillis() + "_" + safeName;
//				Path filePath = Paths.get(uploadDirPath, uniqueFilename);
//				Files.copy(file.getInputStream(), filePath);
//				return filePath.toString();
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		}
//		return "";
//	}
//
//	private String sanitizeFolderName(String folderName) {
//		return folderName.replaceAll("[\\\\/:*?\"<>|]", "_").trim();
//	}

	@RequestMapping(value = "/po-master", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView displayAndSavePOMaster(@ModelAttribute("poMaster") POMasterBean bean, BindingResult result,
			@RequestParam(value = "newClientName", required = false) String newClientName, HttpServletRequest request,
			RedirectAttributes redirectAttributes) {

		ModelAndView mv = new ModelAndView("pages/JobDetails/poMaster");

		try {
			if ("POST".equalsIgnoreCase(request.getMethod())) {

				MultipartHttpServletRequest multipartRequest = null;
				if (request instanceof MultipartHttpServletRequest) {
					multipartRequest = (MultipartHttpServletRequest) request;
				}

				// 1. Resolve Client Name (Selected Client Name OR Entered New Client Name)
				String clientFolderName = null;
				String typedNewClient = (newClientName != null && !newClientName.trim().isEmpty())
						? newClientName.trim()
						: (request.getParameter("newClientName") != null ? request.getParameter("newClientName").trim()
								: null);

				String rawClientId = request.getParameter("clientID.clientMasterAutoId");
				FieldError clientFieldErr = result.getFieldError("clientID.clientMasterAutoId");
				String rejectedClientVal = (clientFieldErr != null && clientFieldErr.getRejectedValue() != null)
						? String.valueOf(clientFieldErr.getRejectedValue()).trim()
						: null;

				boolean isAddNew = "ADD NEW".equalsIgnoreCase(rawClientId) || "ADD_NEW".equalsIgnoreCase(rawClientId)
						|| "ADD NEW".equalsIgnoreCase(rejectedClientVal)
						|| "ADD_NEW".equalsIgnoreCase(rejectedClientVal)
						|| (typedNewClient != null && !typedNewClient.isEmpty());

				if (isAddNew && typedNewClient != null && !typedNewClient.isEmpty()) {
					clientFolderName = typedNewClient;
					bean.setClientName(clientFolderName);
					bean.setClientID(null);
				} else {
					Integer clientId = (bean.getClientID() != null) ? bean.getClientID().getClientMasterAutoId() : null;
					if (clientId == null && rawClientId != null && !rawClientId.trim().isEmpty()) {
						try {
							clientId = Integer.parseInt(rawClientId.trim());
						} catch (NumberFormatException ignored) {
						}
					}

					if (clientId != null) {
						List<ClientMasterModel> allClients = clientService.getClientList();
						if (allClients != null) {
							for (ClientMasterModel c : allClients) {
								if (c.getClientMasterAutoId() != null && c.getClientMasterAutoId().equals(clientId)) {
									clientFolderName = c.getClientName();
									bean.setClientName(clientFolderName);
									break;
								}
							}
						}
					}
				}

				if (clientFolderName == null || clientFolderName.trim().isEmpty()) {
					throw new IllegalArgumentException("Please select a Client Name or enter a New Client Name.");
				}

				// 2. Resolve Financial Year Folder Name (e.g., 2026-27 from PO Entry Date)
				Date refDate = (bean.getPoEntryDate() != null) ? bean.getPoEntryDate() : new Date();
				String fyFolderName = getFinancialYear(refDate);

				// 3. Construct Directory Path: D:\PO\<ClientName>\<FinancialYear>\
				String targetDirPath = "D:" + File.separator + "PO" + File.separator
						+ sanitizeFolderName(clientFolderName) + File.separator + fyFolderName;

				File uploadDir = new File(targetDirPath);
				if (!uploadDir.exists()) {
					uploadDir.mkdirs();
				}

				// 4. Save Files (or blank "" when not uploaded) and set file paths in the bean
				String docPath = "";
				String doc1Path = "";
				String doc2Path = "";
				String doc3Path = "";
				String doc4Path = "";

				if (multipartRequest != null) {
					docPath = saveFile(multipartRequest.getFile("approvedDesignFile"), targetDirPath);
					doc1Path = saveFile(multipartRequest.getFile("poTenderDoc1"), targetDirPath);
					doc2Path = saveFile(multipartRequest.getFile("poTenderDoc2"), targetDirPath);
					doc3Path = saveFile(multipartRequest.getFile("poTenderDoc3"), targetDirPath);
					doc4Path = saveFile(multipartRequest.getFile("poTenderDoc4"), targetDirPath);
				}

				bean.setDocument(docPath != null ? docPath : "");
				bean.setDocument1(doc1Path != null ? doc1Path : "");
				bean.setDocument2(doc2Path != null ? doc2Path : "");
				bean.setDocument3(doc3Path != null ? doc3Path : "");
				bean.setDocument4(doc4Path != null ? doc4Path : "");

				// 5. Set flags (0/1 booleans) and blank strings instead of null
				String extCheckboxParam = request.getParameter("isExtendable");
				boolean isExtendableChecked = "true".equalsIgnoreCase(extCheckboxParam)
						|| "on".equalsIgnoreCase(extCheckboxParam) || "1".equalsIgnoreCase(extCheckboxParam);
				bean.setIsExtendable(isExtendableChecked);

				bean.setIsExtended(Boolean.FALSE);
				bean.setIsDeleted(Boolean.FALSE);
				bean.setIsTerminated(Boolean.FALSE);

				bean.setNote(bean.getNote() == null ? "" : bean.getNote().trim());
				bean.setTenderNo(bean.getTenderNo() == null ? "" : bean.getTenderNo().trim());

				Date selectedToDate = bean.getPoEndDate();
				if (selectedToDate != null) {
					bean.setPoEndDate(selectedToDate);
					bean.setActualPOEndDate(selectedToDate);
				}

				if (Boolean.TRUE.equals(bean.getIsExtendable())) {
					Date extDate = bean.getActualPOEndDate();

					String extYearsParam = request.getParameter("extensionYears");
					if (extYearsParam != null && !extYearsParam.trim().isEmpty()) {
						try {
							int yearsToAdd = Integer.parseInt(extYearsParam.trim());
							Date baseDate = (selectedToDate != null) ? selectedToDate
									: ((bean.getPoEntryDate() != null) ? bean.getPoEntryDate() : new Date());

							Calendar cal = Calendar.getInstance();
							cal.setTime(baseDate);
							cal.add(Calendar.YEAR, yearsToAdd);
							extDate = cal.getTime();
						} catch (NumberFormatException ignored) {
						}
					}

					if (extDate != null) {
						bean.setActualPOEndDate(extDate);
					}
				}

				if (bean.getPoBalance() == null && bean.getPoQty() != null) {
					bean.setPoBalance(bean.getPoQty());
				}

				if (bean.getCategoryID() != null && bean.getCategoryID().getJobCategoryMasterAutoId() == null) {
					bean.setCategoryID(null);
				}

				POMasterModel model = POMasterBean.prepareModel(bean);

				if (model.getNote() == null)
					model.setNote("");
				if (model.getTenderNo() == null)
					model.setTenderNo("");
				if (model.getTerminationReason() == null)
					model.setTerminationReason("");
				if (model.getDocument() == null)
					model.setDocument("");
				if (model.getDocument1() == null)
					model.setDocument1("");
				if (model.getDocument2() == null)
					model.setDocument2("");
				if (model.getDocument3() == null)
					model.setDocument3("");
				if (model.getDocument4() == null)
					model.setDocument4("");

				if (isAddNew) {
					ClientMasterModel clientModel = new ClientMasterModel();
					clientModel.setClientName(clientFolderName.trim());
					clientService.save(clientModel);
					model.setClientID(clientModel);
				}

				poMasterService.savePOMaster(model);

				redirectAttributes.addFlashAttribute("successMessage",
						"PO Master saved successfully and files uploaded!");
				return new ModelAndView("redirect:/po-master?mm=display-poMaster");
			}

			populateClientLists(mv);
			mv.addObject("currentDate", new Date());
			mv.addObject("poMaster", bean);

		} catch (Exception e) {
			e.printStackTrace();
			populateClientLists(mv);
			mv.addObject("currentDate", new Date());
			mv.addObject("poMaster", bean);
			mv.addObject("errorMessage", "Error processing request: " + e.getMessage());
		}

		return mv;
	}

	@RequestMapping(value = "/po-master/get-po-end-date", method = RequestMethod.GET)
	@ResponseBody
	public Map<String, String> getPoEndDate(@RequestParam("clientID") Long clientID,
			@RequestParam("poNo") String poNo) {
		Map<String, String> response = new HashMap<>();
		Date poEndDate = poMasterService.getPoEndDateByClientAndPoNo(clientID, poNo);
		if (poEndDate != null) {
			java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd-MMM-yyyy", java.util.Locale.ENGLISH);
			response.put("poEndDate", sdf.format(poEndDate));
		} else {
			response.put("poEndDate", "");
		}
		return response;
	}

	private Date parseFlexibleDate(String dateStr) throws java.text.ParseException {
		String trimmed = dateStr.trim();
		if (trimmed.length() >= 10 && trimmed.matches("^\\d{4}-\\d{2}-\\d{2}.*")) {
			trimmed = trimmed.substring(0, 10);
		}

		java.time.format.DateTimeFormatter[] formatters = new java.time.format.DateTimeFormatter[] {
				java.time.format.DateTimeFormatter.ofPattern("dd-MMM-uuuu", java.util.Locale.ENGLISH),
				java.time.format.DateTimeFormatter.ofPattern("d-MMM-uuuu", java.util.Locale.ENGLISH),
				java.time.format.DateTimeFormatter.ISO_LOCAL_DATE,
				java.time.format.DateTimeFormatter.ofPattern("dd-MM-uuuu", java.util.Locale.ENGLISH) };

		for (java.time.format.DateTimeFormatter fmt : formatters) {
			try {
				java.time.LocalDate ld = java.time.LocalDate.parse(trimmed, fmt);
				int year = ld.getYear();
				if (year < 1753 || year > 9999) {
					throw new java.text.ParseException("Year out of SQL Server range: " + year, 0);
				}
				return Date.from(ld.atStartOfDay(java.time.ZoneId.systemDefault()).toInstant());
			} catch (java.time.format.DateTimeParseException ignored) {
			}
		}

		throw new java.text.ParseException("Unparseable date: " + dateStr, 0);
	}

	@RequestMapping(value = "/po-master/extend-po", method = RequestMethod.POST)
	@ResponseBody
	public String extendPO(@RequestParam("clientID") Long clientID, @RequestParam("poNo") String poNo,
			@RequestParam("years") Integer years, @RequestParam("extensionDate") String extensionDateStr) {
		try {
			if (clientID == null || poNo == null || poNo.trim().isEmpty() || years == null || years < 1) {
				return "INVALID_INPUT";
			}
			if (extensionDateStr == null || extensionDateStr.trim().isEmpty()) {
				return "INVALID_EXTENSION_DATE";
			}

			Date extDate = parseFlexibleDate(extensionDateStr);
			poMasterService.extendPO(clientID, poNo.trim(), years, extDate);
			return "SUCCESS";
		} catch (Exception e) {
			e.printStackTrace();
			Throwable root = e;
			while (root.getCause() != null && root.getCause() != root) {
				root = root.getCause();
			}
			return "ERROR: " + root.getMessage();
		}
	}

	
	private void populateClientLists(ModelAndView mv) {
		List<ClientMasterModel> clients = clientService.getClientList();
		mv.addObject("clientList", clients != null ? clients : java.util.Collections.emptyList());

		List<ClientMasterModel> extendableClients = poMasterService.getExtendableClientList();
		mv.addObject("extendableClientList",
				extendableClients != null ? extendableClients : java.util.Collections.emptyList());
	}

	private String getFinancialYear(Date date) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		int year = cal.get(Calendar.YEAR);
		int month = cal.get(Calendar.MONTH);

		int startYear = (month >= Calendar.APRIL) ? year : (year - 1);
		int endYearTwoDigits = (startYear + 1) % 100;

		return String.format("%d-%02d", startYear, endYearTwoDigits);
	}

	private String saveFile(MultipartFile file, String uploadDirPath) {
		if (file != null && !file.isEmpty()) {
			try {
				String originalName = file.getOriginalFilename();
				String safeName = (originalName != null) ? Paths.get(originalName).getFileName().toString() : "file";
				String uniqueFilename = System.currentTimeMillis() + "_" + safeName;
				Path filePath = Paths.get(uploadDirPath, uniqueFilename);
				Files.copy(file.getInputStream(), filePath);
				return filePath.toString();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return "";
	}

	private String sanitizeFolderName(String folderName) {
		return folderName.replaceAll("[\\\\/:*?\"<>|]", "_").trim();
	}

	@RequestMapping(value = "/po-master/get-extendable-pos-by-client", method = RequestMethod.GET)
	@ResponseBody
	public List<String> getExtendablePoNumbersByClient(@RequestParam("clientID") Long clientID) {
		return poMasterService.findExtendablePoNumbersByClientId(clientID);
	}

	@RequestMapping(value = "/po-master/get-pos-by-client", method = RequestMethod.GET)
	@ResponseBody
	public List<String> getPoNumbersByClient(@RequestParam("clientID") Long clientID) {
		return poMasterService.findPoNumbersByClientId(clientID);
	}

	// to fetch PO balance when a PO number is selected
	@RequestMapping(value = "/po-master/get-po-balance", method = RequestMethod.GET)
	@ResponseBody
	public BigDecimal getPoBalance(@RequestParam("poNo") String poNo) {
		return poMasterService.getPoBalanceByPoNo(poNo);
	}

	@RequestMapping(value = "/po-edit", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView editPoMaster(@ModelAttribute("command") POMasterBean bean, BindingResult result,
			@RequestParam(value = "extClientID", required = false) String extClientID,
			@RequestParam(value = "extPoNo", required = false) String extPoNo, HttpServletRequest request,
			RedirectAttributes redirectAttributes) {

		ModelAndView mv = new ModelAndView("pages/JobDetails/poEdit");

		try {
			// Check if the request is a POST (Form Submission & File Upload & Saving)
			if ("POST".equalsIgnoreCase(request.getMethod())) {

				MultipartHttpServletRequest multipartRequest = null;
				if (request instanceof MultipartHttpServletRequest) {
					multipartRequest = (MultipartHttpServletRequest) request;
				}

				// 1. Resolve Client Folder Name from selected extClientID
				String clientFolderName = "Unknown_Client";
				if (extClientID != null && !extClientID.trim().isEmpty()) {
					try {
						Integer clientMasterAutoId = Integer.parseInt(extClientID);
						List<ClientMasterModel> allClients = clientService.getClientList();
						for (ClientMasterModel c : allClients) {
							if (c.getClientMasterAutoId() != null
									&& c.getClientMasterAutoId().equals(clientMasterAutoId)) {
								clientFolderName = c.getClientName();
								break;
							}
						}
					} catch (NumberFormatException e) {
						clientFolderName = extClientID;
					}
				}

				// Fallback safety check if name is empty
				if (clientFolderName == null || clientFolderName.trim().isEmpty()) {
					clientFolderName = "Unknown_Client";
				}

				// 2. Format Date Folder Name (e.g., current date or PO date format)
				String dateFolderName = new SimpleDateFormat("dd-MM-yyyy").format(new Date());

				// 3. Construct Directory Path: D:\PO\ClientName\DateFolder\
				String targetDirPath = "D:" + File.separator + "PO" + File.separator
						+ sanitizeFolderName(clientFolderName) + File.separator + dateFolderName;

				File uploadDir = new File(targetDirPath);
				if (!uploadDir.exists()) {
					uploadDir.mkdirs(); // Automatically creates client and date folder hierarchies!
				}

				// 4. Save Files and set file paths in the bean / model
				if (multipartRequest != null) {
					// Maps to the file input names in your JSP form
					String apprDesignPath = saveFile(multipartRequest.getFile("apprDesignFile"), targetDirPath);
					String poTenderDocPath = saveFile(multipartRequest.getFile("poTenderDocFile"), targetDirPath);

					bean.setDocument(apprDesignPath);
					bean.setDocument1(poTenderDocPath);
				}

				// 5. Update/Save the PO Master data in database using the selected PO Number
				poMasterService.updatePoFilesByPoNo(extPoNo, bean.getDocument(), bean.getDocument1());

				redirectAttributes.addFlashAttribute("successMessage",
						"Files uploaded and PO details updated successfully!");
				return new ModelAndView("redirect:/po-edit");
			}

			// Otherwise, handle GET request (Load Dropdowns & Page)
			mv.addObject("clientList", clientService.getClientsWithPendingPo());
			mv.addObject("currentDate", new Date());

			// Preserve selected process and radio filters if passed in request
			mv.addObject("selectedProcess", request.getParameter("processName"));
			mv.addObject("jobTypeRadio", request.getParameter("jobTypeRadio"));
			mv.addObject("filterType", request.getParameter("filterType"));
			mv.addObject("data", request.getParameter("data"));

		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error processing PO edit request", e);
			mv.addObject("errorMessage", "Error processing request: " + e.getMessage());
		}
		return mv;
	}

//	@RequestMapping(value = "/terminate-po", method = { RequestMethod.GET, RequestMethod.POST })
//	public ModelAndView terminatePoMaster(@ModelAttribute("command") POMasterModel bean, BindingResult result,
//			@RequestParam(value = "extClientID", required = false) String extClientID,
//			@RequestParam(value = "extPoNo", required = false) String extPoNo, HttpServletRequest request,
//			RedirectAttributes redirectAttributes) {
//
//		ModelAndView mv = new ModelAndView("pages/JobDetails/poTerminator");
//
//		try {
//			// Check if the request is a POST (Form Submission & Saving Termination)
//			if ("POST".equalsIgnoreCase(request.getMethod())) {
//
//				// Call service method to terminate the PO using the selected PO number or ID
//				poMasterService.terminatePoByNo(extPoNo, bean.getTerminationReason());
//
//				redirectAttributes.addFlashAttribute("successMessage",
//						"Purchase Order has been successfully terminated!");
//				return new ModelAndView("redirect:/terminate-po");
//			}
//
//			// Otherwise, handle GET request (Load Client Dropdowns using native SQL)
//			mv.addObject("clientList", clientService.getClientsWithActivePOs());
//
//			// Preserve selected process and radio filters if passed in request
//			mv.addObject("selectedProcess", request.getParameter("processName"));
//			mv.addObject("jobTypeRadio", request.getParameter("jobTypeRadio"));
//			mv.addObject("filterType", request.getParameter("filterType"));
//			mv.addObject("data", request.getParameter("data"));
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			Logger.logError("Error processing PO termination request", e);
//			mv.addObject("errorMessage", "Error processing request: " + e.getMessage());
//		}
//		return mv;
//	}
	
	@RequestMapping(value = "/terminate-po", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView terminatePoMaster(@ModelAttribute("command") POMasterModel bean, BindingResult result,
			@RequestParam(value = "extClientID", required = false) String extClientID,
			@RequestParam(value = "extPoNo", required = false) String extPoNo, HttpServletRequest request,
			RedirectAttributes redirectAttributes) {

		ModelAndView mv = new ModelAndView("pages/JobDetails/poTerminator");

		try {
			if ("POST".equalsIgnoreCase(request.getMethod())) {
				String cleanPoNo = (extPoNo != null) ? extPoNo.trim() : "";
				String reason = (bean != null && bean.getTerminationReason() != null)
						? bean.getTerminationReason().trim()
						: "";

				if (cleanPoNo.isEmpty()) {
					throw new IllegalArgumentException("Please select PO number.");
				}
				if (reason.isEmpty()) {
					throw new IllegalArgumentException("Please enter termination reason.");
				}

				poMasterService.terminatePoByNo(cleanPoNo, reason);

				redirectAttributes.addFlashAttribute("successMessage",
						"Purchase Order has been successfully terminated!");
				return new ModelAndView("redirect:/terminate-po");
			}

			mv.addObject("clientList", clientService.getClientsWithActivePOs());
			mv.addObject("selectedProcess", request.getParameter("processName"));
			mv.addObject("jobTypeRadio", request.getParameter("jobTypeRadio"));
			mv.addObject("filterType", request.getParameter("filterType"));
			mv.addObject("data", request.getParameter("data"));

		} catch (Exception e) {
			e.printStackTrace();
			Logger.logError("Error processing PO termination request", e);
			mv.addObject("clientList", clientService.getClientsWithActivePOs());
			mv.addObject("selectedProcess", request.getParameter("processName"));
			mv.addObject("jobTypeRadio", request.getParameter("jobTypeRadio"));
			mv.addObject("filterType", request.getParameter("filterType"));
			mv.addObject("data", request.getParameter("data"));
			mv.addObject("errorMessage", "Error processing request: " + e.getMessage());
		}

		return mv;
	}

	@RequestMapping(value = "/terminate-po/get-active-pos-by-client", method = RequestMethod.GET)
	@ResponseBody
	public List<String> getActivePoNumbersByClient(@RequestParam("clientID") Long clientID) {
		if (clientID == null) {
			return java.util.Collections.emptyList();
		}
		return poMasterService.findActivePoNumbersByClientId(clientID);
	}

}