<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Role List </title>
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
				<h1 class="page-title">Role List</h1>
				<p class="page-subtitle">View, search, and manage all system
					roles and permissions.</p>
			</div>
			<nav aria-label="breadcrumb">
				<ol class="breadcrumb mb-0">
					<li class="breadcrumb-item"><a
						href="${pageContext.request.contextPath}/home"
						class="text-decoration-none text-muted-green">Home</a></li>
					<li class="breadcrumb-item text-muted-green">Role</li>
					<li class="breadcrumb-item active text-main" aria-current="page">Role
						List</li>
				</ol>
			</nav>
		</div>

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

		<div class="table-card-custom">
			<div class="table-header-control">
				<div class="col-lg-3">
					<input type="text" class="form-control-custom" id="roleSearch"
						placeholder="Search role name...">
				</div>
				<div class="col-lg-2">
					<select class="form-select-custom" id="statusControl">
						<option value="">All Status</option>
						<option value="ACTIVE">Active</option>
						<option value="INACTIVE">Inactive</option>
					</select>
				</div>
				<button type="button" class="btn-custom btn-custom-primary"
					onclick="filterRoles()">
					<i class="bi bi-search"></i> Search
				</button>
			</div>

			<div class="table-responsive">
				<table class="table-custom" id="roleTable">
					<thead>
						<tr>
							<th>ID</th>
							<th>Role Name</th>
							<th>Sequence</th>
							<th>Status</th>
							<th>Created At</th>
							<th class="text-center">Actions</th>
						</tr>
					</thead>
					<tbody>
						<c:if test="${not empty roleList}">
							<c:forEach items="${roleList}" var="role" varStatus="loop">
								<tr>
									<td class="table-order-id">${loop.index+1}</td>
									<td class="table-user-name">${role.roleName}</td>
									<td>${role.roleSequece}</td>
									<td><c:choose>
											<c:when test="${role.active == true}">
												<span class="badge-table success">Active</span>
											</c:when>
											<c:otherwise>
												<span class="badge-table failed">Inactive</span>
											</c:otherwise>
										</c:choose></td>

									<td><fmt:formatDate value="${role.createdOn}"
											pattern="dd-MM-yyyy HH:mm" /></td>
									<td>
										<div class="d-flex justify-content-center gap-1">
											<c:if
												test="${sessionScope.menuMasterUser.containsKey('User') && sessionScope.menuMasterUser['User'].updateRecord == true}">
												<a
													href="${pageContext.request.contextPath}/edit-role?mm=edit-role&id=${role.id}"
													class="table-btn-action" title="Edit Role"> <i
													class="bi bi-pencil"></i>
												</a>
											</c:if>
											<%-- <form
												action="${pageContext.request.contextPath}/delete-role/${role.id}"
												method="post" style="display: inline;"
												onsubmit="return confirm('Are you sure you want to delete this role?');">
												<button type="submit" class="table-btn-action delete"
													title="Delete Role"
													style="background: none; border: none; padding: 0; cursor: pointer;">
													<i class="bi bi-trash"></i>
												</button>
											</form> --%>
										</div>
									</td>
								</tr>
							</c:forEach>
						</c:if>

						<c:if test="${empty roleList}">
							<tr>
								<td colspan="6" class="text-center py-5">
									<div class="text-muted">
										<i class="bi bi-shield-x" style="font-size: 45px;"></i>
										<h6 class="mt-3">No Roles Found</h6>
										<p class="mb-3">No roles are currently available.</p>
										<a href="${pageContext.request.contextPath}/add-role"
											class="btn-custom btn-custom-primary text-decoration-none">
											<i class="bi bi-plus-circle"></i> Add Role
										</a>
									</div>
								</td>
							</tr>
						</c:if>
					</tbody>
				</table>
			</div>

			<div class="table-footer-control">
				<span class="table-pagination-info" id="showingInfo">Showing
					${roleList.size()} role(s)</span>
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
		function filterRoles() {
			var search = document.getElementById("roleSearch").value
					.toLowerCase().trim();
			var status = document.getElementById("statusControl").value;
			var rows = document.getElementById("roleTable").querySelectorAll(
					"tbody tr");
			var count = 0;

			rows.forEach(function(row) {
				if (row.cells.length < 6) {
					return;
				}
				var roleName = row.cells[1].innerText.toLowerCase().trim();
				var roleStatus = row.cells[3].innerText.trim().toUpperCase();
				var searchMatch = roleName.indexOf(search) !== -1;
				var statusMatch = status === "" || roleStatus === status;

				if (searchMatch && statusMatch) {
					row.style.display = "";
					count++;
				} else {
					row.style.display = "none";
				}
			});
			document.getElementById("showingInfo").innerText = "Showing "
					+ count + " role(s)";
		}

		// Enable instant live search as you type, in addition to the button/Enter key
		document.getElementById("roleSearch").addEventListener("input",
				function() {
					filterRoles();
				});

		document.getElementById("roleSearch").addEventListener("keyup",
				function(event) {
					if (event.key === "Enter") {
						filterRoles();
					}
				});

		document.getElementById("statusControl").addEventListener("change",
				function() {
					filterRoles();
				});
	</script>
</body>
</html>