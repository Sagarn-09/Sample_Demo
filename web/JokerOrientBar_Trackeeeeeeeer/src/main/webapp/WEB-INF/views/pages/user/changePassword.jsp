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

<title>Change Password - Printography</title>

<!-- SEO Optimization -->
<meta name="description" content="Change Password - Printography">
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

	<!-- Change Password Confirmation Modal (No / Yes) -->
	<div class="modal fade" id="changePasswordConfirmModal" tabindex="-1"
		aria-labelledby="changePasswordConfirmModalLabel" aria-hidden="true">
		<div class="modal-dialog modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="changePasswordConfirmModalLabel">
						<i class="bi bi-shield-lock-fill text-primary me-2"></i>Confirm
						Change Password
					</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<p class="mb-0 fw-semibold">Are you sure? You want to change
						password?</p>
				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-secondary"
						data-bs-dismiss="modal">No</button>
					<button type="button" class="btn btn-primary"
						id="confirmChangePasswordYesBtn">Yes</button>
				</div>
			</div>
		</div>
	</div>

	<div class="main-wrapper">

		<jsp:include page="/WEB-INF/views/pages/header.jsp" />

		<!-- Left-Aligned Page Header -->
		<div class="page-header">
			<div>
				<h1 class="page-title">Change Password</h1>
			</div>
		</div>

		<form:form modelAttribute="command"
			action="${pageContext.request.contextPath}/change-password?mm=save-password"
			method="POST" id="changePasswordForm" autocomplete="off">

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
					<button type="button" class="btn-close" data-bs-dismiss="alert"
						aria-label="Close"></button>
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
					<button type="button" class="btn-close" data-bs-dismiss="alert"
						aria-label="Close"></button>
				</div>
			</c:if>

			<!-- MAIN CARD WRAPPER -->
			<div class="card shadow-sm mb-4">
				<div class="card-body p-0">
					<fieldset class="po-fieldset mb-4">
						<div class="row g-4 align-items-center">
							
							<!-- 1. User Name Field -->
							<div class="col-12">
								<div class="row align-items-center">
									<div class="col-12 col-md-3 text-md-start">
										<label for="userName"
											class="form-label fw-bold text-secondary mb-0">User
											Name</label>
									</div>
									<div class="col-12 col-md-7">
										<form:input path="userName" cssClass="form-control py-2"
											id="userName" placeholder="Enter User Name"
											autocomplete="username" />
										<div id="userNameError" class="text-danger small mt-1"
											style="display: none;">Please enter user name</div>
									</div>
								</div>
							</div>

							<!-- 2. Current Password Field -->
							<div class="col-12">
								<div class="row align-items-center">
									<div class="col-12 col-md-3 text-md-start">
										<label for="currentPassword"
											class="form-label fw-bold text-secondary mb-0">Current
											Password</label>
									</div>
									<div class="col-12 col-md-7">
										<div class="input-group">
											<input type="password" class="form-control py-2"
												id="currentPassword" name="currentPassword" value=""
												placeholder="Enter current password"
												autocomplete="current-password" />
											<button class="btn btn-outline-secondary" type="button"
												onclick="togglePasswordVisibility('currentPassword', this)"
												tabindex="-1">
												<i class="bi bi-eye"></i>
											</button>
										</div>
										<div id="currentPasswordError" class="text-danger small mt-1"
											style="display: none;">Please enter current password</div>
									</div>
								</div>
							</div>

							<!-- 3. New Password Field -->
							<div class="col-12">
								<div class="row align-items-center">
									<div class="col-12 col-md-3 text-md-start">
										<label for="password"
											class="form-label fw-bold text-secondary mb-0">New
											Password</label>
									</div>
									<div class="col-12 col-md-7">
										<div class="input-group">
											<form:password path="password" cssClass="form-control py-2"
												id="password" placeholder="Enter new password"
												autocomplete="new-password" showPassword="false" />
											<button class="btn btn-outline-secondary" type="button"
												onclick="togglePasswordVisibility('password', this)"
												tabindex="-1">
												<i class="bi bi-eye"></i>
											</button>
										</div>
										<div id="passwordError" class="text-danger small mt-1"
											style="display: none;">Please enter new password</div>
									</div>
								</div>
							</div>

							<!-- 4. Re-Enter Password Field -->
							<div class="col-12">
								<div class="row align-items-center">
									<div class="col-12 col-md-3 text-md-start">
										<label for="confirmPassword"
											class="form-label fw-bold text-secondary mb-0">Re-Enter
											Password</label>
									</div>
									<div class="col-12 col-md-7">
										<div class="input-group">
											<input type="password" class="form-control py-2"
												id="confirmPassword" name="confirmPassword" value=""
												placeholder="Re-enter new password"
												autocomplete="new-password" />
											<button class="btn btn-outline-secondary" type="button"
												onclick="togglePasswordVisibility('confirmPassword', this)"
												tabindex="-1">
												<i class="bi bi-eye"></i>
											</button>
										</div>
										<div id="confirmPasswordError" class="text-danger small mt-1"
											style="display: none;">Please re-enter password</div>
									</div>
								</div>
							</div>

						</div>
					</fieldset>

					<!-- FOOTER SECTION: Action buttons -->
					<div
						class="d-flex flex-column flex-md-row justify-content-between align-items-start align-items-md-center gap-3 pt-4 border-top">

						<div class="text-muted small">
							<i class="bi bi-shield-lock me-1"></i> Ensure your new password
							is secure and private.
						</div>

						<!-- Action Buttons -->
						<div class="d-flex gap-2 ms-md-auto">
							<button type="button" class="btn btn-outline-secondary px-4 py-2"
								onclick="resetForm()">Cancel</button>
							<button type="button" class="btn btn-primary px-4 py-2"
								id="saveBtn" onclick="submitPasswordForm()">Ok</button>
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

			const form = document.getElementById("changePasswordForm");
			const loader = document.getElementById("global-loader");
			const modalEl = document.getElementById("changePasswordConfirmModal");
			const confirmYesBtn = document.getElementById("confirmChangePasswordYesBtn");

			function showLoader() {
				if (loader)
					loader.style.display = "flex";
			}

			function hideLoader() {
				if (loader)
					loader.style.display = "none";
			}

			function clearErrors() {
				const errorDivs = document.querySelectorAll(".text-danger.small");
				errorDivs.forEach(div => div.style.display = "none");

				const inputs = form.querySelectorAll(".form-control");
				inputs.forEach(input => input.classList.remove("is-invalid"));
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

			function openConfirmModal() {
				if (modalEl && window.bootstrap && bootstrap.Modal) {
					bootstrap.Modal.getOrCreateInstance(modalEl).show();
				} else if (confirm("Are you sure? You want to change password?")) {
					executeFormSubmit();
				}
			}

			if (confirmYesBtn) {
				confirmYesBtn.addEventListener("click", function() {
					executeFormSubmit();
				});
			}

			window.submitPasswordForm = function() {
				clearErrors();

				const userName = document.getElementById("userName").value.trim();
				const currentPass = document.getElementById("currentPassword").value.trim();
				const newPass = document.getElementById("password").value.trim();
				const confirmPass = document.getElementById("confirmPassword").value.trim();

				let isValid = true;
				let firstErrorField = null;

				// Check empty fields with custom specific messages
				if (!userName) {
					document.getElementById("userNameError").style.display = "block";
					document.getElementById("userName").classList.add("is-invalid");
					firstErrorField = firstErrorField || document.getElementById("userName");
					isValid = false;
				}

				if (!currentPass) {
					document.getElementById("currentPasswordError").style.display = "block";
					document.getElementById("currentPassword").classList.add("is-invalid");
					firstErrorField = firstErrorField || document.getElementById("currentPassword");
					isValid = false;
				}

				if (!newPass) {
					document.getElementById("passwordError").style.display = "block";
					document.getElementById("password").classList.add("is-invalid");
					firstErrorField = firstErrorField || document.getElementById("password");
					isValid = false;
				}

				if (!confirmPass) {
					document.getElementById("confirmPasswordError").style.display = "block";
					document.getElementById("confirmPassword").classList.add("is-invalid");
					firstErrorField = firstErrorField || document.getElementById("confirmPassword");
					isValid = false;
				}

				if (!isValid) {
					if (firstErrorField) firstErrorField.focus();
					return;
				}

				// Validate matching new passwords
				if (newPass !== confirmPass) {
					alert("New Password and Re-Entered Password do not match!");
					document.getElementById("confirmPassword").focus();
					return;
				}

				if (currentPass === newPass) {
					alert("New password cannot be the same as your current password!");
					document.getElementById("password").focus();
					return;
				}

				openConfirmModal();
			};

			window.resetForm = function() {
				if (form) {
					form.reset();
					clearErrors();
					document.getElementById("currentPassword").value = "";
					document.getElementById("confirmPassword").value = "";
				}
			};

			window.togglePasswordVisibility = function(fieldId, btn) {
				const inputField = document.getElementById(fieldId);
				const icon = btn.querySelector("i");
				if (inputField.type === "password") {
					inputField.type = "text";
					icon.classList.remove("bi-eye");
					icon.classList.add("bi-eye-slash");
				} else {
					inputField.type = "password";
					icon.classList.remove("bi-eye-slash");
					icon.classList.add("bi-eye");
				}
			};

			window.addEventListener("pageshow", hideLoader);

		})();
	</script>

</body>
</html>