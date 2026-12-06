<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Student List</title>
<link rel="icon" type="image/png"
	href="${pageContext.request.contextPath}/assets/images/fevicon.png">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/libs/bootstrap/css/bootstrap.min.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/libs/bootstrap-icons/bootstrap-icons.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/main.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/libs/flatpickr/flatpickr.min.css">
</head>
<body>
	<jsp:include page="/WEB-INF/views/pages/sidebar.jsp" />
	<div class="main-wrapper">
		<jsp:include page="/WEB-INF/views/pages/header.jsp" />

		<div class="page-header">
			<div>
				<h1 class="page-title">Student List</h1>
				<p class="page-subtitle">Manage registered candidates,
					certificates, and marksheets.</p>
			</div>
			<nav aria-label="breadcrumb">
				<ol class="breadcrumb mb-0">
					<li class="breadcrumb-item"><a
						href="${pageContext.request.contextPath}/home"
						class="text-decoration-none text-muted-green">Home</a></li>
					<li class="breadcrumb-item text-muted-green">Student</li>
					<li class="breadcrumb-item active text-main" aria-current="page">
						Student List</li>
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

		<form:form
			action="${pageContext.request.contextPath}/display-student?mm=display-student"
			method="POST" id="userForm">

			<div class="table-card-custom">

				<!-- Header Controls -->
				<div class="table-header-control">

					<!-- Filter Type Dropdown -->
					<div class="col-lg-2">
						<label class="form-label small text-muted">Filter Field</label> <select
							class="form-select-custom" id="filterType" name="filterType">
							<option value="">Select Field</option>
							<option value="serialNumber"
								${param.filterType == 'serialNumber' ? 'selected' : ''}>Serial
								Number</option>
							<option value="name"
								${param.filterType == 'name' ? 'selected' : ''}>Name</option>
							<option value="email"
								${param.filterType == 'email' ? 'selected' : ''}>Email</option>
							<option value="mobileNo"
								${param.filterType == 'mobileNo' ? 'selected' : ''}>Mobile
								No</option>
						</select> <small class="text-danger" id="error-filter"></small>
					</div>

					<!-- Search Value Input -->
					<div class="col-lg-2">
						<label class="form-label small text-muted">Search Value</label> <input
							type="text" class="form-control-custom" id="data" name="data"
							autocomplete="off" value="${param.data}"
							placeholder="Enter search value..."> <small
							class="text-danger" id="error-data"></small>
					</div>

					<!-- Active Status Dropdown -->
					<%-- <div class="col-lg-2">
						<label class="form-label small text-muted">Status</label> <select
							class="form-select-custom" id="active" name="active">
							<option value="">All Status</option>
							<option value="true" ${param.active == 'true' ? 'selected' : ''}>Active</option>
							<option value="false"
								${param.active == 'false' ? 'selected' : ''}>Inactive</option>
						</select> <small class="text-danger" id="error-active"></small>
					</div> --%>

					<!-- From Date Input -->
					<div class="col-lg-2">
						<label class="form-label small text-muted">From Date</label>
						<fmt:formatDate pattern="dd-MM-yyyy" value="${bean.fromDate}"
							var="formattedFromDate" />
						<div class="input-groupicon">
							<input type="text" class="form-control-custom datetimepicker"
								id="fromDate" name="fromDate" value="${formattedFromDate}"
								autocomplete="off" placeholder="From Date" />
						</div>
						<small class="text-danger" id="error-fromDate"></small>
					</div>

					<!-- To Date Input -->
					<div class="col-lg-2">
						<label class="form-label small text-muted">To Date</label>
						<fmt:formatDate pattern="dd-MM-yyyy" value="${bean.toDate}"
							var="formattedToDate" />
						<div class="input-groupicon">
							<input type="text" class="form-control-custom datetimepicker"
								id="toDate" name="toDate" value="${formattedToDate}"
								autocomplete="off" placeholder="To Date" />
						</div>
						<small class="text-danger" id="error-toDate"></small>
					</div>

					<!-- Search Button -->
					<div class="col-lg-1">
						<button class="btn-custom btn-custom-primary mt-4" type="button"
							onclick="filterUsers()">
							<i class="bi bi-search"></i> Search
						</button>
					</div>

					<!-- Export Button pushed to the far right using ms-auto -->
					<button class="btn-table-action ms-auto mt-4" type="button"
						onclick="window.location.href='student-excel'">
						<i class="bi bi-file-earmark-arrow-down"></i> Export
					</button>
				</div>

				<div class="table-responsive">
					<table class="table-custom align-middle">
						<thead>
							<tr>
								<th>ID</th>
								<th>Serial Number</th>
								<th>Student Name</th>
								<th>Email</th>
								<th>Mobile</th>
								<th>Uploaded On</th>
								<th class="text-center">Action</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach items="${studentList}" var="student" varStatus="loop">
								<tr>
									<td>${loop.index + 1}</td>
									<td class="table-user-name">${student.serialNumber}</td>
									<td class="fw-medium">${student.name}</td>
									<td>${student.email}</td>
									<td>${student.mobileNo}</td>
									<td><fmt:formatDate value="${student.createdOn}"
											pattern="dd-MM-yyyy HH:mm" /></td>
									<td class="text-center"><c:if
											test="${sessionScope.menuMasterUser.containsKey('Student') && sessionScope.menuMasterUser['Student'].updateRecord == true}">
											<a
												href="${pageContext.request.contextPath}/edit-student?mm=edit-student&id=${student.id}"
												class="table-btn-action me-2" title="Edit row"> <i
												class="bi bi-pencil"></i>
											</a>
										</c:if> <a
										href="${pageContext.request.contextPath}/view-student?mm=view-student&id=${student.id}"
										class="btn btn-sm btn-outline-primary" title="View Details">
											<i class="bi bi-eye"></i>
									</a></td>
								</tr>
							</c:forEach>
							<c:if test="${empty studentList}">
								<tr>
									<td colspan="6" class="text-center py-5 text-muted"><i
										class="bi bi-people" style="font-size: 40px;"></i>
										<p class="mt-2 mb-0">No student records found.</p></td>
								</tr>
							</c:if>
						</tbody>
					</table>
				</div>

				<!-- Footer Controls / Custom Template Pagination -->
				<c:if test="${counts > 0}">
					<c:set var="pageSize" value="10" />
					<c:set var="totalPages"
						value="${(counts + pageSize - 1) / pageSize}" />
					<c:set var="currentPage" value="${empty param.id ? 1 : param.id}" />

					<c:set var="startEntry" value="${(currentPage - 1) * pageSize + 1}" />
					<c:set var="endEntry"
						value="${currentPage * pageSize > counts ? counts : currentPage * pageSize}" />

					<c:set var="filterParams" value="" />
					<c:forEach var="entry" items="${pageContext.request.parameterMap}">
						<c:set var="paramName" value="${entry.key}" />
						<c:if test="${paramName != 'id' && paramName != 'mm'}">
							<c:set var="filterParams"
								value="${filterParams}&${paramName}=${entry.value[0]}" />
						</c:if>
					</c:forEach>

					<div class="table-footer-control">
						<span class="table-pagination-info">Showing ${startEntry}
							to ${endEntry} of ${counts} entries</span>
						<nav aria-label="Page navigation">
							<ul class="pagination mb-0 gap-1">
								<!-- Previous Page -->
								<li class="page-item ${currentPage <= 1 ? 'disabled' : ''}">
									<a class="page-link border-0"
									href="display-student?mm=display-student&id=${currentPage - 1}${filterParams}">
										<i class="bi bi-chevron-left"></i>
								</a>
								</li>

								<!-- Page Numbers Loop -->
								<c:forEach var="i" begin="1" end="${totalPages}">
									<c:if
										test="${i == 1 || i == totalPages || (i >= currentPage - 2 && i <= currentPage + 2)}">
										<li class="page-item ${currentPage == i ? 'active' : ''}">
											<a class="page-link border-0"
											href="display-student?mm=display-student&id=${i}${filterParams}">${i}</a>
										</li>
									</c:if>
								</c:forEach>

								<!-- Next Page -->
								<li
									class="page-item ${currentPage >= totalPages ? 'disabled' : ''}">
									<a class="page-link border-0"
									href="display-student?mm=display-student&id=${currentPage + 1}${filterParams}">
										<i class="bi bi-chevron-right"></i>
								</a>
								</li>
							</ul>
						</nav>
					</div>
				</c:if>

			</div>
		</form:form>

		<jsp:include page="/WEB-INF/views/pages/footer.jsp" />

	</div>

	<script type="text/javascript">
		document.addEventListener("DOMContentLoaded", function() {
			flatpickr(".datetimepicker", {
				dateFormat : "d-m-Y",
				allowInput : true
			});
		});

		function filterUsers() {
			const filterType = document.getElementById('filterType').value
					.trim();
			const data = document.getElementById('data').value.trim();
			const fromDate = document.getElementById('fromDate').value.trim();
			const toDate = document.getElementById('toDate').value.trim();

			// Clear previous errors safely
			document.getElementById('error-filter').innerText = "";
			document.getElementById('error-data').innerText = "";
			document.getElementById('error-fromDate').innerText = "";
			document.getElementById('error-toDate').innerText = "";

			// FilterType & Data validation
			if (filterType !== "" && !data) {
				document.getElementById('error-data').innerText = "Please enter a value when a Filter Type is selected.";
				return false;
			}
			if (filterType === "" && data) {
				document.getElementById('error-filter').innerText = "Please select a Filter Type when entering data.";
				return false;
			}

			if ((fromDate && !toDate) || (!fromDate && toDate)) {
				if (!fromDate)
					document.getElementById('error-fromDate').innerText = "Please select From Date.";
				if (!toDate)
					document.getElementById('error-toDate').innerText = "Please select To Date.";
				return false;
			}

			if (fromDate && toDate) {
				const from = new Date(fromDate);
				const to = new Date(toDate);

				if (from > to) {
					document.getElementById('error-toDate').innerText = "To Date must be greater than or equal to From Date.";
					return false;
				}
			}

			const loader = document.getElementById("global-loader");
			if (loader) {
				loader.style.display = "flex";
				loader.style.backgroundColor = "rgba(255, 255, 255, 0.7)";
			}

			// Submit the form programmatically when validations pass
			document.getElementById('userForm').submit();
			return true;
		}
	</script>

	<!-- Local Third-Party Libraries Script dependencies -->
	<script
		src="${pageContext.request.contextPath}/assets/libs/bootstrap/js/bootstrap.bundle.min.js"></script>
	<script
		src="${pageContext.request.contextPath}/assets/libs/apexcharts/apexcharts.min.js"></script>
	<script
		src="${pageContext.request.contextPath}/assets/libs/flatpickr/flatpickr.min.js"></script>

	<!-- Local dashboard interactions controller -->
	<script src="${pageContext.request.contextPath}/assets/js/dashboard.js"></script>
</body>
</html>