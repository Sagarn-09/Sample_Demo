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
<title>Hold Reason</title>

<link rel="icon" type="image/png"
	href="${pageContext.request.contextPath}/assets/images/fevicon.png">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/libs/bootstrap/css/bootstrap.min.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/libs/bootstrap-icons/bootstrap-icons.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/main.css">
</head>

<body>

	<div id="global-loader"
		style="display: none; position: fixed; inset: 0; background: rgba(255, 255, 255, 0.75); z-index: 9999; justify-content: center; align-items: center;">
		<div class="spinner-border text-primary" role="status"
			style="width: 3rem; height: 3rem;">
			<span class="visually-hidden">Loading...</span>
		</div>
	</div>

	<div class="main-wrapper">

		<jsp:include page="/WEB-INF/views/pages/header.jsp" />

		<div class="page-header">
			<div>
				<h1 class="page-title">Hold Reason</h1>
			</div>
		</div>

		<form:form modelAttribute="command"
			action="${pageContext.request.contextPath}/job-holdReason"
			method="POST" id="holdReasonForm" novalidate="novalidate">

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

						<div class="card shadow-sm mb-4">
				<div class="card-body p-0">
					<fieldset class="po-fieldset mb-4">
						<div class="row g-4 align-items-center">

					<!-- 1. User Name (Read-only) -->
					<div class="col-12">
						<div class="row align-items-center">
							<div class="col-12 col-md-3 text-md-start">
								<label for="userName" class="form-label fw-bold text-secondary mb-0">
									User Name </label>
							</div>
							<div class="col-12 col-md-7">
								<input type="text" class="form-control bg-light" id="userName"
									name="userName" readonly="readonly"
									value="<c:out value='${userName}'/>" />
							</div>
						</div>
					</div>

					<!-- 2. Job Id (Read-only) -->
					<div class="col-12">
						<div class="row align-items-center">
							<div class="col-12 col-md-3 text-md-start">
								<label for="jobId" class="form-label fw-bold text-secondary mb-0"> Job
									Id </label>
							</div>
							<div class="col-12 col-md-7">
								<input type="text" class="form-control bg-light" id="jobId"
									name="jobId" readonly="readonly"
									value="<c:out value='${bean.jobId}'/>" />
							</div>
						</div>
					</div>

					<!-- 3. Job Category (Read-only) -->
					<div class="col-12">
						<div class="row align-items-center">
							<div class="col-12 col-md-3 text-md-start">
								<label for="jobCategory" class="form-label fw-bold text-secondary mb-0">
									Job Category </label>
							</div>
							<div class="col-12 col-md-7">
								<input type="text" class="form-control bg-light"
									id="jobCategory" name="jobCategory" readonly="readonly"
									value="<c:out value='${fn:trim(bean.jobCategory.jobCategoryName)}'/>" />
							</div>
						</div>
					</div>

					<!-- 4. Job Subcategory (Read-only) -->
					<div class="col-12">
						<div class="row align-items-center">
							<div class="col-12 col-md-3 text-md-start">
								<label for="jobSubcategory" class="form-label fw-bold text-secondary mb-0">
									Job Subcategory </label>
							</div>
							<div class="col-12 col-md-7">
								<input type="text" class="form-control bg-light"
									id="jobSubcategory" name="jobSubcategory" readonly="readonly"
									value="<c:out value='${fn:trim(bean.jobSubCategory.jobName)}'/>" />
							</div>
						</div>
					</div>

					<!-- 5. Quantity (Read-only) -->
					<div class="col-12">
						<div class="row align-items-center">
							<div class="col-12 col-md-3 text-md-start">
								<label for="quantity" class="form-label fw-bold text-secondary mb-0">
									Quantity </label>
							</div>
							<div class="col-12 col-md-7">
								<input type="text" class="form-control bg-light" id="quantity"
									name="quantity" readonly="readonly"
									value="<c:out value='${bean.quantity}'/>" />
							</div>
						</div>
					</div>

					<!-- 6. Hold Reason Dropdown (Editable) -->
					<div class="col-12">
						<div class="row align-items-center">
							<div class="col-12 col-md-3 text-md-start">
								<label for="holdReasonId" class="form-label fw-bold text-secondary mb-0">
									Hold Reason <span class="text-danger">*</span>
								</label>
							</div>
							<div class="col-12 col-md-7">
								<select class="form-select" id="holdReasonId"
									name="holdReasonId" onchange="clearFieldError('holdReason')">
									<option value="">Select Hold Reason</option>
									<c:forEach items="${holdReasonMasterList}" var="hr">
										<c:if test="${empty hr.isDeleted or not hr.isDeleted}">
											<c:set var="displayHr" value="${fn:trim(hr.holdReason)}" />
											<c:if test="${fn:length(displayHr) gt 45}">
												<c:set var="displayHr"
													value="${fn:substring(displayHr, 0, 42)}..." />
											</c:if>
											<option value="${hr.holdReasonAutoId}"
												title="<c:out value='${fn:trim(hr.holdReason)}'/>"
												<c:if test="${selectedHoldReasonId eq hr.holdReasonAutoId or fn:trim(bean.holdReason) eq fn:trim(hr.holdReason)}">selected="selected"</c:if>>
												<c:out value="${displayHr}" />
											</option>
										</c:if>
									</c:forEach>
								</select>
								<div id="holdReasonError" class="text-danger small mt-1"
									style="display: none;">Please select hold reason</div>
							</div>
						</div>
					</div>

					<!-- 7. Reason (Editable) -->
					<div class="col-12">
						<div class="row align-items-center">
							<div class="col-12 col-md-3 text-md-start">
								<label for="reason" class="form-label fw-bold text-secondary mb-0">
									Reason <span class="text-danger">*</span>
								</label>
							</div>
							<div class="col-12 col-md-7">
								<textarea class="form-control" id="reason" name="reason"
									rows="3" maxlength="500" placeholder="Enter reason..."
									oninput="clearFieldError('reason')"><c:out
										value='${enteredReason}' /></textarea>
								<div id="reasonError" class="text-danger small mt-1"
									style="display: none;">Please enter reason</div>
							</div>
						</div>
					</div>
						</div></fieldset>

					<!-- Buttons: Hold & Exit -->
					<div class="d-flex gap-2 justify-content-end pt-3 border-top">
						<button type="button" class="btn-custom btn-custom-primary px-4"
							onclick="submitHoldForm()">
							<i class="bi bi-pause-circle me-1"></i> Hold
						</button>
						<button type="button" class="btn-custom btn-custom-secondary px-4"
							onclick="exitHoldForm()">
							<i class="bi bi-box-arrow-left me-1"></i> Exit
						</button>
					</div>
				

				</div>
			</div>

		</form:form>

		<jsp:include page="/WEB-INF/views/pages/footer.jsp" />

	</div>

	<script
		src="${pageContext.request.contextPath}/assets/libs/bootstrap/js/bootstrap.bundle.min.js"></script>
	<script>
		(function() {
			"use strict";

			const form = document.getElementById("holdReasonForm");
			const loader = document.getElementById("global-loader");

			function showLoader() {
				if (loader)
					loader.style.display = "flex";
			}

			function hideLoader() {
				if (loader)
					loader.style.display = "none";
			}

			window.clearFieldError = function(fieldId) {
				const err = document.getElementById(fieldId + "Error");
				if (err)
					err.style.display = "none";
			};

			window.submitHoldForm = function() {
				let isValid = true;
				let firstInvalid = null;

				[ "holdReason", "reason" ].forEach(clearFieldError);

				const holdReasonEl = document.getElementById("holdReasonId");
				if (!holdReasonEl || !holdReasonEl.value
						|| !holdReasonEl.value.trim()) {
					const errEl = document.getElementById("holdReasonError");
					if (errEl)
						errEl.style.display = "block";
					isValid = false;
					if (!firstInvalid)
						firstInvalid = holdReasonEl;
				}

				const reasonEl = document.getElementById("reason");
				if (!reasonEl || !reasonEl.value || !reasonEl.value.trim()) {
					const errEl = document.getElementById("reasonError");
					if (errEl)
						errEl.style.display = "block";
					isValid = false;
					if (!firstInvalid)
						firstInvalid = reasonEl;
				}

				if (!isValid) {
					if (firstInvalid
							&& typeof firstInvalid.focus === "function") {
						firstInvalid.focus();
					}
					return;
				}

				showLoader();
				form.submit();
			};

			window.exitHoldForm = function() {
				showLoader();
				window.location.href = "${pageContext.request.contextPath}/home?mm=home";
			};

			window.addEventListener("pageshow", hideLoader);
		})();
	</script>

</body>
</html>