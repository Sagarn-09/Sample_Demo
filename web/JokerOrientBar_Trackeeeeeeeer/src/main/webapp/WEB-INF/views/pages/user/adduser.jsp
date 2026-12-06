<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html lang="en">

<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title><c:choose>
		<c:when test="${not empty user.id and user.id > 0}">Edit User</c:when>
		<c:otherwise>Add User</c:otherwise>
	</c:choose></title>

<!-- SEO Optimization -->
<meta name="description" content="Printography">
<meta name="author" content="Printography">

<!-- Favicon -->
<link rel="icon" type="image/png"
	href="${pageContext.request.contextPath}/assets/images/fevicon.png">

<!-- Local Third-Party Libraries (100% Offline Compatible) -->
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/libs/bootstrap/css/bootstrap.min.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/libs/bootstrap-icons/bootstrap-icons.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/libs/apexcharts/apexcharts.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/libs/flatpickr/flatpickr.min.css">

<!-- Main Design System & Custom Stylesheet -->
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/main.css">
</head>

<body>

	<!-- Include Separated Sidebar Component -->
	<jsp:include page="/WEB-INF/views/pages/sidebar.jsp" />

	<div class="main-wrapper">

		<!-- Include Separated Header Component -->
		<jsp:include page="/WEB-INF/views/pages/header.jsp" />

		<!-- START: Page Header Banner -->
		<div class="page-header">
			<div>
				<h1 class="page-title">
					<c:choose>
						<c:when test="${not empty user.id and user.id > 0}">Edit User</c:when>
						<c:otherwise>Add User</c:otherwise>
					</c:choose>
				</h1>
				<p class="page-subtitle">
					<c:choose>
						<c:when test="${not empty user.id and user.id > 0}">Update existing user profile and account credentials.</c:when>
						<c:otherwise>Create a new user account profile and assign system credentials.</c:otherwise>
					</c:choose>
				</p>
			</div>
			<nav aria-label="breadcrumb">
				<ol class="breadcrumb mb-0">
					<li class="breadcrumb-item"><a
						href="${pageContext.request.contextPath}/home"
						class="text-decoration-none text-muted-green">Home</a></li>
					<li class="breadcrumb-item text-muted-green">User</li>
					<li class="breadcrumb-item active text-main" aria-current="page">
						<c:choose>
							<c:when test="${not empty user.id and user.id > 0}">Edit User</c:when>
							<c:otherwise>Add User</c:otherwise>
						</c:choose>
					</li>
				</ol>
			</nav>
		</div>
		<!-- END: Page Header Banner -->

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

		<!-- START: Form Component Row Grid Layout -->
		<div class="row g-4 mb-4">
			<div class="col-12">
				<div class="card border-light shadow-sm p-4 h-100">

					<form
						action="${pageContext.request.contextPath}/save-user?mm=display-user"
						method="POST" id="userForm" onsubmit="return validateForm()">

						<!-- Hidden ID field for Edit mode -->
						<input type="hidden" name="id" value="${user.id}" />

						<!-- Row 1: User Name, userName Address, Mobile Number -->
						<div class="row g-3 mb-3">
							<div class="col-12 col-md-4">
								<label for="name" class="form-label-custom">Name <span
									class="text-danger">*</span></label> <input type="text"
									class="form-control-custom" id="name" name="name"
									value="<c:out value='${user.name}'/>"
									placeholder="e.g. John Doe" maxlength="100" autocomplete="off">
								<div class="form-text">Example: John Doe, Jane Smith (Max
									100 characters).</div>
								<span id="error-name" class="text-danger small d-none mt-1">User
									name is required.</span>
							</div>

							<div class="col-12 col-md-4">
								<label for="userName" class="form-label-custom">User Name
									<span class="text-danger">*</span>
								</label> <input type="userName" class="form-control-custom" id="userName"
									name="userName" value="<c:out value='${user.userName}'/>"
									placeholder="e.g. john" maxlength="100"
									autocomplete="off">
								<div class="form-text">Example:.</div>
								<span id="error-userName" class="text-danger small d-none mt-1">A
									valid userName  is required.</span>
							</div>
							
							<div class="col-12 col-md-4">
								<label for="password" class="form-label-custom">
									Password <c:if test="${empty user.id or user.id <= 0}">
										<span class="text-danger">*</span>
									</c:if>
								</label> <input type="password" class="form-control-custom"
									id="password" name="password"
									placeholder="${not empty user.id and user.id > 0 ? 'Leave blank to keep current' : 'Enter secure password'}">
								<div class="form-text">Minimum 6 characters recommended.</div>
								<span id="error-password" class="text-danger small d-none mt-1">Password
									is required for new users.</span>
							</div>

							<%-- <div class="col-12 col-md-4">
								<label for="mobileNo" class="form-label-custom">Mobile
									Number <span class="text-danger">*</span>
								</label> <input type="text" class="form-control-custom" id="mobileNo"
									name="mobileNo" value="<c:out value='${user.mobileNo}'/>"
									placeholder="e.g. 9876543210" maxlength="10" autocomplete="off">
								<div class="form-text">Example: 9876543210 (10-digit
									mobile number).</div>
								<span id="error-mobile" class="text-danger small d-none mt-1">Valid
									10-digit mobile number is required.</span>
							</div> --%>
						</div>

						<!-- Row 2: Password, User Role, Account Status -->
						<div class="row g-3 mb-4">
							

							<div class="col-12 col-md-4">
								<label for="userRoleId" class="form-label-custom">User
									Role <span class="text-danger">*</span>
								</label> 
								
								<select class="form-select-custom" id="userRoleId"
									name="userRole.id">
									<option value="" disabled ${empty user.userRole or emptyuser.userRole.id ? 'selected' : ''}>Choose
										a role...</option>

									<c:forEach items="${userRoll}" var="role">
										<c:choose>
											<c:when
												test="${role.roleSequece>=sessionScope.loggedInUser.userRole.roleSequece}">
												<option value="${role.id}"
													${role.id == loginBean.userRole.id ? 'selected' : ''}>${role.roleName}</option>
											</c:when>
											<c:otherwise>
											</c:otherwise>
										</c:choose>
									</c:forEach>
								</select>

								<div class="form-text">Select system privilege level for
									this user.</div>
								<span id="error-role" class="text-danger small d-none mt-1">Please
									select a user role.</span>
							</div>


							<%-- <div class="form-group">
									<label class="required">Role</label>
									<form:select id='roleId' path="userRole.roleId"
										value="${loginBean.userRole.roleId}" class="select">
										<option value="0">Select Role Type</option>
										<c:forEach items="${userRoll}" var="role">
											<c:choose>
												<c:when
													test="${role.roleSequece>=sessionScope.LOGGEDIN_USER.userRole.roleSequece}">
													<option value="${role.roleId}"
														${role.roleId == loginBean.userRole.roleId ? 'selected' : ''}>${role.roleName}</option>
												</c:when>
												<c:otherwise>
												</c:otherwise>
											</c:choose>
										</c:forEach>
									</form:select>
									<span id="error-roleId" class="error-message"></span>
								</div>
									 --%>

							<div class="col-12 col-md-4">
								<label for="active" class="form-label-custom">Status <span class="text-danger">*</span>
								</label> <select class="form-select-custom" id="active" name="active">
									<option value="">Choose a status...</option>
									<option value="true"
										<c:if test="${user.active == true}">selected</c:if>>Active</option>
									<option value="false"
										<c:if test="${user.active == false}">selected</c:if>>Inactive</option>
								</select> <span id="error-status" class="text-danger small d-none mt-1">Please
									select an account status.</span>
							</div>

						</div>

						<!-- Form Actions -->
						<div class="d-flex justify-content-end gap-2 mt-4">
							<a
								href="${pageContext.request.contextPath}/display-user?mm=display-user"
								class="btn-custom btn-custom-secondary text-decoration-none">
								<i class="bi bi-x-circle me-1"></i> Cancel
							</a>
							<button type="submit" class="btn-custom btn-custom-primary">
								<c:choose>
									<c:when test="${not empty user.id and user.id > 0}">
										<i class="bi bi-check-circle me-1"></i> Update User
									</c:when>
									<c:otherwise>
										<i class="bi bi-person-plus me-1"></i> Save User
									</c:otherwise>
								</c:choose>
							</button>
						</div>
					</form>
				</div>
			</div>
		</div>
		<!-- END: Form Component Row Grid Layout -->

		<!-- Include Separated Footer Component -->
		<jsp:include page="/WEB-INF/views/pages/footer.jsp" />

	</div>

	<!-- Local Third-Party Libraries Script dependencies -->
	<script
		src="${pageContext.request.contextPath}/assets/libs/bootstrap/js/bootstrap.bundle.min.js"></script>
	<script
		src="${pageContext.request.contextPath}/assets/libs/apexcharts/apexcharts.min.js"></script>
	<script
		src="${pageContext.request.contextPath}/assets/libs/flatpickr/flatpickr.min.js"></script>

	<!-- Local dashboard interactions controller -->
	<script src="${pageContext.request.contextPath}/assets/js/dashboard.js"></script>

	<!-- Client-side Validation Script -->
	<script>
		function validateForm() {
			var isValid = true;

			// Grab field elements
			var nameField = document.getElementById("name");
			var userNameField = document.getElementById("userName");
		
			var passwordField = document.getElementById("password");
			var roleField = document.getElementById("userRoleId");
			var statusField = document.getElementById("active");

			// Grab error spans
			var errorName = document.getElementById("error-name");
			var erroruserName = document.getElementById("error-userName");
		
			var errorPassword = document.getElementById("error-password");
			var errorRole = document.getElementById("error-role");
			var errorStatus = document.getElementById("error-status");

			// Clear previous errors
			errorName.classList.add("d-none");
			erroruserName.classList.add("d-none");
			
			errorPassword.classList.add("d-none");
			errorRole.classList.add("d-none");
			errorStatus.classList.add("d-none");

			var name = nameField.value.trim();
			var userName = userNameField.value.trim();
		
			var password = passwordField.value;
			var userRoleId = roleField.value;
			var activeStatus = statusField.value;
			var userId = "${user.id}";

			if (name === "") {
				errorName.innerText = "User name is required.";
				errorName.classList.remove("d-none");
				nameField.focus();
				isValid = false;
			}

		
			if (userName === "") {
				erroruserName.innerText = "user Name  is required.";
				erroruserName.classList.remove("d-none");
				if (isValid)
					userNameField.focus();
				isValid = false;
			} else if (!userNameRegex.test(userName)) {
				erroruserName.innerText = "Please enter a valid userName.";
				erroruserName.classList.remove("d-none");
				if (isValid)
					userNameField.focus();
				isValid = false;
			}

			

			if ((!userId || userId === "" || userId === "0") && password === "") {
				errorPassword.innerText = "Password is required for new users.";
				errorPassword.classList.remove("d-none");
				if (isValid)
					passwordField.focus();
				isValid = false;
			}

			if (userRoleId === "") {
				errorRole.innerText = "Please choose a user role.";
				errorRole.classList.remove("d-none");
				if (isValid)
					roleField.focus();
				isValid = false;
			}

			if (activeStatus === "") {
				errorStatus.innerText = "Please choose an account status.";
				errorStatus.classList.remove("d-none");
				if (isValid)
					statusField.focus();
				isValid = false;
			}

			return isValid;
		}
	</script>

</body>

</html>