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

<title>Terminate PO</title>

<!-- SEO Optimization -->
<meta name="description" content="Terminate PO - Printography">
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

	<!-- Global Loader Overlay Element -->
	<div id="global-loader"
		style="display: none; position: fixed; top: 0; left: 0; width: 100%; height: 100%; background: rgba(255, 255, 255, 0.7); z-index: 9999; justify-content: center; align-items: center;">
		<div class="spinner-border text-primary" role="status"
			style="width: 3rem; height: 3rem;">
			<span class="visually-hidden">Loading...</span>
		</div>
	</div>

	<!-- Terminate PO Confirmation Modal (No / Yes) -->
	<div class="modal fade" id="terminateConfirmModal" tabindex="-1"
		aria-labelledby="terminateConfirmModalLabel" aria-hidden="true">
		<div class="modal-dialog modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="terminateConfirmModalLabel">
						<i class="bi bi-exclamation-triangle-fill text-danger me-2"></i>Confirm
						Terminate PO
					</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<p class="mb-0 fw-semibold">Are you sure you want to terminate
						this PO?</p>
				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-secondary"
						data-bs-dismiss="modal">No</button>
					<button type="button" class="btn btn-danger"
						id="confirmTerminateYesBtn">
						<i class="bi bi-x-circle me-1"></i>Yes
					</button>
				</div>
			</div>
		</div>
	</div>

	<div class="main-wrapper">

		<jsp:include page="/WEB-INF/views/pages/header.jsp" />

		<!-- Left-Aligned Page Header -->
		<div class="page-header">
			<div>
				<h1 class="page-title">Cancel / Terminate PO</h1>
			</div>
		</div>

		<form:form modelAttribute="command"
			action="${pageContext.request.contextPath}/terminate-po?mm=save-terminatePo"
			method="POST" id="terminatePoForm">

			<!-- Error / Success Messages container -->
			<!-- Error Message Alert -->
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

			<!-- Success Message Alert -->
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

			<!-- MAIN CARD WRAPPER -->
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
											onchange="loadPoNumbersByClient(this.value); clearClientError();">
											<option value="">Select Client</option>
											<c:forEach items="${clientList}" var="client">
												<c:if
													test="${client.clientName ne 'ADD NEW' and client.clientName ne '+ Add New Client'}">
													<c:set var="displayName" value="${client.clientName}" />
													<c:if test="${fn:length(client.clientName) gt 30}">
														<c:set var="displayName"
															value="${fn:substring(client.clientName, 0, 27)}..." />
													</c:if>
													<option value="${client.clientMasterAutoId}">
														<c:out value="${displayName}" />
													</option>
												</c:if>
											</c:forEach>
										</select>
										<div id="clientErrorMsg" class="text-danger small mt-1"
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
											onchange="clearPoError();">
											<option value="">Select PO No</option>
										</select>
										<div id="poErrorMsg" class="text-danger small mt-1"
											style="display: none;">Please select PO number</div>
									</div>
								</div>
							</div>

							<!-- Termination Reason Field -->
							<div class="col-12">
								<div class="row align-items-start">
									<div class="col-12 col-md-3 text-md-start pt-1">
										<label for="terminationReason"
											class="form-label fw-bold text-secondary mb-0">
											Termination Reason <span class="text-danger">*</span>
										</label>
									</div>
									<div class="col-12 col-md-7">
										<form:textarea path="terminationReason" id="terminationReason"
											rows="3" cssClass="form-control"
											placeholder="Enter reason for terminating PO..."
											oninput="clearReasonError();" />
										<div id="reasonErrorMsg" class="text-danger small mt-1"
											style="display: none;">Please enter termination reason
										</div>
									</div>
								</div>
							</div>
						</div>
					</fieldset>

					<!-- FOOTER SECTION: Action buttons -->
					<div
						class="d-flex flex-column flex-md-row justify-content-between align-items-start align-items-md-center gap-3 pt-4 border-top">
						<div class="text-muted small fw-medium">Please verify PO
							details carefully before termination.</div>

						<div class="d-flex gap-2 ms-md-auto">
							<button type="button" class="btn btn-outline-secondary px-4 py-2"
								onclick="exportTerminatePo()">
								<i class="bi bi-download me-1"></i>Export
							</button>
							<button type="button" class="btn btn-danger px-4 py-2"
								id="terminateBtn" onclick="submitTerminateForm()">
								<i class="bi bi-x-circle me-1"></i>Terminate PO
							</button>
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

	    const CONTEXT_PATH = "${pageContext.request.contextPath}";
	    const form = document.getElementById("terminatePoForm");
	    const loader = document.getElementById("global-loader");
	    const modalEl = document.getElementById("terminateConfirmModal");
	    const confirmYesBtn = document.getElementById("confirmTerminateYesBtn");

	    function showLoader() {
	        if (loader) loader.style.display = "flex";
	    }

	    function hideLoader() {
	        if (loader) loader.style.display = "none";
	    }

	    window.clearClientError = function() {
	        const clientSelect = document.getElementById("extClientID");
	        const clientError = document.getElementById("clientErrorMsg");
	        if (clientSelect) clientSelect.classList.remove("is-invalid");
	        if (clientError) clientError.style.display = "none";
	    };

	    window.clearPoError = function() {
	        const poSelect = document.getElementById("extPoNo");
	        const poError = document.getElementById("poErrorMsg");
	        if (poSelect) poSelect.classList.remove("is-invalid");
	        if (poError) poError.style.display = "none";
	    };

	    window.clearReasonError = function() {
	        const reasonTextarea = document.getElementById("terminationReason");
	        const reasonError = document.getElementById("reasonErrorMsg");
	        if (reasonTextarea) reasonTextarea.classList.remove("is-invalid");
	        if (reasonError) reasonError.style.display = "none";
	    };

	    function openConfirmModal() {
	        if (modalEl && window.bootstrap && bootstrap.Modal) {
	            bootstrap.Modal.getOrCreateInstance(modalEl).show();
	        } else if (confirm("Are you sure you want to terminate this PO?")) {
	            executeFormSubmit();
	        }
	    }

	    function executeFormSubmit() {
	        if (!form) return;
	        if (modalEl && window.bootstrap && bootstrap.Modal) {
	            const instance = bootstrap.Modal.getInstance(modalEl);
	            if (instance) instance.hide();
	        }
	        showLoader();
	        if (typeof form.requestSubmit === "function") {
	            form.requestSubmit();
	        } else {
	            form.submit();
	        }
	    }

	    if (confirmYesBtn) {
	        confirmYesBtn.addEventListener("click", function() {
	            executeFormSubmit();
	        });
	    }

	    window.submitTerminateForm = function() {
	        const clientSelect = document.getElementById("extClientID");
	        const poSelect = document.getElementById("extPoNo");
	        const reasonTextarea = document.getElementById("terminationReason");

	        const clientError = document.getElementById("clientErrorMsg");
	        const poError = document.getElementById("poErrorMsg");
	        const reasonError = document.getElementById("reasonErrorMsg");

	        let isValid = true;

	        if (!clientSelect.value) {
	            clientSelect.classList.add("is-invalid");
	            if (clientError) clientError.style.display = "block";
	            isValid = false;
	        } else {
	            clientSelect.classList.remove("is-invalid");
	            if (clientError) clientError.style.display = "none";
	        }

	        if (!poSelect.value) {
	            poSelect.classList.add("is-invalid");
	            if (poError) {
	                poError.textContent = "Please select PO number";
	                poError.style.display = "block";
	            }
	            isValid = false;
	        } else {
	            poSelect.classList.remove("is-invalid");
	            if (poError) poError.style.display = "none";
	        }

	        if (!reasonTextarea.value || reasonTextarea.value.trim() === "") {
	            reasonTextarea.classList.add("is-invalid");
	            if (reasonError) reasonError.style.display = "block";
	            isValid = false;
	        } else {
	            reasonTextarea.classList.remove("is-invalid");
	            if (reasonError) reasonError.style.display = "none";
	        }

	        if (!isValid) {
	            return;
	        }

	        if (form && typeof form.reportValidity === "function" && !form.reportValidity()) {
	            return;
	        }

	        openConfirmModal();
	    };

	    window.exportTerminatePo = function() {
	        alert("Export functionality triggered.");
	    };

	    window.loadPoNumbersByClient = function(clientId) {
	        const poSelect = document.getElementById("extPoNo");
	        if (!poSelect) return;

	        poSelect.innerHTML = '<option value="">Select PO No</option>';
	        if (!clientId) {
	            return;
	        }

	        fetch(CONTEXT_PATH + "/terminate-po/get-active-pos-by-client?clientID=" + encodeURIComponent(clientId))
	            .then(function(response) {
	                if (!response.ok) {
	                    throw new Error("HTTP " + response.status);
	                }
	                return response.json();
	            })
	            .then(function(data) {
	                poSelect.innerHTML = '<option value="">Select PO No</option>';
	                if (!Array.isArray(data)) return;
	                data.forEach(function(poNo) {
	                    if (!poNo) return;
	                    const opt = document.createElement("option");
	                    opt.value = poNo;
	                    opt.textContent = poNo;
	                    poSelect.appendChild(opt);
	                });
	            })
	            .catch(function(err) {
	                console.error("Error fetching active PO numbers:", err);
	            });
	    };

	    window.addEventListener("pageshow", hideLoader);
	})();
	</script>

</body>
</html>