<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<c:url var="backToListUrl" value="/job-DigitalMaster">
	<c:if test="${not empty capacityMaster.processName}">
		<c:param name="processName" value="${capacityMaster.processName}" />
	</c:if>
</c:url>
<c:url var="saveModifyUrl" value="/digital-master-modify" />

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Update Capacity Master</title>

<meta name="description"
	content="Modify Capacity Master - Printography">
<meta name="author" content="Printography">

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
		style="display: none; position: fixed; top: 0; left: 0; width: 100%; height: 100%; background: rgba(255, 255, 255, 0.7); z-index: 9999; justify-content: center; align-items: center;">
		<div class="spinner-border text-primary" role="status"
			style="width: 3rem; height: 3rem;">
			<span class="visually-hidden">Loading...</span>
		</div>
	</div>

	<div class="main-wrapper">

		<jsp:include page="/WEB-INF/views/pages/header.jsp" />

		<div class="page-header mb-3">
			<div class="mt-4">
				<h1 class="h3 fw-bold text-dark mb-0">Update Capacity Master</h1>
			</div>
		</div>

		<form id="modifyCapacityMasterForm"
			action="<c:out value='${saveModifyUrl}'/>" method="POST"
			autocomplete="off">
			<input type="hidden" name="id"
				value="<c:out value='${capacityMaster.capacityMasterAutoId}'/>" />
			<input type="hidden" name="capacityMasterAutoId"
				value="<c:out value='${capacityMaster.capacityMasterAutoId}'/>" />

			<div class="mx-auto px-3" style="max-width: 1050px;">
				<c:if test="${not empty errorMessage}">
					<div
						class="alert alert-danger alert-dismissible fade show shadow-sm mb-4"
						role="alert">
						<div class="d-flex align-items-center gap-2">
							<i class="bi bi-exclamation-triangle-fill fs-5"></i>
							<div>
								<strong>Error:</strong>
								<c:out value="${errorMessage}" />
							</div>
						</div>
						<button type="button" class="btn-close" data-bs-dismiss="alert"
							aria-label="Close"></button>
					</div>
				</c:if>

				<c:if test="${not empty successMessage}">
					<div
						class="alert alert-success alert-dismissible fade show shadow-sm mb-4"
						role="alert">
						<div class="d-flex align-items-center gap-2">
							<i class="bi bi-check-circle-fill fs-5"></i>
							<div>
								<strong>Success:</strong>
								<c:out value="${successMessage}" />
							</div>
						</div>
						<button type="button" class="btn-close" data-bs-dismiss="alert"
							aria-label="Close"></button>
					</div>
				</c:if>
			</div>

			<div class="card border shadow-sm p-5 mb-4 mx-auto"
				style="max-width: 1050px;">

				<div class="w-100">

					<fieldset class="po-fieldset mb-4">

						<div class="row g-4 align-items-center">

							<!-- 1. Type (Process Name) Field -->
							<div class="col-12">
								<div class="row align-items-center">
									<div class="col-12 col-md-3 text-md-start">
										<label for="modifyTypeName"
											class="form-label fw-bold text-secondary mb-0">Type</label>
									</div>
									<div class="col-12 col-md-7">
										<input type="text" id="modifyTypeName" name="processName"
											value="<c:out value='${capacityMaster.processName}'/>"
											readonly="readonly" class="form-control py-2 bg-light" />
									</div>
								</div>
							</div>

							<!-- 2. From Date Field -->
							<div class="col-12">
								<div class="row align-items-center">
									<div class="col-12 col-md-3 text-md-start">
										<label for="modifyFromDate"
											class="form-label fw-bold text-secondary mb-0">From
											Date</label>
									</div>
									<div class="col-12 col-md-7">
										<c:if
											test="${empty fromDateIso and not empty capacityMaster.fromDate}">
											<fmt:formatDate var="fromDateIso"
												value="${capacityMaster.fromDate}" pattern="yyyy-MM-dd" />
										</c:if>
										<input type="date" id="modifyFromDate" name="fromDate"
											value="<c:out value='${fromDateIso}'/>"
											class="form-control py-2" />
										<div id="fromDateError" class="text-danger small mt-1"
											style="display: none;">Please select from date</div>
									</div>
								</div>
							</div>

							<!-- 3. To Date Field -->
							<div class="col-12">
								<div class="row align-items-center">
									<div class="col-12 col-md-3 text-md-start">
										<label for="modifyToDate"
											class="form-label fw-bold text-secondary mb-0">To
											Date</label>
									</div>
									<div class="col-12 col-md-7">
										<c:if
											test="${empty toDateIso and not empty capacityMaster.toDate}">
											<fmt:formatDate var="toDateIso"
												value="${capacityMaster.toDate}" pattern="yyyy-MM-dd" />
										</c:if>
										<input type="date" id="modifyToDate" name="toDate"
											value="<c:out value='${toDateIso}'/>"
											class="form-control py-2" />
										<div id="toDateError" class="text-danger small mt-1"
											style="display: none;">Please select valid to date</div>
									</div>
								</div>
							</div>

							<!-- 4. Total Capacity Field -->
							<div class="col-12">
								<div class="row align-items-center">
									<div class="col-12 col-md-3 text-md-start">
										<label for="modifyTotalCapacity"
											class="form-label fw-bold text-secondary mb-0">Total
											Capacity</label>
									</div>
									<div class="col-12 col-md-7">
										<input type="text" id="modifyTotalCapacity"
											name="totalCapacity"
											value="<c:out value='${capacityMaster.totalCapacity}'/>"
											class="form-control py-2" />
										<div id="totalCapacityError" class="text-danger small mt-1"
											style="display: none;">Please enter total capacity</div>
									</div>
								</div>
							</div>

							<!-- 5. Routine Capacity Field -->
							<div class="col-12">
								<div class="row align-items-center">
									<div class="col-12 col-md-3 text-md-start">
										<label for="modifyRoutineCapacity"
											class="form-label fw-bold text-secondary mb-0">Routine
											Capacity</label>
									</div>
									<div class="col-12 col-md-7">
										<input type="text" id="modifyRoutineCapacity"
											name="routineCapacity"
											value="<c:out value='${capacityMaster.routineCapacity}'/>"
											class="form-control py-2" />
										<div id="routineCapacityError" class="text-danger small mt-1"
											style="display: none;">Please enter routine capacity</div>
									</div>
								</div>
							</div>

						</div>
					</fieldset>

					<!-- Centered Action Buttons -->
					<div
						class="d-flex justify-content-center align-items-center gap-3 pt-4 border-top">
						<button type="button" class="btn btn-outline-secondary px-4 py-2"
							id="exitModifyBtn" onclick="exitModifyPage()">Exit</button>
						<button type="button" class="btn btn-primary px-4 py-2"
							id="saveModifyBtn" onclick="submitModifyForm()">Modify</button>
					</div>

				</div>

			</div>

		</form>

		<jsp:include page="/WEB-INF/views/pages/footer.jsp" />

	</div>

	<script
		src="${pageContext.request.contextPath}/assets/libs/bootstrap/js/bootstrap.bundle.min.js"></script>

	<script>
		(function() {
			"use strict";

			const form = document.getElementById("modifyCapacityMasterForm");
			const loader = document.getElementById("global-loader");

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

			function clearErrors() {
				const errorDivs = document
						.querySelectorAll(".text-danger.small");
				errorDivs.forEach(function(div) {
					div.style.display = "none";
				});

				const inputs = form.querySelectorAll(".form-control");
				inputs.forEach(function(input) {
					input.classList.remove("is-invalid");
				});
			}

			window.submitModifyForm = function() {
				clearErrors();

				const fromDateInput = document.getElementById("modifyFromDate");
				const toDateInput = document.getElementById("modifyToDate");
				const totalCapInput = document
						.getElementById("modifyTotalCapacity");
				const routineCapInput = document
						.getElementById("modifyRoutineCapacity");

				const fromDate = fromDateInput.value.trim();
				const toDate = toDateInput.value.trim();
				const totalCap = totalCapInput.value.trim();
				const routineCap = routineCapInput.value.trim();

				let isValid = true;
				let firstErrorField = null;

				if (!fromDate) {
					document.getElementById("fromDateError").style.display = "block";
					fromDateInput.classList.add("is-invalid");
					firstErrorField = firstErrorField || fromDateInput;
					isValid = false;
				}

				if (!toDate) {
					document.getElementById("toDateError").textContent = "Please select to date";
					document.getElementById("toDateError").style.display = "block";
					toDateInput.classList.add("is-invalid");
					firstErrorField = firstErrorField || toDateInput;
					isValid = false;
				} else if (fromDate && toDate < fromDate) {
					document.getElementById("toDateError").textContent = "To Date cannot be earlier than From Date";
					document.getElementById("toDateError").style.display = "block";
					toDateInput.classList.add("is-invalid");
					firstErrorField = firstErrorField || toDateInput;
					isValid = false;
				}

				if (!totalCap) {
					document.getElementById("totalCapacityError").style.display = "block";
					totalCapInput.classList.add("is-invalid");
					firstErrorField = firstErrorField || totalCapInput;
					isValid = false;
				}

				if (!routineCap) {
					document.getElementById("routineCapacityError").style.display = "block";
					routineCapInput.classList.add("is-invalid");
					firstErrorField = firstErrorField || routineCapInput;
					isValid = false;
				}

				if (!isValid) {
					if (firstErrorField) {
						firstErrorField.focus();
					}
					return;
				}

				showLoader();
				form.requestSubmit();
			};

			window.exitModifyPage = function() {
				showLoader();
				window.location.href = "<c:out value='${backToListUrl}'/>";
			};

			window.addEventListener("pageshow", hideLoader);
		})();
	</script>

</body>
</html>