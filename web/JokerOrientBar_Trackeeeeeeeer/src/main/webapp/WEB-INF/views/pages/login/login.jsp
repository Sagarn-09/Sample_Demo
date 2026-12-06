<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Job Tracker Login</title>

<!-- SEO Optimization -->
<meta name="description" content="Login - Job Tracker">
<meta name="author" content="Printography">

<!-- Favicon -->
<link rel="icon" type="image/png" href="assets/images/fevicon.png">

<!-- Local Third-Party Libraries (100% Offline Compatible) -->
<link rel="stylesheet"
	href="assets/libs/bootstrap/css/bootstrap.min.css">
<link rel="stylesheet"
	href="assets/libs/bootstrap-icons/bootstrap-icons.css">

<!-- Google Fonts: Inter & Poppins -->
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
<link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&family=Poppins:wght@500;600;700&display=swap" rel="stylesheet">

<!-- Main Design System & Custom Stylesheet -->
<link rel="stylesheet" href="assets/css/main.css">

<!-- Custom Styles for Deep Purple Theme (#660066) -->
<style>
	body {
		font-family: 'Inter', 'Poppins', Arial, sans-serif;
	}

	/* Responsive Wrapper with Soft Plum-Tinted Gradient Background */
	.login-wrapper {
		background: linear-gradient(135deg, #FCF8FC 0%, #F3EAF3 100%) !important;
		background-color: #F8F2F8 !important;
		min-height: 100vh;
		display: flex;
		align-items: center;
		justify-content: center;
		padding: clamp(1.5rem, 4vw, 3rem) 1rem;
	} 

	/* Fluid Container Constraint */
	.split-container {
		width: 100%;
		max-width: 1100px;
	}

	/* Crisp Enterprise Login Card with Top Border Stripe (#660066) */
	.login-card {
		background: #FFFFFF !important;
		border-radius: 12px !important;
		border-top: 4.5px solid #660066 !important;
		border-left: 1px solid rgba(102, 0, 102, 0.08);
		border-right: 1px solid rgba(102, 0, 102, 0.08);
		border-bottom: 1px solid rgba(102, 0, 102, 0.08);
		box-shadow: 0 10px 25px rgba(102, 0, 102, 0.08) !important;
		padding: clamp(1.75rem, 3vw, 2.5rem) !important;
		width: 100%;
		height: 100%;
		display: flex;
		flex-direction: column;
		justify-content: space-between;
	}

	/* Right Side: Page-Level Job Planning & Tracking Section */
	.info-panel {
		background: transparent;
		padding: clamp(1rem, 2vw, 1.5rem) 1rem;
		color: #241324;
		height: 100%;
		display: flex;
		flex-direction: column;
		justify-content: center;
	}

	.info-panel h3 {
		font-size: clamp(1.5rem, 2.5vw, 2rem);
		font-weight: 700;
		color: #241324;
		margin-bottom: 0.75rem;
		letter-spacing: -0.5px;
		font-family: 'Poppins', sans-serif;
	}

	.info-panel p {
		font-size: 0.95rem;
		color: #6F5A6F;
		line-height: 1.6;
		margin-bottom: 2.25rem;
	}

	/* Feature List on Right Side */
	.feature-list {
		list-style: none;
		padding: 0;
		margin: 0;
		display: flex;
		flex-direction: column;
		gap: 1.5rem;
	}

	.feature-item {
		display: flex;
		align-items: flex-start;
		gap: 16px;
	}

	.feature-icon-box {
		width: 42px;
		height: 42px;
		border-radius: 10px;
		background-color: #F0E1F0;
		color: #660066;
		display: flex;
		align-items: center;
		justify-content: center;
		font-size: 1.2rem;
		flex-shrink: 0;
	}

	.feature-content h5 {
		font-size: 1rem;
		font-weight: 600;
		color: #241324;
		margin-bottom: 3px;
	}

	.feature-content p {
		font-size: 0.9rem;
		color: #6F5A6F;
		margin-bottom: 0;
		line-height: 1.4;
	}

	/* Inline Header Layout Styles */
	.inline-header {
		display: flex;
		align-items: center;
		justify-content: center; /* Centering the header contents horizontally */
		gap: 14px;
		margin-bottom: 1.75rem;
		padding-bottom: 1rem;
		border-bottom: 1px solid #EFE5EF;
	}

	.inline-logo {
		max-width: 110px;
		width: 100%;
		height: auto;
		object-fit: contain;
	}

	.inline-title-group {
		display: flex;
		flex-direction: column;
		width: 100%;
		text-align: center; /* Ensures text aligns centrally */
	}

	.login-title {
		font-size: 1.15rem;
		font-weight: 700;
		color: #241324;
		margin-bottom: 0;
		font-family: 'Poppins', sans-serif;
		letter-spacing: -0.3px;
	}

	.inline-subtitle {
		font-size: 0.75rem;
		color: #6F5A6F;
		font-weight: 500;
	}

	/* Form Group & Inputs */
	.login-form-group {
		margin-bottom: 1.25rem;
	}

	.login-form-label {
		font-size: 0.85rem;
		font-weight: 600;
		color: #553D55;
		margin-bottom: 0.5rem;
	}

	.login-input-group {
		position: relative;
		display: flex;
		align-items: center;
	}

	.login-input-group .input-icon {
		position: absolute;
		left: 14px;
		color: #8C6E8C;
		font-size: 1rem;
		z-index: 2;
	}

	/* 16px minimum font-size prevents iOS Safari auto-zoom bug */
	.login-input {
		width: 100%;
		background-color: #FCF9FC !important;
		border: 1px solid #E5D5E5 !important;
		border-radius: 8px !important;
		padding: 0.75rem 2.75rem 0.75rem 2.75rem !important;
		font-size: 1rem !important; 
		color: #241324;
		transition: all 0.2s ease-in-out;
	}

	.login-input:focus {
		background-color: #FFFFFF !important;
		border-color: #660066 !important;
		box-shadow: 0 0 0 4px rgba(102, 0, 102, 0.12) !important;
		outline: none;
	}

	.password-toggle-btn {
		position: absolute;
		right: 12px;
		background: none;
		border: none;
		color: #8C6E8C;
		cursor: pointer;
		font-size: 1rem;
		z-index: 2;
	}

	/* Full-width Deep Purple Submit Button */
	.btn-login {
		width: 100%;
		background: #24113D !important;
		border: none !important;
		border-radius: 8px !important;
		padding: 0.75rem !important;
		font-size: 0.95rem;
		font-weight: 600;
		color: #FFFFFF !important;
		display: flex;
		align-items: center;
		justify-content: center;
		gap: 8px;
		margin-top: 1.5rem;
		transition: all 0.2s ease-in-out;
		box-shadow: 0 4px 12px rgba(102, 0, 102, 0.25);
	}

	.btn-login:hover {
		background: #4D004D !important;
		transform: translateY(-1px);
		box-shadow: 0 6px 16px rgba(102, 0, 102, 0.35);
	}

	/* Proper Footer Layout: 35% Logo Side, 65% Address Side */
	.login-footer-container {
		display: flex;
		align-items: center;
		justify-content: space-between;
		margin-top: 2rem;
		padding-top: 1.25rem;
		border-top: 1px solid rgba(0, 0, 0, 0.08);
		gap: 12px;
	}

	.footer-logo-side {
		flex: 0 0 35%; /* Exactly 35% width */
		max-width: 35%;
		text-align: left;
	}

	.footer-powered-text {
		font-size: 9px;
		text-transform: uppercase;
		color: #adb5bd;
		margin-bottom: 2px;
		letter-spacing: 0.8px;
		font-weight: 600;
	}

	.footer-logo {
		max-width: 100%;
		height: auto;
		max-height: 45px; /* Ensures logo fits nicely within the 35% slot */
		object-fit: contain;
		display: block;
	}

	.footer-address-side {
		flex: 0 0 65%; /* Exactly 65% width */
		max-width: 65%;
		text-align: right;
		font-size: 10.5px;
		color: #6c757d;
		line-height: 1.35;
	}

	.footer-company-name {
		font-weight: 700;
		color: #343a40;
		margin-bottom: 2px;
		font-size: 11px;
	}

	/* Responsive layout adjustments for mobile */
	@media (max-width: 991.98px) {
		.login-wrapper {
			align-items: flex-start;
			padding-top: 2rem;
		}
		.info-panel {
			margin-top: 1.5rem;
			padding: 1rem 0.5rem;
		}
	}
</style>

</head>
<body>

	<!-- ==========================================
         START: Inline Header Layout Container
         ========================================== -->
	<div class="login-wrapper">
		<div class="split-container">
			<div class="row g-4 align-items-center">
				
				<!-- LEFT COLUMN: Crisp Enterprise Login Form Card -->
				<div class="col-lg-6">
					<div class="login-card">
						<div>
							<!-- Inline Header: Centered Title Group -->
							<div class="inline-header">
								<div class="inline-title-group text-center">
									<h2 class="login-title">JOB TRACKER</h2>
								</div>
							</div>

							<!-- Login Form -->
							<form action="<%=request.getContextPath()%>/login" method="POST"
								id="loginForm" class="needs-validation" novalidate
								onsubmit="return validation(event)">

								<!-- Error or Success Message Display from Spring -->
								<c:if test="${not empty successMessage}">
									<div class="alert-custom alert-custom-success mb-4" style="font-size: 0.85rem; border-radius: 8px;">
										<i class="bi bi-check-circle-fill alert-custom-icon"></i>
										<div class="alert-custom-content">
											<strong>Success:</strong> ${successMessage}
										</div>
										<button class="alert-custom-close" type="button"
											aria-label="Close" onclick="this.parentElement.remove();">
											<i class="bi bi-x-lg"></i>
										</button>
									</div>
								</c:if>

								<c:if test="${not empty errorMessage}">
									<div class="alert-custom alert-custom-danger mb-4" style="font-size: 0.85rem; border-radius: 8px;">
										<i class="bi bi-exclamation-triangle-fill alert-custom-icon"></i>
										<div class="alert-custom-content">
											<strong>Authentication Failed:</strong> ${errorMessage}
										</div>
										<button class="alert-custom-close" type="button"
											aria-label="Close" onclick="this.parentElement.remove();">
											<i class="bi bi-x-lg"></i>
										</button>
									</div>
								</c:if>

								<!-- userName Input Group -->
								<div class="login-form-group">
									<label for="userName" class="login-form-label">User Name</label>
									<div class="login-input-group">
										<i class="bi bi-envelope input-icon"></i> <input type="text"
											id="userName" name="userName" class="login-input"
											placeholder="Enter your User Name" autocomplete="off">
									</div>
									<div class="form-feedback-custom invalid-custom text-danger d-none"
										id="userNameError" style="font-size: 12px; margin-top: 5px;">
										<i class="bi bi-exclamation-circle-fill"></i> Please enter a valid userName.
									</div>
								</div>

								<!-- Password Input Group -->
								<div class="login-form-group">
									<label for="password" class="login-form-label">Password</label>
									<div class="login-input-group">
										<i class="bi bi-shield-lock input-icon"></i> <input
											type="password" id="password" name="password"
											class="login-input login-input-password" placeholder="Enter your password">
										<button type="button" class="password-toggle-btn"
											id="toggle-password" aria-label="Show password">
											<i class="bi bi-eye"></i>
										</button>
									</div>
									<div class="form-feedback-custom invalid-custom text-danger d-none"
										id="passwordError" style="font-size: 12px; margin-top: 5px;">
										<i class="bi bi-exclamation-circle-fill"></i> Please enter your password.
									</div>
								</div>

								<!-- Full-Width Submit Button -->
								<button type="submit" class="btn-login" id="btn-submit">
									<span>Sign In</span> <i class="bi bi-arrow-right"></i>
								</button>

							</form>
						</div>
						
						<!-- Footer Section: Company Address & Logo -->
						<div class="login-footer-container">
							<!-- Left Side: Powered By & Logo (35%) -->
							<div class="footer-logo-side">
								<div class="footer-powered-text">Powered By</div>
								<img src="assets/images/logo.png" alt="Powered By Logo" class="footer-logo">
							</div>

							<!-- Right Side: Company Address (65%) -->
							<div class="footer-address-side">
								<div class="footer-company-name">PRINTOGRAPHY SYSTEMS (INDIA) PVT. LTD.</div>
								13/D, Kurla Industrial Estate, Narayan Nagar, <br>
								Ghatkopar (West), Mumbai 400086 India
							</div>
						</div>

					</div>
				</div>

				<!-- RIGHT COLUMN: Job Planning & Tracking Section -->
				<div class="col-lg-6">
					<div class="info-panel">
						<h3>Plan Smarter. Track Every Step.</h3>
						<p>Manage jobs, monitor progress, and streamline your workflow — all in one place.</p>
						
						<ul class="feature-list">
							<li class="feature-item">
								<div class="feature-icon-box">
									<i class="bi bi-calendar-check"></i>
								</div>
								<div class="feature-content">
									<h5>Job Planning</h5>
									<p>Organize tasks and schedules efficiently.</p>
								</div>
							</li>
							<li class="feature-item">
								<div class="feature-icon-box">
									<i class="bi bi-graph-up-arrow"></i>
								</div>
								<div class="feature-content">
									<h5>Real-Time Tracking</h5>
									<p>Monitor job progress and live status updates.</p>
								</div>
							</li>
							<li class="feature-item">
								<div class="feature-icon-box">
									<i class="bi bi-sliders"></i>
								</div>
								<div class="feature-content">
									<h5>Workflow Management</h5>
									<p>Keep every operational process strictly on track.</p>
								</div>
							</li>
						</ul>
					</div>
				</div>

			</div>
		</div>
	</div>
	<!-- END: Inline Header Layout Container -->

	<!-- Local Bootstrap bundle -->
	<script src="assets/libs/bootstrap/js/bootstrap.bundle.min.js"></script>

	<!-- Custom Authentication interactions script -->
	<script src="assets/js/auth.js"></script>

	<script type="text/javascript">
		function validation(event) {
			const userNameInput = document.getElementById("userName");
			const passwordInput = document.getElementById("password");

			const userNameError = document.getElementById("userNameError");
			const passwordError = document.getElementById("passwordError");

			let isValid = true;

			// Reset error states initially
			userNameError.classList.add("d-none");
			passwordError.classList.add("d-none");
			userNameInput.style.borderColor = "";
			passwordInput.style.borderColor = "";

			// Validate userName
			if (!userNameInput.value.trim()) {
				userNameError.classList.remove("d-none");
				userNameInput.style.borderColor = "#ef4444";
				isValid = false;
			}

			// Validate Password
			if (!passwordInput.value.trim()) {
				passwordError.classList.remove("d-none");
				passwordInput.style.borderColor = "#ef4444";
				isValid = false;
			}

			// If validation fails, stop form submission
			if (!isValid) {
				event.preventDefault();
				return false;
			}

			return true; // Allows form submission to POST /login if valid
		}
	</script>

</body>
</html>