<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title><c:choose>
		<c:when test="${not empty role.id}">Edit Role</c:when>
		<c:otherwise>Add Role</c:otherwise>
	</c:choose></title>
<meta name="description" content="Printography">
<meta name="author" content="Printography">
<link rel="icon" type="image/png"
	href="${pageContext.request.contextPath}/assets/images/fevicon.png">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/libs/bootstrap/css/bootstrap.min.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/libs/bootstrap-icons/bootstrap-icons.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/libs/apexcharts/apexcharts.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/libs/flatpickr/flatpickr.min.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/main.css">
</head>
<body>
	<jsp:include page="/WEB-INF/views/pages/sidebar.jsp" />
	<div class="main-wrapper">
		<jsp:include page="/WEB-INF/views/pages/header.jsp" />
		<div class="page-header">
			<div>
				<h1 class="page-title">
					<c:choose>
						<c:when test="${not empty role.id}">Edit Role</c:when>
						<c:otherwise>Add Role</c:otherwise>
					</c:choose>
				</h1>
				<p class="page-subtitle">
					<c:choose>
						<c:when test="${not empty role.id}">Update role information and status.</c:when>
						<c:otherwise>Create a new system role.</c:otherwise>
					</c:choose>
				</p>
			</div>
			<nav aria-label="breadcrumb">
				<ol class="breadcrumb mb-0">
					<li class="breadcrumb-item"><a
						href="${pageContext.request.contextPath}/home"
						class="text-decoration-none text-muted-green">Home</a></li>
					<li class="breadcrumb-item text-muted-green">Role</li>
					<li class="breadcrumb-item active text-main" aria-current="page">
						<c:choose>
							<c:when test="${not empty role.id}">Edit Role</c:when>
							<c:otherwise>Add Role</c:otherwise>
						</c:choose>
					</li>
				</ol>
			</nav>
		</div>

		<div class="row g-4 mb-4">
			<div class="col-12">
				<div class="card border-light shadow-sm p-4 h-100">
					<c:if test="${not empty successMessage}">
						<div class="alert-custom alert-custom-success mb-3" role="alert">
							<i class="bi bi-check-circle-fill alert-custom-icon"></i>
							<div class="alert-custom-content">
								<strong>Success:</strong>
								<c:out value="${successMessage}" />
							</div>
							<button type="button" class="alert-custom-close"
								onclick="this.parentElement.remove();" aria-label="Close">
								<i class="bi bi-x-lg"></i>
							</button>
						</div>
					</c:if>

					<c:if test="${not empty errorMessage}">
						<div class="alert-custom alert-custom-danger mb-3" role="alert">
							<i class="bi bi-exclamation-triangle-fill alert-custom-icon"></i>
							<div class="alert-custom-content">
								<strong>Error:</strong>
								<c:out value="${errorMessage}" />
							</div>
							<button type="button" class="alert-custom-close"
								onclick="this.parentElement.remove();" aria-label="Close">
								<i class="bi bi-x-lg"></i>
							</button>
						</div>
					</c:if>

					<form action="${pageContext.request.contextPath}/save-role?mm=display-role"
						method="POST" id="roleForm" novalidate>
						<input type="hidden" name="id" value="${role.id}" />

						<div class="row g-3 mb-3">
							<div class="col-12 col-md-6">
								<label for="roleName" class="form-label-custom"> Role
									Name <span class="text-danger">*</span>
								</label> <input type="text" class="form-control-custom" id="roleName"
									name="roleName" value="<c:out value='${role.roleName}'/>"
									placeholder="Enter role name" maxlength="50" autocomplete="off"
									required />
								<div class="form-text">Example: Admin, Manager, User,
									Supervisor (Max 50 characters).</div>
								<span id="roleNameError" class="text-danger small d-none mt-1">Role
									name is required.</span>
							</div>

							<div class="col-12 col-md-6">
								<label for="roleSequece" class="form-label-custom"> Role
									Sequence <span class="text-danger">*</span>
								</label> <input type="number" class="form-control-custom"
									id="roleSequece" name="roleSequece"
									value="${role.roleSequece != null ? role.roleSequece : 1}"
									placeholder="Enter role sequence" min="1" step="1" required />
								<div class="form-text">Example: 1, 2, 3. Lower numbers
									appear first.</div>
								<span id="roleSequenceError"
									class="text-danger small d-none mt-1">Role sequence must
									be at least 1.</span>
							</div>
						</div>

						<div class="row g-3 mb-4">
							<div class="col-12 col-md-6">
								<label for="active" class="form-label-custom"> Status <span
									class="text-danger">*</span>
								</label> <select class="form-select-custom" id="active" name="active"
									required>
									<option value="">Choose status...</option>
									<option value="true"
										<c:if test="${role.active == true}">selected</c:if>>Active</option>
									<option value="false"
										<c:if test="${role.active == false}">selected</c:if>>Inactive</option>
								</select> <span id="activeError" class="text-danger small d-none mt-1">Please
									select a status.</span>
							</div>
						</div>

						<c:if test="${not empty role.id}">
							<div class="border rounded p-3 mb-4 bg-light">
								<h6 class="mb-3">
									<i class="bi bi-info-circle me-1"></i> Record Information
								</h6>
								<div class="row">
									<div class="col-12 col-md-4 mb-3 mb-md-0">
										<small class="text-muted d-block">Role ID</small> <span
											class="fw-semibold">#${role.id}</span>
									</div>
									<div class="col-12 col-md-4 mb-3 mb-md-0">
										<small class="text-muted d-block">Created By</small> <span
											class="fw-semibold"> <c:choose>
												<c:when test="${not empty role.createdBy}">#${role.createdBy}</c:when>
												<c:otherwise>System</c:otherwise>
											</c:choose>
										</span>
									</div>
									<div class="col-12 col-md-4">
										<small class="text-muted d-block">Created On</small> <span
											class="fw-semibold"> <c:choose>
												<c:when test="${not empty role.createdOn}">
													<fmt:formatDate value="${role.createdOn}"
														pattern="dd-MM-yyyy HH:mm" />
												</c:when>
												<c:otherwise>-</c:otherwise>
											</c:choose>
										</span>
									</div>
								</div>
							</div>
						</c:if>

						<div class="d-flex justify-content-end gap-2">
							<a
								href="${pageContext.request.contextPath}/home?mm=home"
								class="btn-custom btn-custom-secondary text-decoration-none">
								<i class="bi bi-x-circle me-1"></i> Cancel
							</a>
							<button type="submit" class="btn-custom btn-custom-primary">
								<c:choose>
									<c:when test="${not empty role.id}">
										<i class="bi bi-check-circle me-1"></i> Update Role
									</c:when>
									<c:otherwise>
										<i class="bi bi-plus-circle me-1"></i> Save Role
									</c:otherwise>
								</c:choose>
							</button>
						</div>
					</form>
				</div>
			</div>
		</div>

		<jsp:include page="/WEB-INF/views/pages/footer.jsp" />
	</div>

	<script
		src="${pageContext.request.contextPath}/assets/libs/bootstrap/js/bootstrap.bundle.min.js"></script>
	<script
		src="${pageContext.request.contextPath}/assets/libs/apexcharts/apexcharts.min.js"></script>
	<script
		src="${pageContext.request.contextPath}/assets/libs/flatpickr/flatpickr.min.js"></script>
	<script src="${pageContext.request.contextPath}/assets/js/dashboard.js"></script>
	<script>
		document
				.addEventListener(
						"DOMContentLoaded",
						function() {
							const roleForm = document
									.getElementById("roleForm");
							const roleName = document
									.getElementById("roleName");
							const roleSequece = document
									.getElementById("roleSequece");
							const active = document.getElementById("active");

							const roleNameError = document
									.getElementById("roleNameError");
							const roleSequenceError = document
									.getElementById("roleSequenceError");
							const activeError = document
									.getElementById("activeError");

							if (roleName) {
								roleName.addEventListener("input", function() {
									this.value = this.value.replace(/^\s+/, "")
											.slice(0, 50);
									if (this.value.trim().length > 0) {
										roleNameError.classList.add("d-none");
									}
								});
							}

							if (roleSequece) {
								roleSequece.addEventListener("input",
										function() {
											if (parseInt(this.value) >= 1) {
												roleSequenceError.classList
														.add("d-none");
											}
										});
							}

							if (active) {
								active.addEventListener("change", function() {
									if (this.value !== "") {
										activeError.classList.add("d-none");
									}
								});
							}

							if (roleForm) {
								roleForm
										.addEventListener(
												"submit",
												function(event) {
													let isValid = true;
													const nameValue = roleName.value
															.trim();
													const sequenceValue = parseInt(roleSequece.value);
													const statusValue = active.value;

													if (nameValue.length === 0) {
														roleNameError.innerText = "Role name is required.";
														roleNameError.classList
																.remove("d-none");
														roleName.focus();
														isValid = false;
													} else if (nameValue.length > 50) {
														roleNameError.innerText = "Role name cannot exceed 50 characters.";
														roleNameError.classList
																.remove("d-none");
														roleName.focus();
														isValid = false;
													}

													if (isNaN(sequenceValue)
															|| sequenceValue < 1) {
														roleSequenceError.classList
																.remove("d-none");
														if (isValid)
															roleSequece.focus();
														isValid = false;
													}

													if (statusValue === "") {
														activeError.classList
																.remove("d-none");
														if (isValid)
															active.focus();
														isValid = false;
													}

													if (!isValid) {
														event.preventDefault();
													} else {
														roleName.value = nameValue;
													}
												});
							}
						});
	</script>
</body>
</html>