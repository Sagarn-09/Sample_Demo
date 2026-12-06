<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Role Menu Access</title>

<!-- SEO & Metadata -->
<meta name="description" content="Printography">
<meta name="author" content="Printography">

<!-- Favicon -->
<link rel="icon" type="image/png"
	href="${pageContext.request.contextPath}/assets/images/fevicon.png">

<!-- Local Stylesheets (100% Offline Compatible) -->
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

<body onload="body_onload();">

	<!-- Sidebar Component -->
	<jsp:include page="/WEB-INF/views/pages/sidebar.jsp" />

	<div class="main-wrapper">
		<!-- Header Component -->
		<jsp:include page="/WEB-INF/views/pages/header.jsp" />

		<!-- START: Page Header Banner -->
		<div class="page-header">
			<div>
				<h1 class="page-title">Role Menu Access</h1>
				<p class="page-subtitle">Configure module permissions,
					navigation rights, and access limits per role.</p>
			</div>
			<nav aria-label="breadcrumb">
				<ol class="breadcrumb mb-0">
					<li class="breadcrumb-item"><a
						href="${pageContext.request.contextPath}/home"
						class="text-decoration-none text-muted-green">Home</a></li>
					<li class="breadcrumb-item text-muted-green">Role</li>
					<li class="breadcrumb-item active text-main" aria-current="page">Role
						Menu Access</li>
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

		<!-- START: Spring Form Wrapper -->
		<form:form modelAttribute="roleMenu"
			action="${pageContext.request.contextPath}/save-role-menu-access?mm=role-menu-access"
			method="POST" id="myform" onsubmit="return roleMenuForm()">

			<form:hidden path="modeRequest" id="modeRequest" />

			<!-- START: Role Selection Card with Example Hints -->
			<div class="card border-light shadow-sm p-4 mb-4">
				<div class="row align-items-end g-3">
					<div class="col-12 col-md-5">
						<label for="roleId" class="form-label-custom">Select
							System Role <span class="text-danger">*</span>
						</label>
						<form:select path="roleId" id="roleId" class="form-select-custom"
							onchange="getListByRole()">
							<form:option value="" label="Choose a role..." />
							<c:forEach items="${roleList}" var="r">
								<form:option value="${r.id}" label="${r.roleName}" />
							</c:forEach>
						</form:select>
						<div class="form-text">Example: Admin, Manager, Cashier,
							Operator.</div>
						<small class="text-danger d-block mt-1" id="error-roleId"></small>
					</div>

					<div class="col-12 col-md-7 text-md-end">
						<button type="submit" class="btn-custom btn-custom-primary">
							<i class="bi bi-shield-check me-1"></i> Save Role Permissions
						</button>
					</div>
				</div>
			</div>
			<!-- END: Role Selection Card -->

			<!-- START: Permissions Table Component -->
			<div class="table-card-custom">
				<div class="table-responsive">
					<table class="table-custom align-middle" id="roleTable">
						<thead>
							<tr>
								<th style="width: 60px;">ID</th>
								<th>Menu Name</th>
								<th class="text-center">Display <a
									href="javascript:toggleDisplay(${menuParents.size()});"
									class="text-decoration-none small ms-1">(All)</a></th>
								<th class="text-center">Insert <a
									href="javascript:toggleInsert(${menuParents.size()});"
									class="text-decoration-none small ms-1">(All)</a></th>
								<th class="text-center">Modify <a
									href="javascript:toggleModify(${menuParents.size()});"
									class="text-decoration-none small ms-1">(All)</a></th>
								<th class="text-center">Disable <a
									href="javascript:toggleDisable(${menuParents.size()});"
									class="text-decoration-none small ms-1">(All)</a></th>
								<th class="text-center">Active <a
									href="javascript:toggleActive(${menuParents.size()});"
									class="text-decoration-none small ms-1">(All)</a></th>
							</tr>
						</thead>
						<tbody>
							<c:if test="${not empty menuParents}">
								<c:set var="count" value="0" scope="page" />
								<c:forEach items="${menuParents}" var="menu" varStatus="loop">
									<tr>
										<td>${loop.index + 1}</td>
										<td class="fw-medium"><c:out value="${menu.menuName}" />
										</td>

										<td class="text-center"><label class="checkboxs mb-0">
												<form:checkbox path="insertList[${count}].displayRecord"
													id="insertList${count}.displayRecord" /> <span
												class="checkmarks"></span>
										</label></td>
										<td class="text-center"><label class="checkboxs mb-0">
												<form:checkbox path="insertList[${count}].insertRecord"
													id="insertList${count}.insertRecord" /> <span
												class="checkmarks"></span>
										</label></td>
										<td class="text-center"><label class="checkboxs mb-0">
												<form:checkbox path="insertList[${count}].updateRecord"
													id="insertList${count}.updateRecord" /> <span
												class="checkmarks"></span>
										</label></td>
										<td class="text-center"><label class="checkboxs mb-0">
												<form:checkbox path="insertList[${count}].disableRecord"
													id="insertList${count}.disableRecord" /> <span
												class="checkmarks"></span>
										</label></td>
										<td class="text-center"><label class="checkboxs mb-0">
												<form:checkbox path="insertList[${count}].active"
													id="insertList${count}.active" /> <span class="checkmarks"></span>
										</label></td>
									</tr>
									<form:hidden path="insertList[${count}].id"
										value="${menu.id}" />
									<c:set var="count" value="${count + 1}" scope="page" />
								</c:forEach>
							</c:if>

							<c:if test="${empty menuParents}">
								<tr>
									<td colspan="7" class="text-center py-5">
										<div class="text-muted">
											<i class="bi bi-shield-x" style="font-size: 45px;"></i>
											<h6 class="mt-3">No Menus Available</h6>
											<p class="mb-3">Please choose a system role above to view
												or load menu permission items.</p>
										</div>
									</td>
								</tr>
							</c:if>
						</tbody>
					</table>
				</div>

				<div class="table-footer-control">
					<span class="table-pagination-info" id="showingInfo">
						Showing total ${not empty menuParents ? menuParents.size() : 0} menu
						record(s) </span>
				</div>
			</div>
			<!-- END: Permissions Table Component -->

		</form:form>
		<!-- END: Spring Form Wrapper -->

		<!-- Footer Component -->
		<jsp:include page="/WEB-INF/views/pages/footer.jsp" />
	</div>

	<!-- Core Libraries & Scripts -->
	<script
		src="${pageContext.request.contextPath}/assets/libs/bootstrap/js/bootstrap.bundle.min.js"></script>
	<script
		src="${pageContext.request.contextPath}/assets/libs/apexcharts/apexcharts.min.js"></script>
	<script
		src="${pageContext.request.contextPath}/assets/libs/flatpickr/flatpickr.min.js"></script>
	<script src="${pageContext.request.contextPath}/assets/js/dashboard.js"></script>

	<!-- Custom Client Script & Handlers -->
	<script type="text/javascript">
		function roleMenuForm() {
			let isValid = true;
			document.getElementById('error-roleId').innerText = "";

			var roleIdField = document.getElementById('roleId');
			if (!roleIdField.value || roleIdField.value <= 0) {
				document.getElementById('error-roleId').innerText = "Please select a valid role before submission.";
				roleIdField.focus();
				isValid = false;
			}

			if (isValid) {
				return confirm("Are you sure you want to update module permissions for this role?");
			}
			return false;
		}

		function getListByRole() {
			var modeReq = document.getElementById('modeRequest');
			if (modeReq)
				modeReq.value = "getRollIdList";
			document.getElementById('myform').action = '${pageContext.request.contextPath}/role-menu-access?mm=role-menu-access';
			document.getElementById('myform').submit();
		}

		function toggleDisplay(count) {
			for (var i = 0; i < count; i++) {
				var cb = document.getElementById('insertList' + i
						+ '.displayRecord');
				if (cb)
					cb.checked = !cb.checked;
			}
		}
		function toggleInsert(count) {
			for (var i = 0; i < count; i++) {
				var cb = document.getElementById('insertList' + i
						+ '.insertRecord');
				if (cb)
					cb.checked = !cb.checked;
			}
		}
		function toggleModify(count) {
			for (var i = 0; i < count; i++) {
				var cb = document.getElementById('insertList' + i
						+ '.updateRecord');
				if (cb)
					cb.checked = !cb.checked;
			}
		}
		function toggleDisable(count) {
			for (var i = 0; i < count; i++) {
				var cb = document.getElementById('insertList' + i
						+ '.disableRecord');
				if (cb)
					cb.checked = !cb.checked;
			}
		}
		function toggleActive(count) {
			for (var i = 0; i < count; i++) {
				var cb = document.getElementById('insertList' + i + '.active');
				if (cb)
					cb.checked = !cb.checked;
			}
		}

		function body_onload() {
			<c:if test="${not empty menuParents}">
			var i = 0;
			<c:forEach items="${menuParents}" var="menu">
			var cb;

			cb = document.getElementById('insertList' + i + '.disableRecord');
			if (cb) {
				cb.checked = ('${menu.disableRecord}' === 'true');
			}

			cb = document.getElementById('insertList' + i + '.insertRecord');
			if (cb) {
				cb.checked = ('${menu.insertRecord}' === 'true');
			}

			cb = document.getElementById('insertList' + i + '.updateRecord');
			if (cb) {
				cb.checked = ('${menu.updateRecord}' === 'true');
			}

			cb = document.getElementById('insertList' + i + '.displayRecord');
			if (cb) {
				cb.checked = ('${menu.displayRecord}' === 'true');
			}

			cb = document.getElementById('insertList' + i + '.active');
			if (cb) {
				cb.checked = ('${menu.active}' === 'true');
			}

			i++;
			</c:forEach>
			</c:if>
		}
	</script>
</body>
</html>