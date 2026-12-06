<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>PO / Tender Document Upload</title>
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

	<!-- Global Loader Overlay Element -->
	<div id="global-loader"
		style="display: none; position: fixed; top: 0; left: 0; width: 100%; height: 100%; background: rgba(255, 255, 255, 0.7); z-index: 9999; justify-content: center; align-items: center;">
		<div class="spinner-border text-primary" role="status"
			style="width: 3rem; height: 3rem;">
			<span class="visually-hidden">Loading...</span>
		</div>
	</div>

	<div class="main-wrapper">
		<jsp:include page="/WEB-INF/views/pages/header.jsp" />
		<!-- Left-Aligned Page Header -->
		<div class="page-header">
			<div>
				<h1 class="page-title">PO Search / Edit</h1>
			</div>
		</div>

		<form:form modelAttribute="command"
			action="${pageContext.request.contextPath}/po-edit" method="POST"
			enctype="multipart/form-data" id="poTenderUploadForm">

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
						<button type="button" class="btn-close"
							onclick="this.parentElement.remove();"></button>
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
						<button type="button" class="btn-close"
							onclick="this.parentElement.remove();"></button>
					</div>
				</c:if>

					<div class="card shadow-sm mb-4">
				<div class="card-body p-0">
				
					<fieldset class="po-fieldset mb-4">
						<div class="row g-4 align-items-center">

							<!-- Client Field -->
							<div class="col-12">
								<div class="row align-items-center">
									<div class="col-12 col-md-3 text-md-start">
										<label for="extClientID"
											class="form-label fw-bold text-secondary mb-0">
											Client <span class="text-danger">*</span>
										</label>
									</div>
									<div class="col-12 col-md-7">
										<select class="form-select py-2" id="extClientID"
											name="extClientID"
											onchange="clearError('clientError'); loadPoNumbersByClient(this.value)">
											<option value="">Select Client</option>
											<c:forEach items="${clientList}" var="client">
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
										<div id="clientError" class="text-danger small mt-1"
											style="display: none;">Please select client</div>
									</div>
								</div>
							</div>

							<!-- PO Number Field -->
							<div class="col-12">
								<div class="row align-items-center">
									<div class="col-12 col-md-3 text-md-start">
										<label for="extPoNo"
											class="form-label fw-bold text-secondary mb-0"> PO
											Number <span class="text-danger">*</span>
										</label>
									</div>
									<div class="col-12 col-md-7">
										<select class="form-select py-2" id="extPoNo" name="extPoNo"
											onchange="clearError('poError')">
											<option value="">Select PO No</option>
										</select>
										<div id="poError" class="text-danger small mt-1"
											style="display: none;">Please select PO number</div>
									</div>
								</div>
							</div>

							<!-- Appr. Design Field -->
							<div class="col-12">
								<div class="row align-items-center">
									<div class="col-12 col-md-3 text-md-start">
										<label for="apprDesignFile"
											class="form-label fw-bold text-secondary mb-0"> Appr.
											Design <span class="text-danger">*</span>
										</label>
									</div>
									<div class="col-12 col-md-7">
										<div class="input-group">
											<input type="text" id="apprDesignFileName"
												class="form-control py-2" placeholder="No file chosen"
												readonly /> <label
												class="btn btn-outline-secondary px-3 mb-0 d-flex align-items-center"
												style="cursor: pointer;"> Browse <input type="file"
												id="apprDesignFile" name="apprDesignFile" class="d-none"
												onchange="clearError('apprDesignError'); updateFileName(this, 'apprDesignFileName')" />
											</label>
										</div>
										<div id="apprDesignError" class="text-danger small mt-1"
											style="display: none;">Please choose Appr. Design file</div>
									</div>
								</div>
							</div>

							<!-- PO / Tender Doc Field (Optional) -->
							<div class="col-12">
								<div class="row align-items-center">
									<div class="col-12 col-md-3 text-md-start">
										<label for="poTenderDocFile"
											class="form-label fw-bold text-secondary mb-0">PO /
											Tender Doc</label>
									</div>
									<div class="col-12 col-md-7">
										<div class="input-group">
											<input type="text" id="poTenderDocFileName"
												class="form-control py-2" placeholder="No file chosen"
												readonly /> <label
												class="btn btn-outline-secondary px-3 mb-0 d-flex align-items-center"
												style="cursor: pointer;"> Browse <input type="file"
												id="poTenderDocFile" name="poTenderDocFile" class="d-none"
												onchange="updateFileName(this, 'poTenderDocFileName')" />
											</label>
										</div>
									</div>
								</div>
							</div>

						</div>
					</fieldset>

					<div
						class="d-flex flex-column flex-md-row justify-content-between align-items-start align-items-md-center gap-3 pt-4 border-top">
						<div class="text-danger small fw-bold">Please note only PO
							and design approval pending jobs/ POs shown here to upload files</div>
						<div class="d-flex gap-2 ms-md-auto">
							<button type="button" class="btn btn-outline-secondary px-4 py-2"
								onclick="resetForm()">Cancel</button>
							<button type="button" class="btn btn-primary px-4 py-2"
								id="saveBtn" onclick="submitUploadForm()">Save</button>
						</div>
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

			const form = document.getElementById("poTenderUploadForm");
			const loader = document.getElementById("global-loader");

			function showLoader() {
				if (loader) loader.style.display = "flex";
			}

			function hideLoader() {
				if (loader) loader.style.display = "none";
			}

			window.clearError = function(errorId) {
				const errorDiv = document.getElementById(errorId);
				if (errorDiv) {
					errorDiv.style.display = "none";
				}
			};

			window.submitUploadForm = function() {
				let isValid = true;
				let firstInvalidField = null;

				// Clear previous errors first
				clearError("clientError");
				clearError("poError");
				clearError("apprDesignError");

				// 1. Client selection validation
				const clientSelect = document.getElementById("extClientID");
				if (clientSelect && !clientSelect.value) {
					document.getElementById("clientError").style.display = "block";
					isValid = false;
					if (!firstInvalidField) firstInvalidField = clientSelect;
				}

				// 2. PO Number selection validation
				const poSelect = document.getElementById("extPoNo");
				if (poSelect && !poSelect.value) {
					document.getElementById("poError").style.display = "block";
					isValid = false;
					if (!firstInvalidField) firstInvalidField = poSelect;
				}

				// 3. Appr. Design file validation
				const apprDesignFile = document.getElementById("apprDesignFile");
				if (apprDesignFile && (!apprDesignFile.files || apprDesignFile.files.length === 0)) {
					document.getElementById("apprDesignError").style.display = "block";
					isValid = false;
					if (!firstInvalidField) firstInvalidField = apprDesignFile;
				}

				if (!isValid) {
					if (firstInvalidField && typeof firstInvalidField.focus === "function") {
						firstInvalidField.focus();
					}
					return;
				}

				showLoader();
				form.requestSubmit();
			};

			window.resetForm = function() {
				if (form) {
					form.reset();
					clearError("clientError");
					clearError("poError");
					clearError("apprDesignError");
					document.getElementById("apprDesignFileName").value = "";
					document.getElementById("poTenderDocFileName").value = "";
					const poSelect = document.getElementById("extPoNo");
					if (poSelect) {
						poSelect.innerHTML = '<option value="">Select PO No</option>';
					}
				}
			};

			window.updateFileName = function(input, targetId) {
				const targetInput = document.getElementById(targetId);
				if (input.files && input.files[0]) {
					targetInput.value = input.files[0].name;
				} else {
					targetInput.value = "";
				}
			};

			window.loadPoNumbersByClient = function(clientId) {
				const poSelect = document.getElementById("extPoNo");
				if (!poSelect) return;

				if (!clientId) {
					poSelect.innerHTML = '<option value="">Select PO No</option>';
					return;
				}

				fetch('${pageContext.request.contextPath}/po-master/get-pos-by-client?clientID=' + encodeURIComponent(clientId))
					.then(response => response.json())
					.then(data => {
						poSelect.innerHTML = '<option value="">Select PO No</option>';
						data.forEach(poNo => {
							const opt = document.createElement('option');
							opt.value = poNo;
							opt.textContent = poNo;
							poSelect.appendChild(opt);
						});
					})
					.catch(err => console.error("Error fetching PO numbers:", err));
			};

			window.addEventListener("pageshow", hideLoader);
		})();
	</script>
</body>
</html>