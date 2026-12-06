<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html lang="en">

<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>User List</title>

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
				<h1 class="page-title">User List</h1>
				<p class="page-subtitle">View, search, and manage all registered
					user accounts and system permissions.</p>
			</div>
			<nav aria-label="breadcrumb">
				<ol class="breadcrumb mb-0">
					<li class="breadcrumb-item"><a
						href="${pageContext.request.contextPath}/home"
						class="text-decoration-none text-muted-green">Home</a></li>
					<li class="breadcrumb-item text-muted-green">User</li>
					<li class="breadcrumb-item active text-main" aria-current="page">User
						List</li>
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

		<!-- START: Basic Table Card Container -->
		<div class="table-card-custom">
			<!-- Header Controls -->
			<div class="table-header-control">

				<div class="col-lg-2">
					<select class="form-select-custom" id="roleControl">
						<option value="">All Roles</option>
						<c:forEach items="${userRoll}" var="role">
							<option value="${role.roleName}">${role.roleName}</option>
						</c:forEach>
					</select>
				</div>

				<!-- Search bar -->
				<div class="col-lg-3">
					<input type="text" class="form-control-custom" id="userSearch"
						placeholder="Search name, email, mobile...">
				</div>

				<div class="col-lg-2">
					<select class="form-select-custom" id="statusControl">
						<option value="">All Status</option>
						<option value="ACTIVE">Active</option>
						<option value="INACTIVE">Inactive</option>
					</select>
				</div>

				<button class="btn-custom btn-custom-primary" type="button"
					onclick="filterUsers()">
					<i class="bi bi-search"></i> Search
				</button>
			</div>

			<!-- Responsive Table Wrapper -->
			<div class="table-responsive">
				<table class="table-custom" id="userTable">
					<thead>
						<tr>
							<th>ID</th>
							<th>Name</th>
							<th>User Name</th>

							<!-- <th>Role</th> -->
							<th>Department</th>
							<th>Status</th>

							<th class="text-center">Actions</th>
						</tr>
					</thead>
					<tbody>
						<c:if test="${not empty userList}">
							<c:forEach var="user" items="${userList}" varStatus="loop">
								<tr>
									<td class="table-order-id">${loop.index + 1}</td>
									<td class="table-user-name">${user.name}</td>
									<td>${user.userName}</td>

									<%-- <td>${user.RoleId}</td> --%>
									<td>${user.department}</td>
									<td><c:choose>
											<c:when test="${user.active == '0'}">
												<span class="badge-table success">Active</span>
											</c:when>
											<c:otherwise>
												<span class="badge-table failed">Inactive</span>
											</c:otherwise>
										</c:choose></td>

									<td>
										<div class="d-flex justify-content-center gap-1">
											<c:if
												test="${sessionScope.menuMasterUser.containsKey('User') && sessionScope.menuMasterUser['User'].updateRecord == true}">
												<a
													href="${pageContext.request.contextPath}/edit-user?mm=edit-user&id=${user.id}"
													class="table-btn-action" title="Edit row"> <i
													class="bi bi-pencil"></i>
												</a>
											</c:if>
											<%-- <form
												action="${pageContext.request.contextPath}/delete-user/${user.id}"
												method="post" style="display: inline;"
												onsubmit="return confirm('Are you sure you want to delete this user?');">
												<button type="submit" class="table-btn-action delete"
													title="Delete row"
													style="background: none; border: none; padding: 0; cursor: pointer;">
													<i class="bi bi-trash"></i>
												</button>
											</form> --%>
										</div>
									</td>
								</tr>
							</c:forEach>
						</c:if>

						<c:if test="${empty userList}">
							<tr>
								<td colspan="8" class="text-center py-5">
									<div class="text-muted">
										<i class="bi bi-person-x" style="font-size: 45px;"></i>
										<h6 class="mt-3">No Users Found</h6>
										<p class="mb-3">No user records are currently available.</p>
										<a href="${pageContext.request.contextPath}/add-user"
											class="btn-custom btn-custom-primary text-decoration-none">
											<i class="bi bi-plus-circle"></i> Add User
										</a>
									</div>
								</td>
							</tr>
						</c:if>
					</tbody>
				</table>
			</div>

			<!-- Footer Controls / Pagination -->
			<div class="table-footer-control">
				<span class="table-pagination-info" id="showingInfo">Showing
					${userList.size()} user(s)</span>
				<!-- <nav aria-label="Page navigation">
					<ul class="pagination mb-0 gap-1">
						<li class="page-item disabled"><a class="page-link border-0"
							href="#"><i class="bi bi-chevron-left"></i></a></li>
						<li class="page-item active"><a class="page-link border-0"
							href="#">1</a></li>
						<li class="page-item disabled"><a class="page-link border-0"
							href="#"><i class="bi bi-chevron-right"></i></a></li>
					</ul>
				</nav> -->
			</div>

		</div>
		<!-- END: Basic Table Card Container -->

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

	<!-- Filtering Script (Mapped correctly to table column indices) -->
	<script>
		function filterUsers() {
			var search = document.getElementById("userSearch").value
					.toLowerCase().trim();
			var selectedRole = document.getElementById("roleControl").value
					.trim().toUpperCase();
			var selectedStatus = document.getElementById("statusControl").value
					.trim().toUpperCase();
			var rows = document.getElementById("userTable").querySelectorAll(
					"tbody tr");
			var count = 0;

			rows.forEach(function(row) {
				if (row.cells.length < 8) {
					return; // Skip empty state row
				}

				var nameText = row.cells[1].innerText.toLowerCase().trim();
				var userNameText = row.cells[2].innerText.toLowerCase().trim();
				var DepartmentText = row.cells[3].innerText.toLowerCase()
						.trim();
				var userRole = row.cells[4].innerText.trim().toUpperCase();
				var userStatus = row.cells[5].innerText.trim().toUpperCase();

				var searchMatch = search === ""
						|| nameText.indexOf(search) !== -1
						|| userNameText.indexOf(search) !== -1
						|| DepartmentText.indexOf(search) !== -1

				var roleMatch = selectedRole === ""
						|| userRole.indexOf(selectedRole) !== -1;

				var statusMatch = selectedStatus === ""
						|| userStatus === selectedStatus;

				if (searchMatch && roleMatch && statusMatch) {
					row.style.display = "";
					count++;
				} else {
					row.style.display = "none";
				}
			});

			document.getElementById("showingInfo").innerText = "Showing "
					+ count + " user(s)";
		}

		// Instant live search typing listener
		document.getElementById("userSearch").addEventListener("input",
				function() {
					filterUsers();
				});

		document.getElementById("userSearch").addEventListener("keyup",
				function(event) {
					if (event.key === "Enter") {
						filterUsers();
					}
				});

		document.getElementById("roleControl").addEventListener("change",
				function() {
					filterUsers();
				});

		document.getElementById("statusControl").addEventListener("change",
				function() {
					filterUsers();
				});
	</script>

</body>

</html>