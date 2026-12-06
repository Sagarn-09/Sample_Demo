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

<title>Job Detail Entry Form</title>

<!-- SEO Optimization -->
<meta name="description" content="Job Detail Entry - Printography">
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

</head>

<body>

	<!-- Global Loader Overlay Element -->
	<div id="global-loader"
		style="display: none; position: fixed; inset: 0; background: rgba(255, 255, 255, 0.75); z-index: 9999; justify-content: center; align-items: center;">
		<div class="spinner-border text-primary" role="status"
			style="width: 3rem; height: 3rem;">
			<span class="visually-hidden">Loading...</span>
		</div>
	</div>

	<div class="main-wrapper">

		<jsp:include page="/WEB-INF/views/pages/header.jsp" />

		<!-- START: Header Banner -->
		<div class="page-header">
			<div>
				<h1 class="page-title">${isEditMode ? 'Edit Job Detail Form' : 'Job Detail Entry Form'}</h1>
			</div>
		</div>
		<!-- END: Header Banner -->

		<form:form modelAttribute="command"
			action="${pageContext.request.contextPath}/job-detail-entry?mm=display-JobDetail"
			method="POST" id="userForm" novalidate="novalidate">

			<!-- Error Message Alert -->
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

			<!-- Success Message Alert -->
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

			<div class="row g-4 mb-4">

				<!-- LEFT CARD (Main Job Details Form) -->
				<div class="col-12 col-lg-7">
					<div class="card border-light shadow-sm p-4 h-100">

						<!-- Preserve existing search/filter parameters -->
						<input type="hidden" name="filterType" id="filterType"
							value="${filterType}"> <input type="hidden" name="data"
							id="data" value="${data}"> <input type="hidden"
							name="jobTypeRadio"
							value="${empty jobTypeRadio ? 'all' : jobTypeRadio}">
						<!-- Hidden ID field for Edit mode -->
						<input type="hidden" name="id" value="${user.id}" />

						<div class="top-section">
							<!-- LEFT MAIN FORM CARD -->
							<div class="left-panel">
								<div class="main-form-card">

									<!-- Inline Rejected Job Row -->
									<div class="field-row mb-3">
										<div class="row align-items-center">
											<div class="col-6">
												<label class="rejected-inline-label form-label-custom mb-0"
													style="color: red; display: block;">Is This a
													Rejected Job Received For</label>
											</div>
											<div class="col-6">
												<div class="radio-inline d-flex gap-3">
													<div class="form-check">
														<input class="form-check-input" type="radio"
															name="rejectedJob" id="rejectedNo" value="NO"
															<c:if test="${empty bean.rejectionReason}">checked="checked"</c:if>>
														<label class="form-check-label red-label" for="rejectedNo"
															style="color: red; display: block;">NO</label>
													</div>
													<div class="form-check">
														<input class="form-check-input" type="radio"
															name="rejectedJob" id="rejectedYes" value="YES"
															<c:if test="${not empty bean.rejectionReason}">checked="checked"</c:if>>
														<label class="form-check-label red-label"
															for="rejectedYes" style="color: red; display: block;">YES</label>
													</div>
												</div>
											</div>
										</div>
									</div>

									<!-- Rejection Reason Container -->
									<div id="rejectionReasonContainer"
										class="rejection-container-inline mb-3"
										style="display: ${not empty bean.rejectionReason ? 'block' : 'none'};">
										<div class="row align-items-center">
											<div class="col-4">
												<label class="red-label form-label-custom mb-0"
													for="rejectionReason" style="color: red;">Rejection
													Reason</label>
											</div>
											<div class="col-8">
												<input type="text" class="form-control" id="rejectionReason"
													name="rejectionReason" placeholder="Enter reason..."
													oninput="clearFieldError('rejectionReason')"
													value="${not empty bean.rejectionReason ? bean.rejectionReason : param.rejectionReason}">
												<div id="rejectionReasonError"
													class="text-danger small mt-1" style="display: none;">Please
													enter rejection reason</div>
											</div>
										</div>
									</div>

									<!-- Print MIS Row -->
									<div class="print-mis-row mb-3">
										<div class="row align-items-center">
											<div class="col-4">
												<label class="print-mis-label form-label-custom mb-0"
													for="printSoNumber">Enter SO Number Of Print</label>
											</div>
											<div class="col-8">
												<div class="d-flex gap-2">
													<input type="text" class="form-control" id="printSoNumber"
														name="printSoNumber" autocomplete="off"
														value="${param.printSoNumber}"
														placeholder="Enter SO No...">
													<button type="button"
														class="btn-custom btn-custom-secondary text-nowrap"
														onclick="loadPrintMIS()">
														<i class="bi bi-cloud-download me-1"></i> Load Data from
														print MIS
													</button>
												</div>
											</div>
										</div>
									</div>

									<!-- Job ID (Always Readonly: Auto-generated on Add, Loaded on Edit) -->
									<div class="field-row mb-3">
										<div class="row align-items-center">
											<div class="col-4">
												<label for="jobId" class="form-label-custom mb-0">
													Job ID <span class="text-danger">*</span>
												</label>
											</div>
											<div class="col-8">
												<input type="text" class="form-control bg-light" id="jobId"
													name="jobId" value="${bean.jobId}"
													placeholder="Auto Job ID" readonly="readonly"
													oninput="clearFieldError('jobId')" />
												<div id="jobIdError" class="text-danger small mt-1"
													style="display: none;">Please enter job id</div>
											</div>
										</div>
									</div>

									<!-- Entry Date (With Calendar Icon) -->
									<div class="field-row mb-3">
										<div class="row align-items-center">
											<div class="col-4">
												<label for="entryDate" class="form-label-custom mb-0">Entry
													Date</label>
											</div>
											<div class="col-8">
												<div class="input-group" id="entryDatePicker">
													<input type="text" class="form-control" id="entryDate"
														name="entryDate"
														value="<fmt:formatDate value='${bean.entryDate}' pattern='dd-MMM-yyyy'/>"
														data-input>
													<button class="btn btn-outline-secondary" type="button"
														data-toggle>
														<i class="bi bi-calendar3"></i>
													</button>
												</div>
											</div>
										</div>
									</div>

									<!-- Job Type -->
									<div class="field-row mb-3">
										<div class="row align-items-center">
											<div class="col-4">
												<label class="form-label-custom mb-0">Job Type</label>
											</div>
											<div class="col-8">
												<div class="radio-inline d-flex gap-3">
													<div class="form-check">
														<input class="form-check-input" type="radio"
															name="jobType" id="jobExternal" value="External"
															<c:if test="${empty bean.jobType or bean.jobType eq 'External'}">checked="checked"</c:if>>
														<label class="form-check-label" for="jobExternal">External</label>
													</div>
													<div class="form-check">
														<input class="form-check-input" type="radio"
															name="jobType" id="jobInternal" value="Internal"
															<c:if test="${bean.jobType eq 'Internal'}">checked="checked"</c:if>>
														<label class="form-check-label" for="jobInternal">Internal</label>
													</div>
												</div>
											</div>
										</div>
									</div>

									<!-- Client Name * -->
									<div class="field-row mb-3">
										<div class="row align-items-center">
											<div class="col-4">
												<label for="clientID" class="form-label-custom mb-0">
													Client Name <span class="text-danger">*</span>
												</label>
											</div>

											<div class="col-8">
												<form:select class="form-select" id="clientID"
													path="clientID.clientMasterAutoId"
													onchange="handleClientSelection(this); clearFieldError('clientID')">

													<option value="">Select Client</option>
													<c:set var="addNewAdded" value="false" />

													<c:forEach items="${clientList}" var="client">
														<c:choose>
															<c:when
																test="${client.clientName eq 'ADD NEW' or client.clientName eq '+ Add New Client'}">
																<c:if test="${not addNewAdded}">
																	<option value="ADD NEW" title="+ Add New Client">+
																		Add New Client</option>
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
																	title="<c:out value='${client.clientName}'/>"
																	<c:if test="${bean.clientID != null && bean.clientID.clientMasterAutoId eq client.clientMasterAutoId}">selected="selected"</c:if>>
																	<c:out value="${displayName}" />
																</option>
															</c:otherwise>
														</c:choose>
													</c:forEach>

													<c:if test="${not addNewAdded}">
														<option value="ADD NEW" title="+ Add New Client">+
															Add New Client</option>
													</c:if>
												</form:select>

												<div id="clientIDError" class="text-danger small mt-1"
													style="display: none;">Please select client name</div>

												<input type="text" class="form-control mt-2"
													id="newClientName" name="newClientName"
													placeholder="Enter New Client Name" style="display: none;"
													oninput="clearFieldError('newClientName')">
												<div id="newClientNameError" class="text-danger small mt-1"
													style="display: none;">Please enter new client name</div>
											</div>
										</div>
									</div>

									<!-- Job Category * -->
									<div class="field-row mb-3">
										<div class="row align-items-center">
											<div class="col-4">
												<label for="jobCategory" class="form-label-custom mb-0">
													Job Category <span class="text-danger">*</span>
												</label>
											</div>
											<div class="col-8">
												<select class="form-select" id="jobCategory"
													name="jobCategory.jobCategoryMasterAutoId"
													onchange="clearFieldError('jobCategory')">
													<option value="">Select Job Category</option>
													<c:forEach items="${categoryList}" var="cat">
														<option value="${cat.jobCategoryMasterAutoId}"
															<c:if test="${bean.jobCategory != null && bean.jobCategory.jobCategoryMasterAutoId eq cat.jobCategoryMasterAutoId}">selected="selected"</c:if>>
															<c:out value="${cat.jobCategoryName}" />
														</option>
													</c:forEach>
												</select>
												<div id="jobCategoryError" class="text-danger small mt-1"
													style="display: none;">Please select job category</div>
											</div>
										</div>
									</div>

									<!-- Sub Category * -->
									<div class="field-row mb-3">
										<div class="row align-items-center">
											<div class="col-4">
												<label for="subCategory" class="form-label-custom mb-0">
													Sub Category <span class="text-danger">*</span>
												</label>
											</div>
											<div class="col-8">
												<select class="form-select" id="subCategory"
													name="jobSubCategory.jobSubCategoryAutoId"
													data-selected-subcat="${bean.jobSubCategory != null ? bean.jobSubCategory.jobSubCategoryAutoId : ''}"
													onchange="clearFieldError('subCategory')">
													<option value="">Select Sub Category</option>
												</select>
												<div id="subCategoryError" class="text-danger small mt-1"
													style="display: none;">Please select sub category</div>
											</div>
										</div>
									</div>

									<!-- PO Number * -->
									<div class="field-row mb-2">
										<div class="row align-items-center">
											<div class="col-4">
												<label for="poNumber" class="form-label-custom mb-0">
													PO Number <span class="text-danger">*</span>
												</label>
											</div>
											<div class="col-8">
												<div class="d-flex align-items-center gap-2 w-100">
													<input type="checkbox" class="form-check-input"
														id="poRequired" name="poRequired" value="true"
														onchange="clearFieldError('poNumber')">
													<c:set var="trimmedBeanPo" value="${fn:trim(bean.poNo)}" />
													<select class="form-select" id="poNumber" name="poNo"
														data-selected-po="${trimmedBeanPo}"
														onchange="clearFieldError('poNumber')">
														<option value="">Select PO Number</option>
														<c:if test="${not empty trimmedBeanPo}">
															<option value="${trimmedBeanPo}" selected="selected">
																<c:out value="${trimmedBeanPo}" />
															</option>
														</c:if>
													</select>
												</div>
												<div id="poNumberError" class="text-danger small mt-1"
													style="display: none;">Please select PO number</div>
											</div>
										</div>
									</div>

									<!-- PO Balance -->
									<div class="po-balance mb-3 text-end fw-bold">
										PO Balance : <span id="poBalance" class="fw-bold text-danger">
											<c:out value="${not empty poBalance ? poBalance : 0}" />
										</span>
									</div>

									<!-- Quantity -->
									<div class="field-row mb-3">
										<div class="row align-items-center">
											<div class="col-4">
												<label for="quantity" class="form-label-custom mb-0">
													Quantity <span class="text-danger">*</span>
												</label>
											</div>
											<div class="col-8">
												<input type="text" class="form-control" id="quantity"
													name="quantity" min="0" value="${bean.quantity}"
													oninput="clearFieldError('quantity')">
												<div id="quantityError" class="text-danger small mt-1"
													style="display: none;">Please enter valid quantity</div>
											</div>
										</div>
									</div>

									<!-- Requisition Slip -->
									<div class="field-row mb-3">
										<div class="row align-items-center">
											<div class="col-4">
												<label for="requisitionSlipNo"
													class="form-label-custom mb-0"> Requisition Slip No
													<span class="text-danger">*</span>
												</label>
											</div>
											<div class="col-8">
												<div class="d-flex gap-2 w-100">
													<input type="text" class="form-control"
														id="requisitionSlipNo" name="requisitionSlipNo"
														value="${bean.requisitionSlipNo}"
														oninput="clearFieldError('requisitionSlipNo')"> <a
														href="${pageContext.request.contextPath}/job-requisition?mm=display-jobRequisition"
														target="_blank"
														class="btn-custom btn-custom-secondary text-decoration-none d-inline-flex align-items-center justify-content-center"
														title="Search requisition slip">...</a>
												</div>
												<div id="requisitionSlipNoError"
													class="text-danger small mt-1" style="display: none;">Please
													enter requisition slip no</div>
											</div>
										</div>
									</div>

									<!-- Sales Person * -->
									<div class="field-row mb-3">
										<div class="row align-items-center">
											<div class="col-4">
												<label for="salesId" class="form-label-custom mb-0">
													Sales Person <span class="text-danger">*</span>
												</label>
											</div>
											<div class="col-8">
												<select class="form-select" id="salesId" name="salesId.id"
													onchange="clearFieldError('salesId')">
													<option value="">Select Sales Person</option>
													<c:forEach items="${salesList}" var="sales">
														<option value="${sales.id}"
															<c:if test="${bean.salesId != null && bean.salesId.id eq sales.id}">selected="selected"</c:if>>
															<c:out value="${sales.name}" />
														</option>
													</c:forEach>
												</select>
												<div id="salesIdError" class="text-danger small mt-1"
													style="display: none;">Please select sales person</div>
											</div>
										</div>
									</div>

									<!-- Incharge * -->
									<div class="field-row mb-3">
										<div class="row align-items-center">
											<div class="col-4">
												<label for="inchargeId" class="form-label-custom mb-0">
													Incharge <span class="text-danger">*</span>
												</label>
											</div>
											<div class="col-8">
												<select class="form-select" id="inchargeId"
													name="inchargeId" onchange="clearFieldError('inchargeId')">
													<option value="">Select Incharge</option>
													<c:forEach items="${inchargeList}" var="incharge">
														<option value="${incharge.id}"
															<c:if test="${bean.inchargeId != null && bean.inchargeId eq incharge.id}">selected="selected"</c:if>>
															<c:out value="${incharge.name}" />
														</option>
													</c:forEach>
												</select>
												<div id="inchargeIdError" class="text-danger small mt-1"
													style="display: none;">Please select incharge</div>
											</div>
										</div>
									</div>

									<!-- Approval Date (With Calendar Icon) -->
									<div class="field-row mb-3">
										<div class="row align-items-center">
											<div class="col-4">
												<label for="approvalDate" class="form-label-custom mb-0">Approval
													Date</label>
											</div>
											<div class="col-8">
												<div class="input-group" id="approvalDatePicker">
													<input type="text" class="form-control" id="approvalDate"
														name="approvalDate"
														value="<fmt:formatDate value='${bean.approvalDate}' pattern='dd-MMM-yyyy'/>"
														data-input>
													<button class="btn btn-outline-secondary" type="button"
														data-toggle>
														<i class="bi bi-calendar3"></i>
													</button>
												</div>
											</div>
										</div>
									</div>

									<!-- Approval Type -->
									<div class="field-row mb-0">
										<div class="row align-items-center">
											<div class="col-4">
												<label class="form-label-custom mb-0">Approval Type</label>
											</div>
											<div class="col-8">
												<div class="radio-inline d-flex gap-3">
													<div class="form-check">
														<input class="form-check-input" type="radio"
															name="approvalType" id="approvalPending" value="Pending"
															<c:if test="${empty bean.approvalType or bean.approvalType eq 'Pending'}">checked="checked"</c:if>>
														<label class="form-check-label" for="approvalPending">Pending</label>
													</div>
													<div class="form-check">
														<input class="form-check-input" type="radio"
															name="approvalType" id="approvalReceived"
															value="Received"
															<c:if test="${bean.approvalType eq 'Received'}">checked="checked"</c:if>>
														<label class="form-check-label" for="approvalReceived">Received</label>
													</div>
												</div>
											</div>
										</div>
									</div>

								</div>
							</div>
						</div>

					</div>
				</div>

				<!-- RIGHT CARD (Process Selection * & Action Footer) -->
				<div class="col-12 col-lg-5">
					<div class="card border-light shadow-sm p-4 h-100">
						<div class="right-panel">

							<div class="process-panel-card">
								<div class="process-heading mb-2 fw-bold">
									<span>Process Selection <span class="text-danger">*</span></span>
								</div>

								<c:set var="savedProcJoined" value="|" />
								<c:forEach items="${savedProcesses}" var="sp">
									<c:set var="savedProcJoined"
										value="${savedProcJoined}${fn:toLowerCase(fn:trim(sp))}|" />
								</c:forEach>

								<!-- Scrollable Process List -->
								<div class="process-list" id="processList"
									style="max-height: 500px; overflow-y: auto; border: 1px solid #dee2e6; border-radius: 4px; padding: 10px;">
									<c:choose>
										<c:when test="${not empty processNames}">
											<c:forEach items="${processNames}" var="process"
												varStatus="loop">
												<c:set var="procTrimmedLower"
													value="|${fn:toLowerCase(fn:trim(process))}|" />
												<div class="process-item mb-2"
													data-name="${fn:toLowerCase(process)}">
													<input type="checkbox" id="process_${loop.index}"
														name="selectedProcesses" value="${process}"
														onclick="clearProcessError()"
														<c:if test="${fn:contains(savedProcJoined, procTrimmedLower) or fn:toUpperCase(fn:trim(selectedProcess)) eq fn:toUpperCase(fn:trim(process))}">
															checked="checked"
														</c:if>>
													<label for="process_${loop.index}" class="ms-1"> <c:out
															value="${process}" />
													</label>
												</div>
											</c:forEach>
										</c:when>
										<c:otherwise>
											<c:forEach items="${departmentwiseList}" var="plan"
												varStatus="loop">
												<c:set var="procTrimmedLower"
													value="|${fn:toLowerCase(fn:trim(plan.processName))}|" />
												<div class="process-item mb-2"
													data-name="${fn:toLowerCase(plan.processName)}">
													<input type="checkbox" id="mappedProcess_${loop.index}"
														name="selectedProcesses" value="${plan.processName}"
														onclick="clearProcessError()"
														<c:if test="${fn:contains(savedProcJoined, procTrimmedLower) or fn:toUpperCase(fn:trim(selectedProcess)) eq fn:toUpperCase(fn:trim(plan.processName))}">
															checked="checked"
														</c:if>>
													<label for="mappedProcess_${loop.index}" class="ms-1">
														<c:out value="${plan.processName}" />
													</label>
												</div>
											</c:forEach>

											<c:if test="${empty departmentwiseList}">
												<div class="process-empty text-center py-3 text-muted">
													<i class="bi bi-folder2-open"
														style="font-size: 32px; display: block; margin-bottom: 8px;"></i>
													No process records available.
												</div>
											</c:if>
										</c:otherwise>
									</c:choose>
								</div>

								<!-- Inline Error Message Container -->
								<div id="processError" class="text-danger small mt-1"
									style="display: none;">Please select at least one process</div>
							</div>

							<!-- ACTION FOOTER -->
							<div class="mobile-action-footer mt-4">
								<div class="dates-row mb-3">
									<div class="bottom-field-group mb-2">
										<label for="expectedDelivery-m" class="form-label-custom">Expected
											Delivery</label>
										<div class="input-group" id="expectedDeliveryPicker">
											<input type="text" class="form-control"
												id="expectedDelivery-m" name="expectedDelivery_m"
												value="<fmt:formatDate value='${bean.expectedDeliveyDate}' pattern='dd-MMM-yyyy'/>"
												data-input>
											<button class="btn btn-outline-secondary" type="button"
												data-toggle>
												<i class="bi bi-calendar3"></i>
											</button>
										</div>
									</div>

									<c:set var="sampleApprovedDisplay">
										<c:choose>
											<c:when test="${not empty bean.sampleApprovedDate}">
												<fmt:formatDate value="${bean.sampleApprovedDate}"
													pattern="dd-MMM-yyyy" />
											</c:when>
											<c:otherwise>14-Sep-2021</c:otherwise>
										</c:choose>
									</c:set>

									<div class="bottom-field-group">
										<label for="sampleApprovedDate-m" class="form-label-custom">Sample
											Approved</label>
										<div class="input-group" id="sampleApprovedPicker">
											<input type="text" class="form-control"
												id="sampleApprovedDate-m" name="sampleApprovedDate_m"
												value="${fn:trim(sampleApprovedDisplay)}" data-input>
											<button class="btn btn-outline-secondary" type="button"
												data-toggle>
												<i class="bi bi-calendar3"></i>
											</button>
										</div>
									</div>
								</div>

								<div class="action-buttons-row d-flex gap-2">
									<button type="button"
										class="btn-custom btn-custom-primary flex-grow-1"
										onclick="saveJobDetails()">
										<i class="bi bi-check-lg me-1"></i> ${isEditMode ? 'Update' : 'Save'}
									</button>

									<button type="button"
										class="btn-custom btn-custom-secondary flex-grow-1"
										onclick="exitJobDetails()">
										<i class="bi bi-box-arrow-left me-1"></i> EXIT
									</button>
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

	<script>
		(function() {
			"use strict";

			const contextPath = "${pageContext.request.contextPath}";
			const form = document.getElementById("userForm");
			const loader = document.getElementById("global-loader");
			const rejectedYes = document.getElementById("rejectedYes");
			const rejectedNo = document.getElementById("rejectedNo");
			const rejectionReasonContainer = document.getElementById("rejectionReasonContainer");
			const rejectionReasonInput = document.getElementById("rejectionReason");

			const clientSelect = document.getElementById("clientID");
			const categorySelect = document.getElementById("jobCategory");
			const subCategorySelect = document.getElementById("subCategory");
			const poSelect = document.getElementById("poNumber");
			const poBalanceEl = document.getElementById("poBalance");

			function showLoader() {
				if (loader) {
					loader.style.display = "flex";
				}
			}

			function hideLoader() {
				if (loader) {
					loader.style.display = "none";
				}
			}

			function setPoBalanceDisplay(balance) {
				if (!poBalanceEl) return;
				const val = (balance === null || balance === undefined || balance === "") ? 0 : balance;
				poBalanceEl.textContent = val;
			}

			function resetPoDropdown(keepSelectedValue) {
				if (!poSelect) return;
				const currentSelected = keepSelectedValue !== undefined
					? String(keepSelectedValue)
					: String(poSelect.getAttribute("data-selected-po") || poSelect.value || "");

				poSelect.innerHTML = '<option value="">Select PO Number</option>';
				if (currentSelected) {
					const opt = document.createElement("option");
					opt.value = currentSelected;
					opt.textContent = currentSelected;
					opt.selected = true;
					poSelect.appendChild(opt);
				}
			}

			function resetSubCategoryDropdown(keepSelectedId) {
				if (!subCategorySelect) return;
				const currentSelected = keepSelectedId !== undefined
					? String(keepSelectedId)
					: String(subCategorySelect.getAttribute("data-selected-subcat") || subCategorySelect.value || "");

				subCategorySelect.innerHTML = '<option value="">Select Sub Category</option>';
				if (currentSelected) {
					subCategorySelect.setAttribute("data-selected-subcat", currentSelected);
				}
			}

			function loadPosByClient(clientId, selectedPoToKeep) {
				if (!poSelect) return;

				if (!clientId || clientId === "ADD NEW") {
					poSelect.innerHTML = '<option value="">Select PO Number</option>';
					setPoBalanceDisplay(0);
					return;
				}

				const url = contextPath + "/po-master/get-pos-by-client?clientID=" + encodeURIComponent(clientId);

				fetch(url, {
					method: "GET",
					headers: { "Accept": "application/json" }
				})
				.then(function(response) {
					if (!response.ok) throw new Error("Failed to load POs: " + response.status);
					return response.json();
				})
				.then(function(poList) {
					const targetPo = selectedPoToKeep !== undefined
						? String(selectedPoToKeep).trim()
						: String(poSelect.getAttribute("data-selected-po") || poSelect.value || "").trim();

					poSelect.innerHTML = '<option value="">Select PO Number</option>';
					let matched = false;

					if (Array.isArray(poList)) {
						poList.forEach(function(poItem) {
							const poStr = String(poItem || "").trim();
							if (!poStr) return;
							const option = document.createElement("option");
							option.value = poStr;
							option.textContent = poStr;
							if (targetPo && poStr === targetPo) {
								option.selected = true;
								matched = true;
							}
							poSelect.appendChild(option);
						});
					}

					if (targetPo && !matched) {
						const fallbackOpt = document.createElement("option");
						fallbackOpt.value = targetPo;
						fallbackOpt.textContent = targetPo;
						fallbackOpt.selected = true;
						poSelect.appendChild(fallbackOpt);
					}

					poSelect.setAttribute("data-selected-po", "");

					if (poSelect.value) {
						loadPoBalance(poSelect.value);
					} else {
						setPoBalanceDisplay(0);
					}
				})
				.catch(function(err) {
					console.error("Error fetching client POs:", err);
				});
			}

			function loadPoBalance(poNo) {
				const trimmedPo = String(poNo || "").trim();
				if (!trimmedPo) {
					setPoBalanceDisplay(0);
					return;
				}

				const url = contextPath + "/po-master/get-po-balance?poNo=" + encodeURIComponent(trimmedPo);

				fetch(url, {
					method: "GET",
					headers: { "Accept": "application/json" }
				})
				.then(function(response) {
					if (!response.ok) throw new Error("Failed to load PO balance: " + response.status);
					return response.json();
				})
				.then(function(balance) {
					setPoBalanceDisplay(balance);
				})
				.catch(function(err) {
					console.error("Error fetching PO balance:", err);
				});
			}

			function loadSubCategoriesByCategory(categoryId, selectedSubCatIdToKeep) {
				if (!subCategorySelect) return;

				if (!categoryId) {
					subCategorySelect.innerHTML = '<option value="">Select Sub Category</option>';
					return;
				}

				const url = contextPath + "/get-subcategories?categoryId=" + encodeURIComponent(categoryId);

				fetch(url, {
					method: "GET",
					headers: { "Accept": "application/json" }
				})
				.then(function(response) {
					if (!response.ok) throw new Error("Failed to load subcategories: " + response.status);
					return response.json();
				})
				.then(function(subCatList) {
					const targetSubCatId = selectedSubCatIdToKeep !== undefined
						? String(selectedSubCatIdToKeep).trim()
						: String(subCategorySelect.getAttribute("data-selected-subcat") || subCategorySelect.value || "").trim();

					subCategorySelect.innerHTML = '<option value="">Select Sub Category</option>';

					if (Array.isArray(subCatList)) {
						subCatList.forEach(function(item) {
							if (!item) return;
							const idVal = item.jobSubCategoryAutoId != null ? String(item.jobSubCategoryAutoId) : "";
							const nameVal = item.jobName || item.jobSubCategoryName || item.subCategoryName || "";
							if (!idVal) return;

							const option = document.createElement("option");
							option.value = idVal;
							option.textContent = nameVal;
							if (targetSubCatId && idVal === targetSubCatId) {
								option.selected = true;
							}
							subCategorySelect.appendChild(option);
						});
					}

					subCategorySelect.setAttribute("data-selected-subcat", "");
				})
				.catch(function(err) {
					console.error("Error fetching subcategories:", err);
				});
			}

			if (clientSelect) {
				clientSelect.addEventListener("change", function() {
					window.clearFieldError("clientID");
					const val = (this.value || "").trim();
					if (val === "ADD NEW") {
						resetPoDropdown("");
						setPoBalanceDisplay(0);
						return;
					}
					loadPosByClient(val, "");
				});
			}

			if (poSelect) {
				poSelect.addEventListener("change", function() {
					window.clearFieldError("poNumber");
					loadPoBalance(this.value);
				});
			}

			if (categorySelect) {
				categorySelect.addEventListener("change", function() {
					window.clearFieldError("jobCategory");
					loadSubCategoriesByCategory((this.value || "").trim(), "");
				});
			}

			window.clearFieldError = function(fieldId) {
				const errEl = document.getElementById(fieldId + "Error");
				if (errEl) {
					errEl.style.display = "none";
				}
			};

			window.clearProcessError = function() {
				const procErr = document.getElementById("processError");
				if (procErr) {
					procErr.style.display = "none";
				}
			};

			function toggleRejectionReason() {
				if (rejectedYes && rejectedYes.checked) {
					rejectionReasonContainer.style.display = "block";
					rejectionReasonInput.setAttribute("required", "required");
				} else {
					rejectionReasonContainer.style.display = "none";
					rejectionReasonInput.removeAttribute("required");
					rejectionReasonInput.value = "";
					window.clearFieldError("rejectionReason");
				}
			}

			if (rejectedYes && rejectedNo) {
				rejectedYes.addEventListener("change", toggleRejectionReason);
				rejectedNo.addEventListener("change", toggleRejectionReason);
				toggleRejectionReason();
			}

			function showFieldError(fieldId, errorId, message) {
				const errEl = document.getElementById(errorId);
				const fieldEl = document.getElementById(fieldId);
				if (errEl) {
					if (message) {
						errEl.textContent = message;
					}
					errEl.style.display = "block";
				}
				return fieldEl || null;
			}

			function validateFormFields() {
				let firstInvalid = null;

				function markInvalid(fieldId, errorId, message) {
					const el = showFieldError(fieldId, errorId, message);
					if (!firstInvalid && el) {
						firstInvalid = el;
					}
				}

				const errorIds = [
					"rejectionReasonError",
					"jobIdError",
					"clientIDError",
					"newClientNameError",
					"jobCategoryError",
					"subCategoryError",
					"poNumberError",
					"quantityError",
					"requisitionSlipNoError",
					"salesIdError",
					"inchargeIdError",
					"processError"
				];
				errorIds.forEach(function(id) {
					const el = document.getElementById(id);
					if (el) el.style.display = "none";
				});

				if (rejectedYes && rejectedYes.checked) {
					const reasonVal = (rejectionReasonInput ? rejectionReasonInput.value : "").trim();
					if (!reasonVal) {
						markInvalid("rejectionReason", "rejectionReasonError", "Please enter rejection reason");
					}
				}

				const jobIdInput = document.getElementById("jobId");
				const jobIdVal = (jobIdInput ? jobIdInput.value : "").trim();
				if (!jobIdVal) {
					markInvalid("jobId", "jobIdError", "Please enter job id");
				}

				const clientVal = (clientSelect ? clientSelect.value : "").trim();
				if (!clientVal || clientVal === "ADD NEW") {
					markInvalid("clientID", "clientIDError", "Please select client name");
				}

				const catVal = (categorySelect ? categorySelect.value : "").trim();
				if (!catVal) {
					markInvalid("jobCategory", "jobCategoryError", "Please select job category");
				}

				const subCatVal = (subCategorySelect ? subCategorySelect.value : "").trim();
				if (!subCatVal) {
					markInvalid("subCategory", "subCategoryError", "Please select sub category");
				}

				const poCheckbox = document.getElementById("poRequired");
				const currentPoVal = (poSelect ? poSelect.value : "").trim();
				if (poCheckbox && poCheckbox.checked && !currentPoVal) {
					markInvalid("poNumber", "poNumberError", "Please select PO number");
				}

				const qtyInput = document.getElementById("quantity");
				const qtyRaw = (qtyInput ? qtyInput.value : "").trim();
				const qtyNum = Number(qtyRaw);
				if (!qtyRaw || Number.isNaN(qtyNum) || qtyNum <= 0) {
					markInvalid("quantity", "quantityError", "Please enter valid quantity");
				}

				const reqSlipInput = document.getElementById("requisitionSlipNo");
				const reqSlipVal = (reqSlipInput ? reqSlipInput.value : "").trim();
				if (!reqSlipVal) {
					markInvalid("requisitionSlipNo", "requisitionSlipNoError", "Please enter requisition slip no");
				}

				const salesSelect = document.getElementById("salesId");
				const salesVal = (salesSelect ? salesSelect.value : "").trim();
				if (!salesVal) {
					markInvalid("salesId", "salesIdError", "Please select sales person");
				}

				const inchargeSelect = document.getElementById("inchargeId");
				const inchargeVal = (inchargeSelect ? inchargeSelect.value : "").trim();
				if (!inchargeVal) {
					markInvalid("inchargeId", "inchargeIdError", "Please select incharge");
				}

				const checkedProcesses = form ? form.querySelectorAll('input[name="selectedProcesses"]:checked') : [];
				if (!checkedProcesses || checkedProcesses.length === 0) {
					const procErr = document.getElementById("processError");
					if (procErr) {
						procErr.style.display = "block";
					}
					if (!firstInvalid) {
						firstInvalid = document.getElementById("processList");
					}
				}

				if (firstInvalid) {
					hideLoader();
					if (typeof firstInvalid.scrollIntoView === "function") {
						firstInvalid.scrollIntoView({ behavior: "smooth", block: "center" });
					}
					if (typeof firstInvalid.focus === "function") {
						try { firstInvalid.focus(); } catch (e) {}
					}
					return false;
				}

				return true;
			}

			window.saveJobDetails = function() {
				if (!form) return false;
				if (!validateFormFields()) {
					return false;
				}
				showLoader();
				if (typeof form.requestSubmit === "function") {
					form.requestSubmit();
				} else {
					form.submit();
				}
				return true;
			};

			if (form) {
				form.addEventListener("submit", function(event) {
					const activeEl = document.activeElement;
					if (activeEl && activeEl.id === "printSoNumber") {
						return;
					}
					if (!validateFormFields()) {
						event.preventDefault();
						event.stopPropagation();
					}
				});
			}

			window.loadPrintMIS = function() {
				const soNumberEl = document.getElementById("printSoNumber");
				const soNumber = (soNumberEl ? soNumberEl.value : "").trim();

				if (!soNumber) {
					alert("Please enter the SO Number of Print.");
					if (soNumberEl) soNumberEl.focus();
					return false;
				}

				showLoader();
				if (typeof form.requestSubmit === "function") {
					form.requestSubmit();
				} else {
					form.submit();
				}
				return true;
			};

			window.exitJobDetails = function() {
				window.history.back();
			};

			window.searchRequisition = function() {
				alert("Connect this button to your requisition slip search.");
			};

			if (typeof flatpickr !== "undefined") {
				const allPickers = [
					{ wrapperId: "entryDatePicker", inputId: "entryDate" },
					{ wrapperId: "approvalDatePicker", inputId: "approvalDate" },
					{ wrapperId: "expectedDeliveryPicker", inputId: "expectedDelivery-m" },
					{ wrapperId: "sampleApprovedPicker", inputId: "sampleApprovedDate-m" }
				];

				allPickers.forEach(function(picker) {
					const wrapper = document.getElementById(picker.wrapperId);
					const input = document.getElementById(picker.inputId);

					if (wrapper && input && !input.readOnly) {
						flatpickr(wrapper, {
							wrap: true,
							dateFormat: "d-M-Y",
							allowInput: true,
							clickOpens: false
						});
					}
				});
			}

			// Initial load: populate POs / balance / subcategories if already selected (e.g., Edit mode)
			document.addEventListener("DOMContentLoaded", function() {
				const initialClientId = clientSelect ? (clientSelect.value || "").trim() : "";
				const initialPo = poSelect ? String(poSelect.getAttribute("data-selected-po") || poSelect.value || "").trim() : "";
				if (initialClientId && initialClientId !== "ADD NEW") {
					loadPosByClient(initialClientId, initialPo);
				} else if (initialPo) {
					loadPoBalance(initialPo);
				}

				const initialCategoryId = categorySelect ? (categorySelect.value || "").trim() : "";
				const initialSubCatId = subCategorySelect ? String(subCategorySelect.getAttribute("data-selected-subcat") || "").trim() : "";
				if (initialCategoryId) {
					loadSubCategoriesByCategory(initialCategoryId, initialSubCatId);
				}
			});

			window.addEventListener("pageshow", hideLoader);
		})();
	</script>

	<!-- Client Selection Handler: Opens New Tab for + Add New Client -->
	<script>
		function handleClientSelection(selectElement) {
			const jobExternal = document.getElementById("jobExternal");
			const newClientInput = document.getElementById("newClientName");
			const contextPath = "${pageContext.request.contextPath}";

			if (selectElement.value === "ADD NEW") {
				const targetUrl = (jobExternal && jobExternal.checked)
					? contextPath + "/po-master"
					: contextPath + "/client-master";

				window.open(targetUrl, "_blank", "noopener,noreferrer");
				selectElement.value = "";

				if (newClientInput) {
					newClientInput.style.display = "none";
					newClientInput.value = "";
					newClientInput.removeAttribute("required");
				}
				return;
			}

			if (newClientInput) {
				newClientInput.style.display = "none";
				newClientInput.value = "";
				newClientInput.removeAttribute("required");
			}
		}

		document.addEventListener("DOMContentLoaded", function() {
			const jobExternal = document.getElementById("jobExternal");
			const jobInternal = document.getElementById("jobInternal");
			const clientSelect = document.getElementById("clientID");
			const newClientInput = document.getElementById("newClientName");

			function resetNewClientBox() {
				if (newClientInput) {
					newClientInput.style.display = "none";
					newClientInput.value = "";
					newClientInput.removeAttribute("required");
				}
				if (clientSelect && clientSelect.value === "ADD NEW") {
					clientSelect.value = "";
				}
			}

			if (jobExternal) jobExternal.addEventListener("change", resetNewClientBox);
			if (jobInternal) jobInternal.addEventListener("change", resetNewClientBox);
		});
	</script>

</body>
</html>