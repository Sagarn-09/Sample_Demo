<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>PO Master</title>

<!-- SEO Optimization -->
<meta name="description" content="PO Master - Printography">
<meta name="author" content="Printography">

<link rel="icon" type="image/png"
	href="${pageContext.request.contextPath}/assets/images/fevicon.png">

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/libs/bootstrap/css/bootstrap.min.css">

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/libs/bootstrap-icons/bootstrap-icons.css">

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/main.css">

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/libs/flatpickr/flatpickr.min.css">

<!-- Tom Select CSS for Bootstrap 5 -->
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/tom-select@2.3.1/dist/css/tom-select.bootstrap5.min.css">

<style>
.po-fieldset {
	border: 1px solid #dee2e6;
	border-radius: 6px;
	padding: 15px;
	margin-top: 20px;
	background-color: #fff;
	box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
}

.po-fieldset legend {
	font-size: 13px;
	font-weight: 600;
	color: #333;
	width: auto;
	padding: 0 8px;
	margin-bottom: 0;
	float: none;
}

#global-loader {
	display: none;
	position: fixed;
	top: 0;
	left: 0;
	width: 100%;
	height: 100%;
	background: rgba(255, 255, 255, 0.7);
	z-index: 9999;
	justify-content: center;
	align-items: center;
}

.field-error {
	color: #dc3545;
	font-size: 0.8125rem;
	margin-top: 4px;
}

.is-invalid-field {
	border-color: #dc3545 !important;
}

.flatpickr-calendar {
	min-height: 280px;
}

.flatpickr-day {
	height: 36px;
	line-height: 36px;
}
</style>

</head>

<body>

	<div id="global-loader">
		<div class="spinner-border text-primary" role="status"
			style="width: 3rem; height: 3rem;">
			<span class="visually-hidden">Loading...</span>
		</div>
	</div>

	<!-- Save PO Confirmation Modal (No / Yes) -->
	<div class="modal fade" id="savePoConfirmModal" tabindex="-1"
		aria-labelledby="savePoConfirmModalLabel" aria-hidden="true">
		<div class="modal-dialog modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="savePoConfirmModalLabel">
						<i class="bi bi-check-circle-fill text-primary me-2"></i>Confirm Save PO
					</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<p class="mb-0 fw-semibold">Are you sure you want to save this PO?</p>
				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-secondary"
						data-bs-dismiss="modal">No</button>
					<button type="button" class="btn btn-primary"
						id="confirmSavePoYesBtn">Yes</button>
				</div>
			</div>
		</div>
	</div>

	<!-- Extend PO Confirmation Modal (No / Yes) -->
	<div class="modal fade" id="extendPoConfirmModal" tabindex="-1"
		aria-labelledby="extendPoConfirmModalLabel" aria-hidden="true">
		<div class="modal-dialog modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="extendPoConfirmModalLabel">
						<i class="bi bi-calendar-plus-fill text-secondary me-2"></i>Confirm Extend PO
					</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<p class="mb-0 fw-semibold">Are you sure you want to extend this PO?</p>
				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-secondary"
						data-bs-dismiss="modal">No</button>
					<button type="button" class="btn btn-primary"
						id="confirmExtendPoYesBtn">Yes</button>
				</div>
			</div>
		</div>
	</div>

	<div class="main-wrapper">

		<jsp:include page="/WEB-INF/views/pages/header.jsp" />

		<div class="page-header">
			<div>
				<h1 class="page-title">PO Master</h1>
			</div>
		</div>

		<form:form modelAttribute="poMaster"
			action="${pageContext.request.contextPath}/po-master?mm=display-poMaster"
			method="POST" enctype="multipart/form-data" id="poMasterForm"
			autocomplete="off" novalidate="novalidate">

			<c:if test="${not empty errorMessage}">
				<div class="alert-custom alert-custom-danger mb-4" role="alert">
					<i class="bi bi-exclamation-triangle-fill alert-custom-icon"></i>
					<div class="alert-custom-content">
						<strong>Error:</strong>
						<c:out value="${errorMessage}" />
					</div>
					<button type="button" class="alert-custom-close"
						onclick="this.parentElement.remove();">
						<i class="bi bi-x-lg"></i>
					</button>
				</div>
			</c:if>

			<c:if test="${not empty successMessage}">
				<div class="alert-custom alert-custom-success mb-4" role="alert">
					<i class="bi bi-check-circle-fill alert-custom-icon"></i>
					<div class="alert-custom-content">
						<strong>Success:</strong>
						<c:out value="${successMessage}" />
					</div>
					<button type="button" class="alert-custom-close"
						onclick="this.parentElement.remove();">
						<i class="bi bi-x-lg"></i>
					</button>
				</div>
			</c:if>

			<div id="ajaxSuccessAlert" class="alert-custom alert-custom-success mb-4 d-none" role="alert">
				<i class="bi bi-check-circle-fill alert-custom-icon"></i>
				<div class="alert-custom-content">
					<strong>Success:</strong>
					<span id="ajaxSuccessMessage"></span>
				</div>
				<button type="button" class="alert-custom-close"
					onclick="this.parentElement.classList.add('d-none');">
					<i class="bi bi-x-lg"></i>
				</button>
			</div>

			<div class="card border-light shadow-sm p-4 mb-4">

				<!-- Centered Job Type Radios -->
				<div class="d-flex justify-content-center mb-4">
					<div class="radio-inline d-flex gap-4">
						<div class="form-check">
							<input class="form-check-input" type="radio" name="jobType"
								id="normalJob" value="Normal" checked> <label
								class="form-check-label fw-bold" for="normalJob">Normal Job</label>
						</div>
						<div class="form-check">
							<input class="form-check-input" type="radio" name="jobType"
								id="tenderJob" value="Tender"> <label
								class="form-check-label fw-bold" for="tenderJob">Tender Job</label>
						</div>
					</div>
				</div>

				<div class="row g-4">

					<!-- LEFT COLUMN -->
					<div class="col-12 col-lg-6">
						<div class="left-panel w-100">
							<div class="main-form-card">

								<!-- PO Entry Date (Current Date, Readonly) -->
								<div class="field-row mb-3">
									<div class="row align-items-center">
										<div class="col-4">
											<label for="poEntryDate" class="form-label-custom mb-0">PO Entry Date</label>
										</div>
										<div class="col-8">
											<div class="input-group" id="poEntryDatePicker">
												<input type="text" class="form-control bg-light" id="poEntryDate"
													name="poEntryDate"
													value="<fmt:formatDate value='${currentDate}' pattern='dd-MMM-yyyy'/>"
													autocomplete="off" readonly="readonly" tabindex="-1" data-input>
												<button class="btn btn-outline-secondary" type="button"
													disabled="disabled">
													<i class="bi bi-calendar3"></i>
												</button>
											</div>
										</div>
									</div>
								</div>

								<!-- Client Name (Compulsory) -->
								<div class="field-row mb-3">
									<div class="row align-items-center">
										<div class="col-4">
											<label for="clientID" class="form-label-custom mb-0">
												<span class="text-danger fw-bold">*</span> Client Name
											</label>
										</div>
										<div class="col-8">
											<select class="form-select" id="clientID"
												name="clientID.clientMasterAutoId"
												autocomplete="off"
												onchange="handleClientSelection(this); clearFieldError('clientID');">
												<option value="">Select Client</option>
												<c:set var="addNewAdded" value="false" />
												<c:forEach items="${clientList}" var="client">
													<c:choose>
														<c:when
															test="${client.clientName eq 'ADD NEW' or client.clientName eq '+ Add New Client'}">
															<c:if test="${not addNewAdded}">
																<option value="ADD NEW">+ Add New Client</option>
																<c:set var="addNewAdded" value="true" />
															</c:if>
														</c:when>
														<c:otherwise>
															<c:set var="displayName" value="${client.clientName}" />
															<c:if test="${fn:length(client.clientName) gt 30}">
																<c:set var="displayName"
																	value="${fn:substring(client.clientName, 0, 27)}..." />
															</c:if>
															<option value="${client.clientMasterAutoId}"
																data-full-name="<c:out value='${client.clientName}'/>"
																title="<c:out value='${client.clientName}'/>">
																<c:out value="${displayName}" />
															</option>
														</c:otherwise>
													</c:choose>
												</c:forEach>
											</select>
											<input type="text" class="form-control mt-2"
												id="newClientName" name="newClientName"
												placeholder="Enter New Client Name" style="display: none;"
												autocomplete="off"
												oninput="clearFieldError('newClientName');">
											<div id="err-clientID" class="field-error"></div>
											<div id="err-newClientName" class="field-error"></div>
										</div>
									</div>
								</div>

								<!-- Category (Compulsory) -->
								<div class="field-row mb-3">
									<div class="row align-items-center">
										<div class="col-4">
											<label for="categoryID" class="form-label-custom mb-0">
												<span class="text-danger fw-bold">*</span> Category
											</label>
										</div>
										<div class="col-8">
											<form:select class="form-select" id="categoryID"
												path="categoryID.jobCategoryMasterAutoId"
												autocomplete="off"
												onchange="clearFieldError('categoryID');">
												<option value="">Select Category</option>
												<c:forEach items="${categoryList}" var="cat">
													<option value="${cat.jobCategoryMasterAutoId}">
														<c:out value="${cat.jobCategoryName}" />
													</option>
												</c:forEach>
											</form:select>
											<div id="err-categoryID" class="field-error"></div>
										</div>
									</div>
								</div>

								<!-- PO Number (Compulsory) -->
								<div class="field-row mb-3">
									<div class="row align-items-center">
										<div class="col-4">
											<label for="poNo" class="form-label-custom mb-0">
												<span class="text-danger fw-bold">*</span> PO Number
											</label>
										</div>
										<div class="col-8">
											<form:input type="text" class="form-control" id="poNo"
												path="poNo" placeholder="Enter PO Number"
												autocomplete="off"
												oninput="clearFieldError('poNo');" />
											<div id="err-poNo" class="field-error"></div>
										</div>
									</div>
								</div>

								<!-- PO Date (From - To) (Compulsory + Live Min 7 Days Difference) -->
								<div class="field-row mb-3">
									<div class="row align-items-start">
										<div class="col-4 pt-2">
											<label class="form-label-custom mb-0">
												<span class="text-danger fw-bold">*</span> PO Date (From - To)
											</label>
										</div>
										<div class="col-8">
											<div class="row g-2">
												<div class="col-12 col-sm-6">
													<div class="input-group" id="poDateFromPicker">
														<input type="text" class="form-control" id="poDateFrom"
															name="poDate" placeholder="From Date" autocomplete="off" data-input>
														<button class="btn btn-outline-secondary" type="button"
															data-toggle>
															<i class="bi bi-calendar3"></i>
														</button>
													</div>
													<div id="err-poDateFrom" class="field-error"></div>
												</div>
												<div class="col-12 col-sm-6">
													<div class="input-group" id="poDateToPicker">
														<input type="text" class="form-control" id="poDateTo"
															name="poEndDate" placeholder="To Date" autocomplete="off" data-input>
														<button class="btn btn-outline-secondary" type="button"
															data-toggle>
															<i class="bi bi-calendar3"></i>
														</button>
													</div>
													<div id="err-poDateTo" class="field-error"></div>
												</div>
											</div>
										</div>
									</div>
								</div>

								<!-- Extendable PO -->
								<div class="field-row mb-3">
									<div class="row align-items-center">
										<div class="col-4">
											<label for="extendablePo" class="form-label-custom mb-0">Extendable PO</label>
										</div>
										<div class="col-8">
											<div class="d-flex align-items-center gap-2 w-100 flex-wrap">
												<div class="form-check">
													<input type="checkbox" class="form-check-input"
														id="extendablePo" name="isExtendable" value="true">
													<label for="extendablePo" class="form-check-label">Yes</label>
												</div>
												<select class="form-select flex-grow-1" id="extensionYears"
													name="extensionYears" autocomplete="off" disabled style="min-width: 80px;">
													<option value="">Select Years</option>
													<c:forEach begin="1" end="5" var="yr">
														<option value="${yr}">${yr}</option>
													</c:forEach>
												</select>
												<div class="input-group flex-grow-1"
													id="extensionDatePicker">
													<input type="text" class="form-control bg-light"
														id="extensionDate" name="actualPOEndDate"
														placeholder="Extension Date" autocomplete="off" disabled readonly="readonly"
														tabindex="-1" data-input>
													<button class="btn btn-outline-secondary" type="button"
														id="calendarExtensionDate" disabled>
														<i class="bi bi-calendar3"></i>
													</button>
												</div>
											</div>
											<div id="err-extensionYears" class="field-error"></div>
											<div id="err-extensionDate" class="field-error"></div>
										</div>
									</div>
								</div>

								<!-- PO Qty (Compulsory, Numeric Only) -->
								<div class="field-row mb-3">
									<div class="row align-items-center">
										<div class="col-4">
											<label for="poQty" class="form-label-custom mb-0">
												<span class="text-danger fw-bold">*</span> PO Qty
											</label>
										</div>
										<div class="col-8">
											<form:input type="text" class="form-control" id="poQty"
												path="poQty" placeholder="Enter numeric PO Qty"
												inputmode="decimal" autocomplete="off"
												oninput="sanitizeDecimalInput(this); clearFieldError('poQty');" />
											<div id="err-poQty" class="field-error"></div>
										</div>
									</div>
								</div>

								<!-- Tender No (Compulsory when Tender Job is selected) -->
								<div class="field-row mb-3">
									<div class="row align-items-center">
										<div class="col-4">
											<label for="tenderNo" class="form-label-custom mb-0">
												<span id="tenderStar" class="text-danger fw-bold d-none">*</span> Tender No
											</label>
										</div>
										<div class="col-8">
											<form:input type="text" class="form-control" id="tenderNo"
												path="tenderNo" placeholder="Enter Tender No"
												autocomplete="off"
												oninput="clearFieldError('tenderNo');" />
											<div id="err-tenderNo" class="field-error"></div>
										</div>
									</div>
								</div>

								<!-- Dispatch Note -->
								<div class="field-row mb-3">
									<div class="row align-items-start">
										<div class="col-4">
											<label for="dispatchNote" class="form-label-custom mb-0">Dispatch Note</label>
										</div>
										<div class="col-8">
											<form:textarea class="form-control" id="dispatchNote"
												path="note" placeholder="Enter dispatch note..."
												autocomplete="off" />
										</div>
									</div>
								</div>

								<!-- Dispatch Timeline (Optional, Numeric Only) -->
								<div class="field-row mb-3">
									<div class="row align-items-center">
										<div class="col-4">
											<label for="dispatchTimeline" class="form-label-custom mb-0">Dispatch Timeline (Days)</label>
										</div>
										<div class="col-8">
											<form:input type="text" class="form-control" id="dispatchTimeline"
												path="timeLineDays" placeholder="Enter days (numbers only)"
												inputmode="numeric" autocomplete="off"
												oninput="sanitizeIntegerInput(this); clearFieldError('dispatchTimeline');" />
											<div id="err-dispatchTimeline" class="field-error"></div>
										</div>
									</div>
								</div>

								<!-- PO Quantity Is For (Compulsory) -->
								<div class="field-row mb-0">
									<div class="row align-items-center">
										<div class="col-4">
											<label for="poQuantityIsFor" class="form-label-custom mb-0">
												<span class="text-danger fw-bold">*</span> PO Quantity Is For
											</label>
										</div>
										<div class="col-8">
											<form:select class="form-select" id="poQuantityIsFor"
												path="poQuantityFor"
												autocomplete="off"
												onchange="clearFieldError('poQuantityIsFor');">
												<option value="">Select Option</option>
												<option value="One Time Quantity">One Time Quantity</option>
												<option value="Yearly Quantity">Yearly Quantity</option>
												<option value="Agreement Job">Agreement Job</option>
											</form:select>
											<div id="err-poQuantityIsFor" class="field-error"></div>
										</div>
									</div>
								</div>

							</div>
						</div>
					</div>

					<!-- RIGHT COLUMN -->
					<div class="col-12 col-lg-6">
						<div class="card border bg-light shadow-sm p-4 h-100">
							<div class="right-panel w-100">
								<div class="main-form-card">

									<!-- Design Approval -->
									<div class="field-row mb-3">
										<div class="row align-items-center">
											<div class="col-12">
												<div class="radio-inline d-flex justify-content-center gap-4">
													<div class="form-check">
														<input class="form-check-input" type="radio"
															name="designApprovalStatus" id="designApproved"
															value="Approved" checked> <label
															class="form-check-label fw-bold" for="designApproved">Design Approved</label>
													</div>
													<div class="form-check">
														<input class="form-check-input" type="radio"
															name="designApprovalStatus" id="designPending"
															value="Pending"> <label
															class="form-check-label fw-bold" for="designPending">Design Approval Pending</label>
													</div>
												</div>
											</div>
										</div>
									</div>

									<!-- Approved Design File -->
									<div class="field-row mb-3">
										<div class="row align-items-center">
											<div class="col-4">
												<label for="approvedDesignFile"
													class="form-label-custom mb-0"> <span
													class="text-danger fw-bold">*</span> Approved Design
												</label>
											</div>
											<div class="col-8">
												<div class="d-flex gap-2 w-100">
													<input type="file" class="form-control"
														id="approvedDesignFile" name="approvedDesignFile"
														onchange="clearFieldError('approvedDesignFile'); validateDuplicateFilesLive();">
													<button type="button"
														class="btn-custom btn-custom-secondary"
														id="browseDesignBtn"
														onclick="document.getElementById('approvedDesignFile').click();">...</button>
												</div>
												<div id="err-approvedDesignFile" class="field-error"></div>
											</div>
										</div>
									</div>

									<!-- PO/Tender Doc 1 -->
									<div class="field-row mb-3">
										<div class="row align-items-center">
											<div class="col-4">
												<label for="poTenderDoc1" class="form-label-custom mb-0">PO/Tender Doc 1</label>
											</div>
											<div class="col-8">
												<div class="d-flex gap-2 w-100">
													<input type="file" class="form-control" id="poTenderDoc1"
														name="poTenderDoc1">
													<button type="button"
														class="btn-custom btn-custom-secondary"
														onclick="document.getElementById('poTenderDoc1').click();">...</button>
												</div>
												<div id="err-poTenderDoc1" class="field-error"></div>
											</div>
										</div>
									</div>

									<!-- PO/Tender Doc 2 -->
									<div class="field-row mb-3">
										<div class="row align-items-center">
											<div class="col-4">
												<label for="poTenderDoc2" class="form-label-custom mb-0">PO/Tender Doc 2</label>
											</div>
											<div class="col-8">
												<div class="d-flex gap-2 w-100">
													<input type="file" class="form-control" id="poTenderDoc2"
														name="poTenderDoc2">
													<button type="button"
														class="btn-custom btn-custom-secondary"
														onclick="document.getElementById('poTenderDoc2').click();">...</button>
												</div>
												<div id="err-poTenderDoc2" class="field-error"></div>
											</div>
										</div>
									</div>

									<!-- PO/Tender Doc 3 -->
									<div class="field-row mb-3">
										<div class="row align-items-center">
											<div class="col-4">
												<label for="poTenderDoc3" class="form-label-custom mb-0">PO/Tender Doc 3</label>
											</div>
											<div class="col-8">
												<div class="d-flex gap-2 w-100">
													<input type="file" class="form-control" id="poTenderDoc3"
														name="poTenderDoc3">
													<button type="button"
														class="btn-custom btn-custom-secondary"
														onclick="document.getElementById('poTenderDoc3').click();">...</button>
												</div>
												<div id="err-poTenderDoc3" class="field-error"></div>
											</div>
										</div>
									</div>

									<!-- PO/Tender Doc 4 -->
									<div class="field-row mb-3">
										<div class="row align-items-center">
											<div class="col-4">
												<label for="poTenderDoc4" class="form-label-custom mb-0">PO/Tender Doc 4</label>
											</div>
											<div class="col-8">
												<div class="d-flex gap-2 w-100">
													<input type="file" class="form-control" id="poTenderDoc4"
														name="poTenderDoc4">
													<button type="button"
														class="btn-custom btn-custom-secondary"
														onclick="document.getElementById('poTenderDoc4').click();">...</button>
												</div>
												<div id="err-poTenderDoc4" class="field-error"></div>
											</div>
										</div>
									</div>

									<div id="err-duplicateFiles" class="field-error mb-3"></div>

									<!-- Save Button -->
									<div class="d-flex justify-content-end mb-4">
										<button type="button" class="btn-custom btn-custom-primary"
											onclick="savePOMaster()">Save PO</button>
									</div>

									<!-- PO Extensions Fieldset -->
									<fieldset class="po-fieldset">
										<legend>PO Extensions</legend>

										<div class="field-row mb-3">
											<div class="row align-items-center">
												<div class="col-4">
													<label for="extClientID" class="form-label-custom mb-0">
														<span class="text-danger fw-bold">*</span> Client Name
													</label>
												</div>
												<div class="col-8">
													<select class="form-select" id="extClientID"
														name="extClientID"
														autocomplete="off"
														onchange="loadPoNumbersByClient(this.value)">
														<option value="">Select Client</option>
														<c:forEach items="${extendableClientList}" var="client">
															<c:set var="displayName" value="${client.clientName}" />
															<c:if test="${fn:length(client.clientName) gt 30}">
																<c:set var="displayName"
																	value="${fn:substring(client.clientName, 0, 27)}..." />
															</c:if>
															<option value="${client.clientMasterAutoId}"
																title="<c:out value='${client.clientName}'/>">
																<c:out value="${displayName}" />
															</option>
														</c:forEach>
													</select>
													<div id="err-extClientID" class="field-error"></div>
												</div>
											</div>
										</div>

										<div class="field-row mb-3">
											<div class="row align-items-center">
												<div class="col-4">
													<label for="extPoNo" class="form-label-custom mb-0">
														<span class="text-danger fw-bold">*</span> PO No
													</label>
												</div>
												<div class="col-8">
													<select class="form-select" id="extPoNo" name="extPoNo"
														autocomplete="off">
														<option value="">Select PO No</option>
													</select>
													<div id="err-extPoNo" class="field-error"></div>
												</div>
											</div>
										</div>

										<div class="field-row mb-3">
											<div class="row align-items-center">
												<div class="col-4">
													<label for="extYears" class="form-label-custom mb-0">
														<span class="text-danger fw-bold">*</span> Years
													</label>
												</div>
												<div class="col-8">
													<select class="form-select" id="extYears" name="extYears"
														autocomplete="off">
														<option value="">Select Years</option>
														<c:forEach begin="1" end="5" var="yr">
															<option value="${yr}">${yr}</option>
														</c:forEach>
													</select>
													<div id="err-extYears" class="field-error"></div>
												</div>
											</div>
										</div>

										<div class="field-row mb-3">
											<div class="row align-items-center">
												<div class="col-4">
													<label for="extExtensionDate"
														class="form-label-custom mb-0">
														<span class="text-danger fw-bold">*</span> Extension Date
													</label>
												</div>
												<div class="col-8">
													<div class="input-group" id="extExtensionDatePicker">
														<input type="text" class="form-control bg-light"
															id="extExtensionDate" name="extExtensionDate"
															value="<fmt:formatDate value='${currentDate}' pattern='dd-MMM-yyyy'/>"
															autocomplete="off" readonly="readonly" tabindex="-1" data-input>
														<button class="btn btn-outline-secondary" type="button"
															id="calendarExtExtensionDate" disabled>
															<i class="bi bi-calendar3"></i>
														</button>
													</div>
													<div id="err-extExtensionDate" class="field-error"></div>
												</div>
											</div>
										</div>

										<div class="d-flex justify-content-end">
											<button type="button" class="btn-custom btn-custom-secondary"
												onclick="extendPO()">
												<i class="bi bi-plus-lg me-1"></i> Extend
											</button>
										</div>
									</fieldset>

								</div>
							</div>
						</div>
					</div>

				</div>

			</div>

		</form:form>

		<jsp:include page="/WEB-INF/views/pages/footer.jsp" />

	</div>

	<script
		src="${pageContext.request.contextPath}/assets/libs/bootstrap/js/bootstrap.bundle.min.js"></script>

	<script
		src="${pageContext.request.contextPath}/assets/libs/flatpickr/flatpickr.min.js"></script>

	<script
		src="https://cdn.jsdelivr.net/npm/tom-select@2.3.1/dist/js/tom-select.complete.min.js"></script>

	<script>
		(function() {
			"use strict";

			const CONTEXT_PATH = "${pageContext.request.contextPath}";
			const MIN_PO_DAYS = 7;
			const MS_PER_DAY = 1000 * 60 * 60 * 24;
			const UPLOAD_FILE_IDS = [
				"approvedDesignFile",
				"poTenderDoc1",
				"poTenderDoc2",
				"poTenderDoc3",
				"poTenderDoc4"
			];

			const form = document.getElementById("poMasterForm");
			const loader = document.getElementById("global-loader");
			const savePoModalEl = document.getElementById("savePoConfirmModal");
			const extendPoModalEl = document.getElementById("extendPoConfirmModal");
			const confirmSavePoYesBtn = document.getElementById("confirmSavePoYesBtn");
			const confirmExtendPoYesBtn = document.getElementById("confirmExtendPoYesBtn");
			const poEntryDateInput = document.getElementById("poEntryDate");

			const clientSelect = document.getElementById("clientID");
			const newClientNameInput = document.getElementById("newClientName");
			const categorySelect = document.getElementById("categoryID");
			const poNoInput = document.getElementById("poNo");
			const poDateFromInput = document.getElementById("poDateFrom");
			const poDateToInput = document.getElementById("poDateTo");
			const poQtyInput = document.getElementById("poQty");
			const poQuantityIsForSelect = document.getElementById("poQuantityIsFor");

			const extendablePo = document.getElementById("extendablePo");
			const extensionYears = document.getElementById("extensionYears");
			const extensionDate = document.getElementById("extensionDate");
			const calendarExtensionDate = document.getElementById("calendarExtensionDate");

			const designApproved = document.getElementById("designApproved");
			const designPending = document.getElementById("designPending");
			const approvedDesignFile = document.getElementById("approvedDesignFile");

			const normalJobRadio = document.getElementById("normalJob");
			const tenderJobRadio = document.getElementById("tenderJob");
			const tenderStar = document.getElementById("tenderStar");
			const tenderNoInput = document.getElementById("tenderNo");

			const extClientSelect = document.getElementById("extClientID");
			const extPoSelect = document.getElementById("extPoNo");
			const extYearsSelect = document.getElementById("extYears");
			const extExtensionDateInput = document.getElementById("extExtensionDate");

			const MONTHS = [ "Jan", "Feb", "Mar", "Apr", "May", "Jun",
					"Jul", "Aug", "Sep", "Oct", "Nov", "Dec" ];

			let selectedExtendablePoEndDate = null;

			function formatDdMmmYyyy(dateObj) {
				const day = String(dateObj.getDate()).padStart(2, "0");
				const month = MONTHS[dateObj.getMonth()];
				const year = dateObj.getFullYear();
				return day + "-" + month + "-" + year;
			}

			function parseDdMmmYyyy(str) {
				if (!str || !str.trim()) return null;
				const parts = str.trim().split("-");
				if (parts.length !== 3) return null;
				const day = parseInt(parts[0], 10);
				const monthIdx = MONTHS.findIndex(function(m) {
					return m.toLowerCase() === parts[1].toLowerCase();
				});
				const year = parseInt(parts[2], 10);
				if (isNaN(day) || monthIdx < 0 || isNaN(year)) return null;
				const d = new Date(year, monthIdx, day);
				if (d.getFullYear() !== year || d.getMonth() !== monthIdx || d.getDate() !== day) {
					return null;
				}
				return d;
			}

			function parseAnyDate(str) {
				if (!str) return null;
				const clean = String(str).trim().substring(0, 10);

				const isoMatch = /^(\d{4})-(\d{2})-(\d{2})$/.exec(clean);
				if (isoMatch) {
					const year = parseInt(isoMatch[1], 10);
					const monthIdx = parseInt(isoMatch[2], 10) - 1;
					const day = parseInt(isoMatch[3], 10);
					const d = new Date(year, monthIdx, day);
					if (d.getFullYear() === year && d.getMonth() === monthIdx && d.getDate() === day) {
						return d;
					}
					return null;
				}

				return parseDdMmmYyyy(str);
			}

			function addYearsClamped(baseDate, yearsToAdd) {
				const yrNum = parseInt(yearsToAdd, 10);
				if (isNaN(yrNum) || yrNum < 1) {
					return "";
				}
				const ref = baseDate || new Date();
				const extDate = new Date(
					ref.getFullYear() + yrNum,
					ref.getMonth(),
					ref.getDate()
				);
				if (extDate.getMonth() !== ref.getMonth()) {
					extDate.setDate(0);
				}
				return formatDdMmmYyyy(extDate);
			}

			function lockPoEntryDate() {
				if (!poEntryDateInput) return;
				if (!poEntryDateInput.value || !poEntryDateInput.value.trim()) {
					poEntryDateInput.value = formatDdMmmYyyy(new Date());
				}
				poEntryDateInput.setAttribute("readonly", "readonly");
			}

			function resetExtExtensionDateToToday() {
				if (extExtensionDateInput) {
					extExtensionDateInput.value = formatDdMmmYyyy(new Date());
					extExtensionDateInput.setAttribute("readonly", "readonly");
				}
			}

			function showLoader() {
				if (loader) loader.style.display = "flex";
			}

			function hideLoader() {
				if (loader) loader.style.display = "none";
			}

			function disableAutocompleteOnInputs() {
				if (!form) return;
				form.setAttribute("autocomplete", "off");
				form.querySelectorAll("input, textarea, select").forEach(function(el) {
					if (el.type === "file" || el.type === "radio" || el.type === "checkbox" || el.type === "hidden") {
						return;
					}
					el.setAttribute("autocomplete", "off");
				});
			}

			function hideModal(modalElement) {
				if (modalElement && window.bootstrap && bootstrap.Modal) {
					const instance = bootstrap.Modal.getInstance(modalElement);
					if (instance) instance.hide();
				}
			}

			function showModal(modalElement, fallbackMessage, onFallbackConfirm) {
				if (modalElement && window.bootstrap && bootstrap.Modal) {
					bootstrap.Modal.getOrCreateInstance(modalElement).show();
				} else if (confirm(fallbackMessage)) {
					onFallbackConfirm();
				}
			}

			window.sanitizeDecimalInput = function(input) {
				let cleaned = input.value.replace(/[^0-9.]/g, "");
				const firstDot = cleaned.indexOf(".");
				if (firstDot !== -1) {
					cleaned = cleaned.substring(0, firstDot + 1)
							+ cleaned.substring(firstDot + 1).replace(/\./g, "");
				}
				if (input.value !== cleaned) {
					input.value = cleaned;
				}
			};

			window.sanitizeIntegerInput = function(input) {
				const cleaned = input.value.replace(/[^0-9]/g, "");
				if (input.value !== cleaned) {
					input.value = cleaned;
				}
			};

			window.clearFieldError = function(fieldId) {
				const errEl = document.getElementById("err-" + fieldId);
				if (errEl) errEl.textContent = "";
				const fieldEl = document.getElementById(fieldId);
				if (fieldEl) fieldEl.classList.remove("is-invalid-field");
			};

			window.clearFileErrors = function() {
				UPLOAD_FILE_IDS.concat(["duplicateFiles"]).forEach(function(id) {
					const errEl = document.getElementById("err-" + id);
					if (errEl) errEl.textContent = "";
				});
				UPLOAD_FILE_IDS.forEach(function(id) {
					const el = document.getElementById(id);
					if (el) el.classList.remove("is-invalid-field");
				});
			};

			function setFieldError(fieldId, message, messagesArray) {
				const errEl = document.getElementById("err-" + fieldId);
				if (errEl) errEl.textContent = message;
				const fieldEl = document.getElementById(fieldId);
				if (fieldEl) fieldEl.classList.add("is-invalid-field");
				if (messagesArray) messagesArray.push(message);
			}

			function clearAllValidation() {
				document.querySelectorAll(".field-error").forEach(function(el) {
					el.textContent = "";
				});
				document.querySelectorAll(".is-invalid-field").forEach(function(el) {
					el.classList.remove("is-invalid-field");
				});
			}

			window.handleClientSelection = function(selectEl) {
				if (!selectEl || !newClientNameInput) return;
				if (selectEl.value === "ADD NEW") {
					newClientNameInput.style.display = "block";
					newClientNameInput.focus();
				} else {
					newClientNameInput.style.display = "none";
					newClientNameInput.value = "";
					clearFieldError("newClientName");
				}
			};

			window.validatePoDateRangeLive = function(messagesArray) {
				if (!poDateFromInput || !poDateToInput) return true;

				clearFieldError("poDateFrom");
				clearFieldError("poDateTo");

				const fromStr = poDateFromInput.value.trim();
				const toStr = poDateToInput.value.trim();

				if (!fromStr || !toStr) {
					return true;
				}

				const fromDate = parseDdMmmYyyy(fromStr);
				const toDate = parseDdMmmYyyy(toStr);

				if (!fromDate) {
					setFieldError("poDateFrom", "Please enter a valid From Date.", messagesArray);
					return false;
				}
				if (!toDate) {
					setFieldError("poDateTo", "Please enter a valid To Date.", messagesArray);
					return false;
				}

				const utcFrom = Date.UTC(fromDate.getFullYear(), fromDate.getMonth(), fromDate.getDate());
				const utcTo = Date.UTC(toDate.getFullYear(), toDate.getMonth(), toDate.getDate());
				const diffDays = Math.round((utcTo - utcFrom) / MS_PER_DAY);

				if (diffDays < MIN_PO_DAYS) {
					const msg = diffDays < 0
						? "To Date must be at least 7 days after From Date."
						: "Difference between From Date and To Date must be at least 7 days.";
					setFieldError("poDateTo", msg, messagesArray);
					return false;
				}

				return true;
			};

			window.validateDuplicateFilesLive = function(messagesArray) {
				clearFileErrors();

				const seenNames = new Map();
				const duplicateIds = new Set();

				UPLOAD_FILE_IDS.forEach(function(fieldId) {
					const input = document.getElementById(fieldId);
					if (!input || input.disabled || !input.files || input.files.length === 0) return;
					const file = input.files[0];
					if (!file || !file.name) return;

					const normalizedName = file.name.trim().toLowerCase();
					if (seenNames.has(normalizedName)) {
						duplicateIds.add(seenNames.get(normalizedName));
						duplicateIds.add(fieldId);
					} else {
						seenNames.set(normalizedName, fieldId);
					}
				});

				if (duplicateIds.size > 0) {
					duplicateIds.forEach(function(id) {
						const el = document.getElementById(id);
						if (el) el.classList.add("is-invalid-field");
					});
					const msg = "Duplicate file name selected. Please choose files with unique names.";
					const dupErrEl = document.getElementById("err-duplicateFiles");
					if (dupErrEl) dupErrEl.textContent = msg;
					if (messagesArray) messagesArray.push(msg);
					return false;
				}

				return true;
			};

			function toggleTenderRequirement() {
				const isTender = tenderJobRadio && tenderJobRadio.checked;
				if (tenderStar) {
					if (isTender) {
						tenderStar.classList.remove("d-none");
					} else {
						tenderStar.classList.add("d-none");
					}
				}
				if (!isTender) {
					clearFieldError("tenderNo");
				}
			}

			function computeExtensionDate(years) {
				return addYearsClamped(new Date(), years);
			}

			function updateExtensionDateFromYears() {
				if (!extensionDate) return;
				extensionDate.setAttribute("readonly", "readonly");
				if (!extendablePo || !extendablePo.checked) {
					extensionDate.value = "";
					return;
				}
				const selectedYr = extensionYears ? extensionYears.value : "";
				if (selectedYr) {
					extensionDate.value = computeExtensionDate(selectedYr);
					clearFieldError("extensionYears");
					clearFieldError("extensionDate");
				} else {
					extensionDate.value = formatDdMmmYyyy(new Date());
				}
			}

			function toggleExtendablePo() {
				if (extendablePo && extendablePo.checked) {
					extensionYears.removeAttribute("disabled");
					if (!extensionYears.value) {
						extensionYears.value = "1";
					}
					extensionDate.setAttribute("readonly", "readonly");
					extensionDate.removeAttribute("disabled");
					if (calendarExtensionDate) {
						calendarExtensionDate.setAttribute("disabled", "disabled");
					}
					updateExtensionDateFromYears();
				} else {
					extensionYears.value = "";
					extensionYears.setAttribute("disabled", "disabled");
					extensionDate.value = "";
					extensionDate.setAttribute("disabled", "disabled");
					extensionDate.setAttribute("readonly", "readonly");
					if (calendarExtensionDate) {
						calendarExtensionDate.setAttribute("disabled", "disabled");
					}
					clearFieldError("extensionYears");
					clearFieldError("extensionDate");
				}
			}

			function updateExtExtensionDateFromYears() {
				if (!extYearsSelect || !extExtensionDateInput) return;

				clearFieldError("extYears");
				clearFieldError("extExtensionDate");
				extExtensionDateInput.setAttribute("readonly", "readonly");

				const selectedYr = extYearsSelect.value;
				if (!selectedYr) {
					if (selectedExtendablePoEndDate) {
						extExtensionDateInput.value = formatDdMmmYyyy(selectedExtendablePoEndDate);
					} else {
						resetExtExtensionDateToToday();
					}
					return;
				}

				if (!extPoSelect || !extPoSelect.value) {
					setFieldError("extExtensionDate", "Please select a PO No first.");
					return;
				}

				if (!selectedExtendablePoEndDate) {
					setFieldError("extExtensionDate", "No saved PO End Date found for this PO No.");
					return;
				}

				extExtensionDateInput.value = addYearsClamped(selectedExtendablePoEndDate, selectedYr);
			}

			function fetchExtendablePoEndDate(clientId, poNo) {
				selectedExtendablePoEndDate = null;
				resetExtExtensionDateToToday();
				clearFieldError("extExtensionDate");

				if (!clientId || !poNo) return;

				const url = CONTEXT_PATH + "/po-master/get-po-end-date?clientID="
						+ encodeURIComponent(clientId) + "&poNo=" + encodeURIComponent(poNo);

				fetch(url, { headers: { "Accept": "application/json" } })
					.then(function(res) {
						if (!res.ok) {
							throw new Error("HTTP " + res.status);
						}
						return res.text();
					})
					.then(function(rawText) {
						const trimmed = (rawText || "").trim();
						if (!trimmed) {
							setFieldError("extExtensionDate", "No PO End Date found in database.");
							return;
						}

						let dateStr = trimmed;
						try {
							const parsedJson = JSON.parse(trimmed);
							if (parsedJson && typeof parsedJson.poEndDate === "string") {
								dateStr = parsedJson.poEndDate.trim();
							}
						} catch (e) {
							// Plain text date fallback
						}

						if (!dateStr) {
							setFieldError("extExtensionDate", "Saved PO End Date is empty for this PO.");
							return;
						}

						selectedExtendablePoEndDate = parseAnyDate(dateStr);
						if (selectedExtendablePoEndDate) {
							if (extYearsSelect && extYearsSelect.value) {
								updateExtExtensionDateFromYears();
							} else if (extExtensionDateInput) {
								extExtensionDateInput.value = formatDdMmmYyyy(selectedExtendablePoEndDate);
							}
						} else {
							setFieldError("extExtensionDate", "Invalid PO End Date received.");
						}
					})
					.catch(function(err) {
						setFieldError("extExtensionDate", "Error fetching PO End Date: " + err.message);
					});
			}

			function validateExtendBlock() {
				["extClientID", "extPoNo", "extYears", "extExtensionDate"].forEach(function(id) {
					clearFieldError(id);
				});

				const errors = [];

				if (!extClientSelect || !extClientSelect.value) {
					setFieldError("extClientID", "Please select a Client Name.", errors);
				}

				if (!extPoSelect || !extPoSelect.value) {
					setFieldError("extPoNo", "Please select a PO No.", errors);
				}

				if (!extYearsSelect || !extYearsSelect.value) {
					setFieldError("extYears", "Please select Years.", errors);
				}

				if (!extExtensionDateInput || !extExtensionDateInput.value.trim()) {
					setFieldError("extExtensionDate", "Extension Date is required.", errors);
				} else if (!parseAnyDate(extExtensionDateInput.value.trim())) {
					setFieldError("extExtensionDate", "Please enter a valid Extension Date.", errors);
				}

				if (errors.length > 0) {
					const firstInvalid = document.querySelector("#extClientID.is-invalid-field, #extPoNo.is-invalid-field, #extYears.is-invalid-field, #extExtensionDate.is-invalid-field");
					if (firstInvalid && typeof firstInvalid.scrollIntoView === "function") {
						firstInvalid.scrollIntoView({ behavior: "smooth", block: "center" });
					}
					return false;
				}

				return true;
			}

			function toggleDesignApproval() {
				if (designPending && designPending.checked) {
					approvedDesignFile.value = "";
					approvedDesignFile.setAttribute("disabled", "disabled");
					clearFieldError("approvedDesignFile");
					validateDuplicateFilesLive();
				} else if (approvedDesignFile) {
					approvedDesignFile.removeAttribute("disabled");
				}
			}

			function validateForm() {
				clearAllValidation();
				const errors = [];

				const clientVal = clientSelect ? clientSelect.value : "";
				if (!clientVal) {
					setFieldError("clientID", "Please select a Client Name.", errors);
				} else if (clientVal === "ADD NEW") {
					if (!newClientNameInput || !newClientNameInput.value.trim()) {
						setFieldError("newClientName", "Please enter a New Client Name.", errors);
					}
				}

				if (!categorySelect || !categorySelect.value) {
					setFieldError("categoryID", "Please select a Category.", errors);
				}

				if (!poNoInput || !poNoInput.value.trim()) {
					setFieldError("poNo", "Please enter PO Number.", errors);
				}

				const fromStr = poDateFromInput ? poDateFromInput.value.trim() : "";
				const toStr = poDateToInput ? poDateToInput.value.trim() : "";
				if (!fromStr) {
					setFieldError("poDateFrom", "Please select From Date.", errors);
				}
				if (!toStr) {
					setFieldError("poDateTo", "Please select To Date.", errors);
				}
				if (fromStr && toStr) {
					validatePoDateRangeLive(errors);
				}

				if (extendablePo && extendablePo.checked) {
					if (!extensionYears || !extensionYears.value) {
						setFieldError("extensionYears", "Please select extension years.", errors);
					}
				}

				const qtyVal = poQtyInput ? poQtyInput.value.trim() : "";
				if (!qtyVal || isNaN(Number(qtyVal)) || Number(qtyVal) <= 0) {
					setFieldError("poQty", "Please enter a valid PO Qty greater than 0.", errors);
				}

				if (tenderJobRadio && tenderJobRadio.checked) {
					if (!tenderNoInput || !tenderNoInput.value.trim()) {
						setFieldError("tenderNo", "Tender No is compulsory for Tender Job.", errors);
					}
				}

				if (!poQuantityIsForSelect || !poQuantityIsForSelect.value) {
					setFieldError("poQuantityIsFor", "Please select PO Quantity Is For.", errors);
				}

				const isDesignPending = designPending && designPending.checked;
				const isApprovedDesignMissing = !isDesignPending
						&& (!approvedDesignFile || !approvedDesignFile.files || approvedDesignFile.files.length === 0);

				if (isApprovedDesignMissing) {
					errors.push("Please select Approved Design file.");
				}

				validateDuplicateFilesLive(errors);

				// Re-apply Approved Design compulsory error after clearFileErrors()
				if (isApprovedDesignMissing) {
					setFieldError("approvedDesignFile", "Please select Approved Design file.");
				}

				if (errors.length > 0) {
					const firstInvalid = form.querySelector(".is-invalid-field");
					if (firstInvalid && typeof firstInvalid.scrollIntoView === "function") {
						firstInvalid.scrollIntoView({ behavior: "smooth", block: "center" });
					}
					return false;
				}

				return true;
			}

			function executeSavePo() {
				if (!form) return;
				hideModal(savePoModalEl);
				showLoader();
				form.submit();
			}

			window.savePOMaster = function() {
				if (!form) return;
				if (!validateForm()) {
					return;
				}
				showModal(savePoModalEl, "Are you sure you want to save this PO?", executeSavePo);
			};

			window.loadPoNumbersByClient = function(clientId) {
				selectedExtendablePoEndDate = null;
				resetExtExtensionDateToToday();
				clearFieldError("extClientID");
				clearFieldError("extPoNo");
				clearFieldError("extExtensionDate");

				if (!extPoSelect) return;
				extPoSelect.innerHTML = '<option value="">Select PO No</option>';
				if (!clientId) return;

				fetch(CONTEXT_PATH + "/po-master/get-extendable-pos-by-client?clientID=" + encodeURIComponent(clientId))
					.then(function(res) { return res.ok ? res.json() : []; })
					.then(function(poNumbers) {
						if (!Array.isArray(poNumbers)) return;
						poNumbers.forEach(function(poNoStr) {
							if (!poNoStr) return;
							const opt = document.createElement("option");
							opt.value = poNoStr;
							opt.textContent = poNoStr;
							extPoSelect.appendChild(opt);
						});
					})
					.catch(function() {
						setFieldError("extPoNo", "Unable to load PO numbers for selected client.");
					});
			};

			function executeExtendPo() {
				hideModal(extendPoModalEl);
				showLoader();
				const params = new URLSearchParams({
					clientID: extClientSelect.value,
					poNo: extPoSelect.value,
					years: extYearsSelect.value,
					extensionDate: extExtensionDateInput.value.trim()
				});

				fetch(CONTEXT_PATH + "/po-master/extend-po", {
					method: "POST",
					headers: { "Content-Type": "application/x-www-form-urlencoded" },
					body: params.toString()
				})
				.then(function(res) {
					return res.text().then(function(text) {
						return { ok: res.ok, text: text.trim() };
					});
				})
				.then(function(result) {
					hideLoader();
					if (result.ok && result.text === "SUCCESS") {
						const newExtendedDate = extExtensionDateInput.value.trim();
						selectedExtendablePoEndDate = parseAnyDate(newExtendedDate);
						extYearsSelect.value = "";
						const alertBox = document.getElementById("ajaxSuccessAlert");
						const alertMsg = document.getElementById("ajaxSuccessMessage");
						if (alertBox && alertMsg) {
							alertMsg.textContent = "PO extended successfully! New PO End Date: " + newExtendedDate;
							alertBox.classList.remove("d-none");
							alertBox.scrollIntoView({ behavior: "smooth", block: "center" });
						}
					} else {
						setFieldError("extExtensionDate", result.text || "Unable to extend PO.");
					}
				})
				.catch(function() {
					hideLoader();
					setFieldError("extExtensionDate", "Error extending PO.");
				});
			}

			window.extendPO = function() {
				if (!validateExtendBlock()) {
					return;
				}
				showModal(extendPoModalEl, "Are you sure you want to extend this PO?", executeExtendPo);
			};

			if (confirmSavePoYesBtn) {
				confirmSavePoYesBtn.addEventListener("click", executeSavePo);
			}

			if (confirmExtendPoYesBtn) {
				confirmExtendPoYesBtn.addEventListener("click", executeExtendPo);
			}

			document.addEventListener("DOMContentLoaded", function() {
				disableAutocompleteOnInputs();
				lockPoEntryDate();
				resetExtExtensionDateToToday();

				const todayDate = new Date();

				if (typeof flatpickr === "function") {
					flatpickr("#poDateFromPicker", {
						wrap: true,
						dateFormat: "d-M-Y",
						defaultDate: todayDate,
						allowInput: true,
						onReady: function(selectedDates, dateStr, instance) {
							if (instance.input) {
								instance.input.setAttribute("autocomplete", "off");
							}
						},
						onOpen: function(selectedDates, dateStr, instance) {
							if (!dateStr) {
								instance.jumpToDate(todayDate);
							}
						},
						onChange: function() {
							validatePoDateRangeLive();
						},
						onClose: function() {
							validatePoDateRangeLive();
						}
					});

					flatpickr("#poDateToPicker", {
						wrap: true,
						dateFormat: "d-M-Y",
						defaultDate: todayDate,
						allowInput: true,
						onReady: function(selectedDates, dateStr, instance) {
							if (instance.input) {
								instance.input.setAttribute("autocomplete", "off");
							}
						},
						onOpen: function(selectedDates, dateStr, instance) {
							if (!dateStr) {
								instance.jumpToDate(todayDate);
							}
						},
						onChange: function() {
							validatePoDateRangeLive();
						},
						onClose: function() {
							validatePoDateRangeLive();
						}
					});
				}

				if (poDateFromInput) {
					poDateFromInput.addEventListener("change", validatePoDateRangeLive);
					poDateFromInput.addEventListener("blur", validatePoDateRangeLive);
				}
				if (poDateToInput) {
					poDateToInput.addEventListener("change", validatePoDateRangeLive);
					poDateToInput.addEventListener("blur", validatePoDateRangeLive);
				}

				UPLOAD_FILE_IDS.forEach(function(fieldId) {
					const fileInput = document.getElementById(fieldId);
					if (fileInput) {
						fileInput.addEventListener("change", function() {
							validateDuplicateFilesLive();
						});
					}
				});

				if (extendablePo) {
					extendablePo.addEventListener("change", toggleExtendablePo);
				}
				if (extensionYears) {
					extensionYears.addEventListener("change", updateExtensionDateFromYears);
				}

				if (extPoSelect) {
					extPoSelect.addEventListener("change", function() {
						clearFieldError("extPoNo");
						const clientId = extClientSelect ? extClientSelect.value : "";
						fetchExtendablePoEndDate(clientId, this.value);
					});
				}
				if (extYearsSelect) {
					extYearsSelect.addEventListener("change", updateExtExtensionDateFromYears);
				}
				if (extExtensionDateInput) {
					extExtensionDateInput.setAttribute("readonly", "readonly");
				}

				if (designApproved) {
					designApproved.addEventListener("change", toggleDesignApproval);
				}
				if (designPending) {
					designPending.addEventListener("change", toggleDesignApproval);
				}
				if (normalJobRadio) {
					normalJobRadio.addEventListener("change", toggleTenderRequirement);
				}
				if (tenderJobRadio) {
					tenderJobRadio.addEventListener("change", toggleTenderRequirement);
				}

				toggleExtendablePo();
				toggleDesignApproval();
				toggleTenderRequirement();
			});

			window.addEventListener("pageshow", function() {
				hideLoader();
				disableAutocompleteOnInputs();
			});
		})();
	</script>
</body>
</html>