<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Job Detail List</title>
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

<style>
/* Makes headers sticky for both tables inside scrollable containers */
.table-responsive {
	position: relative;
}

.table-custom thead th {
	position: sticky;
	top: 0;
	z-index: 10;
	background-color: #ffffff;
	box-shadow: 0 1px 2px rgba(0, 0, 0, 0.05);
}

/* === LIVE BLINKING INDICATOR STYLES === */
.live-indicator {
	display: inline-flex;
	align-items: center;
	gap: 6px;
	background-color: #ffebee;
	color: #d32f2f;
	padding: 4px 10px;
	border-radius: 20px;
	font-size: 0.75rem;
	font-weight: 600;
	border: 1px solid #ffcdd2;
}

.live-dot {
	width: 8px;
	height: 8px;
	background-color: #d32f2f;
	border-radius: 50%;
	display: inline-block;
	animation: blink-animation 1s infinite ease-in-out;
}

@keyframes blink-animation {
	0% {
		opacity: 1;
		transform: scale(1);
	}
	50% {
		opacity: 0.3;
		transform: scale(0.85);
	}
	100% {
		opacity: 1;
		transform: scale(1);
	}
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
</style>

</head>
<body>
	<!-- Global Loader Overlay Element -->
	<div id="global-loader">
		<div class="spinner-border text-primary" role="status" style="width: 3rem; height: 3rem;">
			<span class="visually-hidden">Loading...</span>
		</div>
	</div>

	<jsp:include page="/WEB-INF/views/pages/sidebar.jsp" />
	<div class="main-wrapper">
		<jsp:include page="/WEB-INF/views/pages/header.jsp" />

		<div class="page-header">
			<div>
				<h1 class="page-title">Job Detail List</h1>

				<!-- Live Blinking Box -->
				<div class="live-indicator">
					<span class="live-dot"></span> LIVE
				</div>
			</div>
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
    action="${pageContext.request.contextPath}/display-JobDetail?mm=display-JobDetail"
    method="POST" id="userForm">

    <div class="table-card-custom">

        <!-- ==================== FIRST TABLE CONTROLS ==================== -->
        <div class="table-header-control">

            <!-- Filter Type Dropdown -->
            <div class="col-lg-2">
                <label class="form-label small text-muted">Filter Field</label> 
                <select class="form-select-custom" id="filterType" name="filterType">
                    <option value="">Select Field</option>
                    <option value="jobId" ${filterType == 'jobId' ? 'selected' : ''}>Job ID</option>
                    <option value="requisitionSlipNo" ${filterType == 'requisitionSlipNo' ? 'selected' : ''}>Requisition Slip No</option>
                    <option value="poNo" ${filterType == 'poNo' ? 'selected' : ''}>PO No</option>
                    <option value="jobStatus" ${filterType == 'jobStatus' ? 'selected' : ''}>Job Status</option>
                    <option value="typeOfJob" ${filterType == 'typeOfJob' ? 'selected' : ''}>Type Of Job</option>
                </select> 
                <small class="text-danger" id="error-filter"></small>
            </div>

            <!-- Search Value Input -->
            <div class="col-lg-2">
                <label class="form-label small text-muted">Search Value</label> 
                <input type="text" class="form-control-custom" id="data" name="data"
                    autocomplete="off" value="${data}" placeholder="Enter search value..."> 
                <small class="text-danger" id="error-data"></small>
            </div>

            <!-- Search Button with Validation & Loader -->
            <div class="col-lg-1">
                <button class="btn-custom btn-custom-primary mt-4" type="button" onclick="filterUsers()">
                    <i class="bi bi-search"></i> Search
                </button>
            </div>

            <!-- Status Radio Buttons with Loader Trigger -->
            <div class="col-lg-4 mt-4 d-flex align-items-center gap-3 ms-4">
                <span class="small fw-semibold text-muted">Status:</span>
				
                <div class="form-check mb-0">
                    <input class="form-check-input" type="radio" name="jobTypeRadio" id="radioAll" value="all"
                        ${empty jobTypeRadio || jobTypeRadio == 'all' ? 'checked="checked"' : ''}
                        onchange="submitWithLoader()">
                    <label class="form-check-label small text-muted fw-semibold" for="radioAll">All</label>
                </div>
				
                <div class="form-check mb-0">
                    <input class="form-check-input" type="radio" name="jobTypeRadio" id="radioHold" value="hold"
                        ${jobTypeRadio == 'hold' ? 'checked="checked"' : ''}
                        onchange="submitWithLoader()">
                    <label class="form-check-label small text-muted fw-semibold" for="radioHold">Hold</label>
                </div>
				
                <div class="form-check mb-0">
                    <input class="form-check-input" type="radio" name="jobTypeRadio" id="radioRegular" value="regular"
                        ${jobTypeRadio == 'regular' ? 'checked="checked"' : ''}
                        onchange="submitWithLoader()">
                    <label class="form-check-label small text-muted fw-semibold" for="radioRegular">Regular</label>
                </div>
            </div>

            <!-- Export Button -->
            <button class="btn-table-action ms-auto mt-4" type="button" onclick="window.location.href='job-detail-excel'">
                <i class="bi bi-file-earmark-arrow-down"></i> Export
            </button>
        </div>

        <!-- ==================== FIRST TABLE ==================== -->
        <!-- ==================== FIRST TABLE ==================== -->
        <div class="table-responsive mb-5" style="height: 320px">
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
                        <th>Hold Reason</th>
                        <th>Sales Person</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${jobDetailList}" var="job" varStatus="loop">
                        <!-- Applies rowStyle dynamically computed from the controller -->
                        <tr style="${job.rowStyle}">
                            <td>${loop.index + 1}</td>
                            <td class="table-user-name">${job.jobId}</td>
                            <td>${job.requisitionSlipNo}</td>
                            <td style="max-width: 180px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;" title="${job.clientName}">
                                ${job.clientName}
                            </td>
                            <td style="max-width: 180px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;" title="${job.jobCategoryName}">
                                ${job.jobCategoryName}
                            </td>
                            <td style="max-width: 180px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;" title="${job.subCategory}">
                                ${job.subCategory}
                            </td>
                            <td>${job.quantity}</td>
                            <td><fmt:formatDate value="${job.jobGivenDateTime}" pattern="dd-MM-yyyy" /></td>
                            <td><fmt:formatDate value="${job.expectedDeliveyDate}" pattern="dd-MM-yyyy" /></td>
                            <td><span class="badge bg-secondary">${job.jobStatus}</span></td>
                            <td>${job.holdReason}</td>
                            <td>${job.salesUserName}</td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty jobDetailList}">
                        <tr>
                            <td colspan="12" class="text-center py-5 text-muted">
                                <i class="bi bi-briefcase" style="font-size: 40px;"></i>
                                <p class="mt-2 mb-0">No job detail records found.</p>
                            </td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>
        
        <!-- ==================== SECOND TABLE CONTROLS (PROCESS DROPDOWN) ==================== -->
        <div class="table-header-control">

            <!-- Process Dropdown with Loader Trigger -->
            <div class="col-lg-4">
                <label class="form-label small text-muted">Select Process</label>
            
                <select class="form-select-custom"
                        id="processName"
                        name="processName"
                        onchange="submitWithLoader()">
            
                    <option value="">Select Process</option>
            
                    <c:forEach items="${processNames}" var="process">
                        <option value="${process}"
                            <c:if test="${fn:toUpperCase(selectedProcess) eq fn:toUpperCase(process)}">
                                selected="selected"
                            </c:if>>
                            ${process}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <!-- Export Button -->
            <button class="btn-table-action ms-auto mt-4" type="button" onclick="window.location.href='job-detail-excel'">
                <i class="bi bi-file-earmark-arrow-down"></i> Export
            </button>
        </div>

        <!-- ==================== SECOND TABLE ==================== -->
        <div class="table-responsive" style="height: 320px">
            <table class="table-custom align-middle">
                <thead>
                    <tr>
                        <th>Sr.No</th>
                        <th>Job ID</th>
                        <th>RequisitionSlipNo</th>
                        <th>Job Category Name</th>
                        <th>Job Sub Category</th>
                        <th>Client Name</th>
                        <th>Quantity</th>
                        <th>Process Name</th>
                        <th>Sub Process Name</th>
                        <th>Machine Name</th>
                        <th>Start Date</th>
                        <th>End Date</th>
                        <th>Pending Qty</th>
                        <th>Requistion Print</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${departmentwiseList}" var="plan" varStatus="loop">
                        <tr>
                            <td>${plan.serialNo}</td>
                            <td>${plan.jobId}</td>
                            <td>${plan.requisitionSlipNo}</td>
                            <td style="max-width: 180px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;" title="${plan.jobCategoryName}">${plan.jobCategoryName}</td>
                            <td style="max-width: 180px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;" title="${plan.jobSubCategory}">${plan.jobSubCategory}</td>
                            <td style="max-width: 180px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;" title="${plan.clientName}">${plan.clientName}</td>
                            <td>${plan.quantity}</td>
                            <td>${plan.processName}</td>
                            <td>${plan.subProcessName}</td>
                            <td>${plan.machineName}</td>
                            <td>${plan.planDate}</td>
                            <td>${plan.planDate}</td>
                            <td>${plan.planQuantity}</td>
                            <td>
                                <a href="javascript:void(0);" title="View PDF" style="color: #dc3545; font-size: 20px;"> 
                                    <i class="bi bi-file-earmark-pdf-fill"></i>
                                </a>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty departmentwiseList}">
                        <tr>
                            <td colspan="14" class="text-center py-5 text-muted">
                                No department-wise planning records found for <strong>${selectedProcess}</strong>.
                            </td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>

    </div>
</form:form>
 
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
			const filterType = document.getElementById('filterType').value.trim();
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