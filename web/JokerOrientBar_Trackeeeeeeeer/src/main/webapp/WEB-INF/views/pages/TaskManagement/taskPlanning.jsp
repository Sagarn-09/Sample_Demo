<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<!DOCTYPE html>
<html lang="en">

<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Task_Planning</title>

<!-- SEO Optimization -->
<meta name="description" content="Dashboard - Printography">
<meta name="author" content="Printography">

<!-- Favicon -->
<link rel="icon" type="image/png" href="assets/images/fevicon.png">

<!-- Local Third-Party Libraries (100% Offline Compatible) -->
<link rel="stylesheet"
	href="assets/libs/bootstrap/css/bootstrap.min.css">
<link rel="stylesheet"
	href="assets/libs/bootstrap-icons/bootstrap-icons.css">
<link rel="stylesheet" href="assets/libs/apexcharts/apexcharts.css">
<link rel="stylesheet" href="assets/libs/flatpickr/flatpickr.min.css">

<!-- Main Design System & Custom Stylesheet -->
<link rel="stylesheet" href="assets/css/main.css">

<style>
/* Makes headers sticky for both tables inside scrollable containers */
.table-responsive {
	position: relative;
}

.table-custom thead th {
	position: sticky;
	top: 0;
	z-index: 10;
	background-color: #f8f9fa !important;
	color: #333;
	font-weight: 600;
	border-bottom: 2px solid #dee2e6 !important;
	box-shadow: 0 1px 2px rgba(0, 0, 0, 0.05);
}

/* Proper Table Borders & Alignment */
.table-custom {
	width: 100%;
	margin-bottom: 0;
	border-collapse: collapse;
}

.table-custom th, .table-custom td {
	padding: 6px 10px;
	border: 1px solid #dee2e6 !important;
	vertical-align: middle;
}

.table-custom tbody tr:nth-child(even) {
	background-color: #fdfdfe;
}

.table-custom tbody tr:hover {
	background-color: #f1f3f5;
}

/* Spacing between sections / tables and card controls */
.section-spacer {
	margin-top: 2.5rem;
	padding-top: 1.5rem;
	border-top: 1px dashed #dee2e6;
}

/* === GLOBAL LOADER OVERLAY STYLES === */
#global-loader {
	display: none;
	position: fixed;
	top: 0;
	left: 0;
	width: 100%;
	height: 100%;
	background: rgba(255, 255, 255, 0.7);
	z-index: 9999;
	justify-content: center;
	align-items: center;
}

.table-custom tbody tr.row-inprocess, .table-custom tbody tr.row-inprocess td
	{
	color: var(--bs-primary, #0d6efd) !important;
	font-weight: 700 !important;
}

.table-custom tbody tr.row-pending, .table-custom tbody tr.row-pending td
	{
	color: var(--bs-danger, #dc3545) !important;
	font-weight: 700 !important;
}

.table-custom tbody tr.row-done, .table-custom tbody tr.row-done td {
	color: var(--bs-success, #198754) !important;
	font-weight: 700 !important;
}

.table-custom tbody tr.row-delayed, .table-custom tbody tr.row-delayed td
	{
	color: #8B4513 !important;
	font-weight: 700 !important;
}
</style>

</head>

<body>

	<!-- Global Loader Overlay Element -->
	<div id="global-loader">
		<div class="spinner-border text-primary" role="status"
			style="width: 3rem; height: 3rem;">
			<span class="visually-hidden">Loading...</span>
		</div>
	</div>

	<!-- Include Separated Sidebar Component -->
	<%-- <jsp:include page="/WEB-INF/views/pages/sidebar.jsp" /> --%>

	<!-- ==========================================
         START: Main Content Area
         ========================================== -->
	<div class="main-wrapper">

		<!-- Include Separated Header Component -->
		<jsp:include page="/WEB-INF/views/pages/header.jsp" />

		<!-- START: Dashboard Header Banner -->
		<div class="page-header">
			<div>
				<h1 class="page-title">Task Planning</h1>
			</div>
		</div>
		<!-- END: Dashboard Header Banner -->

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

		<form:form
			action="${pageContext.request.contextPath}/task-planning?mm=task-planning"
			method="POST" id="userForm">


			<div class="card shadow-sm mb-4">
				<div class="card-body p-0">

					<!-- 	<div class="table-card-custom">
 -->
					<!-- ==================== FIRST TABLE CONTROLS & LEGEND ==================== -->
					<div
						class="table-header-control p-3 bg-light border-bottom mb-3 d-flex flex-wrap gap-5 align-items-center">
						<span class="fw-bold text-primary">* In Process Jobs</span> <span
							class="fw-bold text-danger">* Planning Pending Jobs</span> <span
							class="fw-bold text-success">* Planning Done Jobs</span> <span
							class="fw-bold" style="color: #8B4513;">* Delayed Jobs</span>
					</div>

					<!-- ==================== FIRST TABLE ==================== -->
					<!-- Height increased further to 600px -->
					<div class="table-responsive mb-5" style="height: 500px;">
						<table class="table-custom align-middle">
							<thead>
								<tr>
									<th>Sr.No</th>
									<th>Job ID</th>
									<th>RequisitionSlipNo</th>
									<th>Client Name</th>
									<th>Job Category Name</th>
									<th>Sub Category</th>
									<th>Quantity</th>
									<th>Job Given Date</th>
									<th>Expected Delivery Date</th>
									<th>Job Status</th>
									<th>Sales Person</th>
									<th>Incharge Name</th>
								</tr>
							</thead>
							<tbody>
								<%-- <c:forEach items="${jobDetailList}" var="job" varStatus="loop">
								<tr style="${job.rowStyle}">
									<td>${loop.index + 1}</td>
									<td>${job.jobId}</td>
									<td>${job.requisitionSlipNo}</td>
									<td
										style="max-width: 180px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;"
										title="${job.clientName}">${job.clientName}</td>
									<td
										style="max-width: 180px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;"
										title="${job.jobCategoryName}">${job.jobCategoryName}</td>
									<td
										style="max-width: 180px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;"
										title="${job.subCategory}">${job.subCategory}</td>
									<td>${job.quantity}</td>
									<td><fmt:formatDate value="${job.jobGivenDateTime}"
											pattern="dd-MMM-yyyy" /></td>
									<td><fmt:formatDate value="${job.expectedDeliveyDate}"
											pattern="dd-MMM-yyyy" /></td>
									<td>${job.jobStatus}</td>
									<td>${job.salesUserName}</td>
									<td>${job.inchargeUserName}</td>
								</tr>
							</c:forEach> --%>

								<c:forEach items="${jobDetailList}" var="job" varStatus="loop">
									<tr class="${job.rowStyle}">
										<td>${loop.index + 1}</td>
										<td>${job.jobId}</td>
										<td>${job.requisitionSlipNo}</td>
										<td
											style="max-width: 180px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;"
											title="${job.clientName}">${job.clientName}</td>
										<td
											style="max-width: 180px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;"
											title="${job.jobCategoryName}">${job.jobCategoryName}</td>
										<td
											style="max-width: 180px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;"
											title="${job.subCategory}">${job.subCategory}</td>
										<td>${job.quantity}</td>
										<td><fmt:formatDate value="${job.jobGivenDateTime}"
												pattern="dd-MM-yyyy" /></td>
										<td><fmt:formatDate value="${job.expectedDeliveyDate}"
												pattern="dd-MM-yyyy" /></td>
										<td>${job.jobStatus}</td>
										<td>${job.salesUserName}</td>
										<td>${job.inchargeUserName}</td>
									</tr>
								</c:forEach>

								<c:if test="${empty jobDetailList}">
									<tr>
										<td colspan="12" class="text-center py-5 text-muted"><i
											class="bi bi-briefcase" style="font-size: 40px;"></i>
											<p class="mt-2 mb-0">No job detail records found.</p></td>
									</tr>
								</c:if>
							</tbody>
						</table>
					</div>

				</div>
			</div>
		</form:form>

		<!-- Include Separated Footer Component -->
		<jsp:include page="/WEB-INF/views/pages/footer.jsp" />

	</div>

	<script type="text/javascript">
		// Helper function to show loader and submit form
		function submitWithLoader() {
			const loader = document.getElementById("global-loader");
			if (loader) {
				loader.style.display = "flex";
			}
			document.getElementById('userForm').submit();
		}

		// Filter validation function for Search button
		function filterUsers() {
			const filterType = document.getElementById('filterType').value
					.trim();
			const data = document.getElementById('data').value.trim();

			// Clear previous errors safely
			document.getElementById('error-filter').innerText = "";
			document.getElementById('error-data').innerText = "";

			// Validation: If filter type is selected, search value must be entered
			if (filterType !== "" && !data) {
				document.getElementById('error-data').innerText = "Please enter a search value.";
				return false;
			}
			// Validation: If search value is entered, filter type must be selected
			if (filterType === "" && data) {
				document.getElementById('error-filter').innerText = "Please select a filter field.";
				return false;
			}

			// Show loader and submit
			const loader = document.getElementById("global-loader");
			if (loader) {
				loader.style.display = "flex";
			}

			document.getElementById('userForm').submit();
			return true;
		}
	</script>

	<script type="text/javascript">
	function exportJobDetailExcel() {
	    const filterType = document.getElementById('filterType').value;
	    const data = document.getElementById('data').value;
	    
	    // Get the currently selected radio button for job status
	    let jobTypeRadio = 'all';
	    const radios = document.getElementsByName('jobTypeRadio');
	    for (const radio of radios) {
	        if (radio.checked) {
	            jobTypeRadio = radio.value;
	            break;
	        }
	    }

	    // Build the query string and trigger download
	    const url = `jobDetail-excel?filterType=\${encodeURIComponent(filterType)}&data=\${encodeURIComponent(data)}&jobTypeRadio=\${encodeURIComponent(jobTypeRadio)}`;
	    window.location.href = url;
	}
	</script>

	<script type="text/javascript">
    function exportDepartmentwiseExcel() {
    const processName = document.getElementById('processName').value;
    
    // Build query string and trigger download for second table
    const url = `departmentwise-excel?processName=\${encodeURIComponent(processName)}`;
    window.location.href = url;
 }
</script>

	<!-- <script type="text/javascript">
		// Auto-refresh scheduler (e.g., every 30 seconds = 30000 ms)
		const REFRESH_INTERVAL_MS = 60000 * 5; 

		function startAutoRefresh() {
			setInterval(function() {
				const activeElement = document.activeElement;
				if (activeElement && activeElement.id === 'data') {
					return; // Skip this tick if user is searching
				}
				submitWithLoader();
			}, REFRESH_INTERVAL_MS);
		}

		// Initialize auto-refresh when the window loads
		window.onload = function() {
			startAutoRefresh();
		};
	</script> -->

	<!-- Local Third-Party Libraries Script dependencies -->
	<script src="assets/libs/bootstrap/js/bootstrap.bundle.min.js"></script>
	<script src="assets/libs/apexcharts/apexcharts.min.js"></script>
	<script src="assets/libs/flatpickr/flatpickr.min.js"></script>

	<!-- Local dashboard interactions controller -->
	<script src="assets/js/dashboard.js"></script>

</body>

</html>