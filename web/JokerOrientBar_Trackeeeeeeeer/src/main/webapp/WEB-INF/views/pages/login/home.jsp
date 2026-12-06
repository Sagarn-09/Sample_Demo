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
<title>Dashboard</title>

<!-- SEO Optimization -->
<meta name="description" content="Dashboard - Printography">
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

<style>
.dashboard-scroll-box {
	position: relative;
	height: 320px;
	overflow-y: auto !important;
	overflow-x: auto !important;
	padding: 0 1rem 1rem 1rem;
}

.table-custom {
	width: 100%;
	margin-bottom: 0;
	border-collapse: separate !important;
	border-spacing: 0 !important;
}

.table-custom thead th {
	position: sticky !important;
	top: 0 !important;
	z-index: 25 !important;
	background-color: #f8f9fa !important;
	color: #333;
	font-weight: 600;
	border-top: 1px solid #dee2e6 !important;
	border-bottom: 2px solid #dee2e6 !important;
	border-right: 1px solid #dee2e6 !important;
	box-shadow: 0 2px 3px rgba(0, 0, 0, 0.06);
	white-space: nowrap;
}

.table-custom thead th:first-child {
	border-left: 1px solid #dee2e6 !important;
}

.table-custom tbody td {
	position: relative;
	z-index: 1;
	padding: 6px 10px;
	border-bottom: 1px solid #dee2e6 !important;
	border-right: 1px solid #dee2e6 !important;
	vertical-align: middle;
}

.table-custom tbody td:first-child {
	border-left: 1px solid #dee2e6 !important;
}

/* Keep opaque background on body rows so scrolled rows never show through sticky header */
.table-custom tbody tr {
	background-color: #ffffff;
}

.table-custom tbody tr:nth-child(even) {
	background-color: #fdfdfe;
}

.table-custom tbody tr:hover {
	background-color: #f1f3f5;
}

/* Prevent native text-selection callout on mobile long-press */
.table-custom tbody tr[data-job-id] {
	-webkit-user-select: none;
	user-select: none;
	-webkit-touch-callout: none;
}

#rowContextMenu {
	position: fixed !important;
	z-index: 100000 !important;
	min-width: 160px;
}

.section-spacer {
	margin-top: 2.5rem;
	padding-top: 1.5rem;
	border-top: 1px dashed #dee2e6;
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
		<div class="spinner-border text-primary" role="status"
			style="width: 3rem; height: 3rem;">
			<span class="visually-hidden">Loading...</span>
		</div>
	</div>

	<!-- Right-Click / Long-Press Context Menu for First Table Rows -->
	<ul class="dropdown-menu shadow" id="rowContextMenu"
		style="display: none;">
		<li>
			<button class="dropdown-item" type="button"
				ontouchstart="event.stopPropagation();"
				onclick="handleRowAction('modify')">
				<i class="bi bi-pencil-square me-2 text-primary"></i>Modify
			</button>
		</li>
		<li>
			<button class="dropdown-item" type="button"
				ontouchstart="event.stopPropagation();"
				onclick="handleRowAction('delete')">
				<i class="bi bi-trash me-2 text-danger"></i>Delete
			</button>
		</li>
		<li>
			<button class="dropdown-item" type="button" id="menuHoldResumeBtn"
				data-action="hold"
				ontouchstart="event.stopPropagation();"
				onclick="handleRowAction(this.getAttribute('data-action') || 'hold')">
				<i class="bi bi-pause-circle me-2 text-warning" id="menuHoldResumeIcon"></i>
				<span id="menuHoldResumeLabel">Hold</span>
			</button>
		</li>
	</ul>

	<!-- Hold Job Confirmation Modal (Yes / No) -->
	<div class="modal fade" id="holdConfirmModal" tabindex="-1"
		aria-labelledby="holdConfirmModalLabel" aria-hidden="true">
		<div class="modal-dialog modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="holdConfirmModalLabel">
						<i class="bi bi-pause-circle-fill text-warning me-2"></i>Confirm Hold
					</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<p class="mb-1 fw-semibold">Are you sure? You want to hold this job?</p>
					<p class="text-muted small mb-0" id="holdConfirmJobInfo"></p>
				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-secondary"
						data-bs-dismiss="modal">No</button>
					<button type="button" class="btn btn-warning"
						onclick="confirmHoldJob()">Yes</button>
				</div>
			</div>
		</div>
	</div>

	<!-- Resume Job Confirmation Modal (Yes / No) -->
	<div class="modal fade" id="resumeConfirmModal" tabindex="-1"
		aria-labelledby="resumeConfirmModalLabel" aria-hidden="true">
		<div class="modal-dialog modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="resumeConfirmModalLabel">
						<i class="bi bi-play-circle-fill text-success me-2"></i>Confirm Resume
					</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<p class="mb-1 fw-semibold">Are you sure? You want to resume this job?</p>
					<p class="text-muted small mb-0" id="resumeConfirmJobInfo"></p>
				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-secondary"
						data-bs-dismiss="modal">No</button>
					<button type="button" class="btn btn-success"
						onclick="confirmResumeJob()">Yes</button>
				</div>
			</div>
		</div>
	</div>

	<!-- Modify Job Confirmation Modal (Yes / No) -->
	<div class="modal fade" id="modifyConfirmModal" tabindex="-1"
		aria-labelledby="modifyConfirmModalLabel" aria-hidden="true">
		<div class="modal-dialog modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="modifyConfirmModalLabel">
						<i class="bi bi-pencil-square text-primary me-2"></i>Confirm Modify
					</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<p class="mb-1 text-success fw-semibold">Status - Pending</p>
					<p class="mb-1 fw-semibold">Are you sure? You want to modify this job?</p>
					<p class="text-muted small mb-0" id="modifyConfirmJobInfo"></p>
				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-secondary"
						data-bs-dismiss="modal">No</button>
					<button type="button" class="btn btn-primary"
						onclick="confirmModifyJob()">Yes</button>
				</div>
			</div>
		</div>
	</div>

	<!-- Delete Job Confirmation Modal (Yes / No) -->
	<div class="modal fade" id="deleteConfirmModal" tabindex="-1"
		aria-labelledby="deleteConfirmModalLabel" aria-hidden="true">
		<div class="modal-dialog modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="deleteConfirmModalLabel">
						<i class="bi bi-trash-fill text-danger me-2"></i>Confirm Delete
					</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<p class="mb-1 fw-semibold">Are you sure? You want to delete this job?</p>
					<p class="text-muted small mb-0" id="deleteConfirmJobInfo"></p>
				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-secondary"
						data-bs-dismiss="modal">No</button>
					<button type="button" class="btn btn-danger"
						onclick="confirmDeleteJob()">Yes</button>
				</div>
			</div>
		</div>
	</div>

	<!-- Second Delete Confirmation Modal for Inprocess Jobs (Yes / No) -->
	<div class="modal fade" id="inprocessDeleteConfirmModal" tabindex="-1"
		aria-labelledby="inprocessDeleteConfirmModalLabel" aria-hidden="true">
		<div class="modal-dialog modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="inprocessDeleteConfirmModalLabel">
						<i class="bi bi-exclamation-triangle-fill text-danger me-2"></i>Job Already Processed
					</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<p class="mb-1 fw-semibold text-danger">Job is already processed by user? Still you wants to delete job?</p>
					<p class="text-muted small mb-0" id="inprocessDeleteConfirmJobInfo"></p>
				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-secondary"
						data-bs-dismiss="modal">No</button>
					<button type="button" class="btn btn-danger"
						onclick="proceedWithDeleteNavigation()">Yes</button>
				</div>
			</div>
		</div>
	</div>

	<!-- Status Restriction Notice Modal -->
	<div class="modal fade" id="statusInfoModal" tabindex="-1"
		aria-labelledby="statusInfoModalLabel" aria-hidden="true">
		<div class="modal-dialog modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="statusInfoModalLabel">
						<i class="bi bi-exclamation-circle-fill text-danger me-2"></i>Cannot Modify Job
					</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<p class="mb-1 fw-semibold text-danger" id="statusInfoTitle"></p>
					<p class="mb-0" id="statusInfoMessage"></p>
				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-secondary"
						data-bs-dismiss="modal">OK</button>
				</div>
			</div>
		</div>
	</div>

	<div class="main-wrapper">

		<!-- Include Separated Header Component -->
		<jsp:include page="/WEB-INF/views/pages/header.jsp" />

		<!-- START: Dashboard Header Banner -->
		<div class="page-header">
			<div>
				<h1 class="page-title">Dashboard</h1>
			</div>
			<!-- Live Blinking Box -->
			<div class="live-indicator">
				<span class="live-dot"></span> LIVE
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

		<form:form action="${pageContext.request.contextPath}/home?mm=home"
			method="POST" id="userForm">

			<!-- ==================== CARD 1: FIRST TABLE ==================== -->
			<div class="card shadow-sm mb-4">
				<div class="card-body p-0">

					<!-- FIRST TABLE CONTROLS -->
					<div class="table-header-control p-3 border-bottom">

						<!-- Filter Type Dropdown -->
						<div class="col-lg-2">
							<label class="form-label small text-muted">Filter Field</label> <select
								class="form-select-custom" id="filterType" name="filterType">
								<option value="">Select Field</option>
								<option value="jobId"
									<c:if test="${filterType eq 'jobId'}">selected="selected"</c:if>>Job ID</option>
								<option value="requisitionSlipNo"
									<c:if test="${filterType eq 'requisitionSlipNo'}">selected="selected"</c:if>>Requisition Slip No</option>
								<option value="poNo"
									<c:if test="${filterType eq 'poNo'}">selected="selected"</c:if>>PO No</option>
								<option value="jobStatus"
									<c:if test="${filterType eq 'jobStatus'}">selected="selected"</c:if>>Job Status</option>
								<option value="typeOfJob"
									<c:if test="${filterType eq 'typeOfJob'}">selected="selected"</c:if>>Type Of Job</option>
							</select> <small class="text-danger" id="error-filter"></small>
						</div>

						<!-- Search Value Input -->
						<div class="col-lg-2">
							<label class="form-label small text-muted">Search Value</label> <input
								type="text" class="form-control-custom" id="data" name="data"
								autocomplete="off" value="<c:out value='${data}'/>"
								placeholder="Enter search value..."> <small
								class="text-danger" id="error-data"></small>
						</div>

						<!-- Search Button with Validation & Loader -->
						<div class="col-lg-1">
							<button class="btn-custom btn-custom-primary mt-4" type="button"
								onclick="filterUsers()">
								<i class="bi bi-search"></i> Search
							</button>
						</div>

						<!-- Status Radio Buttons with Loader Trigger -->
						<div class="col-lg-4 mt-4 d-flex align-items-center gap-3 ms-4">
							<span class="small fw-semibold text-muted">Status:</span>

							<div class="form-check mb-0">
								<input class="form-check-input" type="radio" name="jobTypeRadio"
									id="radioAll" value="all"
									<c:if test="${empty jobTypeRadio or jobTypeRadio eq 'all'}">checked="checked"</c:if>
									onchange="submitWithLoader()"> <label
									class="form-check-label small text-muted fw-semibold"
									for="radioAll">All</label>
							</div>

							<div class="form-check mb-0">
								<input class="form-check-input" type="radio" name="jobTypeRadio"
									id="radioHold" value="hold"
									<c:if test="${jobTypeRadio eq 'hold'}">checked="checked"</c:if>
									onchange="submitWithLoader()"> <label
									class="form-check-label small text-muted fw-semibold"
									for="radioHold">Hold</label>
							</div>

							<div class="form-check mb-0">
								<input class="form-check-input" type="radio" name="jobTypeRadio"
									id="radioRegular" value="regular"
									<c:if test="${jobTypeRadio eq 'regular'}">checked="checked"</c:if>
									onchange="submitWithLoader()"> <label
									class="form-check-label small text-muted fw-semibold"
									for="radioRegular">Regular</label>
							</div>
						</div>

						<!-- Export Button -->
						<button class="btn-table-action ms-auto mt-4" type="button"
							onclick="exportJobDetailExcel()">
							<i class="bi bi-file-earmark-excel-fill text-success"></i> Export
						</button>

					</div>

					<!-- FIRST TABLE -->
					<div class="dashboard-scroll-box">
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
									<tr style="${job.rowStyle}; cursor: pointer;"
										data-job-id="${job.jobId}"
										data-req-no="${job.requisitionSlipNo}"
										data-job-status="${job.jobStatus}"
										ondblclick="openJobDetailPage('${job.jobId}', '${job.requisitionSlipNo}')"
										oncontextmenu="showRowContextMenu(event, '${job.jobId}', '${job.requisitionSlipNo}', this.getAttribute('data-job-status'))">
										<td>${loop.index + 1}</td>
										<td>${job.jobId}</td>
										<td>${job.requisitionSlipNo}</td>
										<td
											style="max-width: 180px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;"
											title="<c:out value='${job.clientName}'/>"><c:out
												value="${job.clientName}" /></td>
										<td
											style="max-width: 180px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;"
											title="<c:out value='${job.jobCategoryName}'/>"><c:out
												value="${job.jobCategoryName}" /></td>
										<td
											style="max-width: 180px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;"
											title="<c:out value='${job.subCategory}'/>"><c:out
												value="${job.subCategory}" /></td>
										<td>${job.quantity}</td>
										<td><fmt:formatDate value="${job.jobGivenDateTime}"
												pattern="dd-MMM-yyyy" /></td>
										<td><fmt:formatDate value="${job.expectedDeliveyDate}"
												pattern="dd-MMM-yyyy" /></td>
										<td>${job.jobStatus}</td>
										<td><c:out value="${job.holdReason}" /></td>
										<td><c:out value="${job.salesUserName}" /></td>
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

			<!-- ==================== CARD 2: SECOND TABLE ==================== -->
			<div class="card shadow-sm">
				<div class="card-body p-0">

					<!-- SECOND TABLE CONTROLS -->
					<div class="table-header-control p-3 border-bottom">
						<!-- Process Dropdown -->
						<div class="col-lg-3">
							<label class="form-label small text-muted">Select Process</label>
							<select class="form-select-custom" id="processName"
								name="processName" onchange="submitWithLoader()">
								<c:forEach items="${processNames}" var="process">
									<option value="${process}"
										<c:if test="${fn:toUpperCase(fn:trim(selectedProcess)) eq fn:toUpperCase(fn:trim(process))}">
											selected="selected"
										</c:if>>
										<c:out value="${process}" />
									</option>
								</c:forEach>
							</select>
						</div>

						<!-- Centered Process Name -->
						<div class="mt-4 mx-auto text-center">
							<span class="fw-bold text-primary fs-5"><c:out
									value="${selectedProcess}" /></span>
						</div>

						<!-- Export Button -->
						<button class="btn-table-action mt-4" type="button"
							onclick="exportDepartmentwiseExcel()">
							<i class="bi bi-file-earmark-excel-fill text-success"></i> Export
						</button>
					</div>

					<!-- SECOND TABLE -->
					<div class="dashboard-scroll-box">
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
								<c:forEach items="${departmentwiseList}" var="plan"
									varStatus="loop">
									<tr>
										<td>${plan.serialNo}</td>
										<td>${plan.jobId}</td>
										<td>${plan.requisitionSlipNo}</td>
										<td
											style="max-width: 180px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;"
											title="<c:out value='${plan.jobCategoryName}'/>"><c:out
												value="${plan.jobCategoryName}" /></td>
										<td
											style="max-width: 180px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;"
											title="<c:out value='${plan.jobSubCategory}'/>"><c:out
												value="${plan.jobSubCategory}" /></td>
										<td
											style="max-width: 180px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;"
											title="<c:out value='${plan.clientName}'/>"><c:out
												value="${plan.clientName}" /></td>
										<td>${plan.quantity}</td>
										<td
											style="max-width: 180px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;"
											title="<c:out value='${plan.processName}'/>"><c:out
												value="${plan.processName}" /></td>
										<td><c:out value="${plan.subProcessName}" /></td>
										<td><c:out value="${plan.machineName}" /></td>
										<td>${plan.planDate}</td>
										<td>${plan.planDate}</td>
										<td>${plan.planQuantity}</td>
										<td><a href="javascript:void(0);" title="View PDF"
											style="color: #dc3545; font-size: 20px;"> <i
												class="bi bi-file-earmark-pdf-fill"></i>
										</a></td>
									</tr>
								</c:forEach>
								<c:if test="${empty departmentwiseList}">
									<tr>
										<td colspan="14" class="text-center py-5 text-muted">
											No department-wise planning records found for <strong><c:out
													value="${selectedProcess}" /></strong>.
										</td>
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
		let selectedContextJobId = null;
		let selectedContextReqNo = null;
		let selectedContextJobStatus = null;
		let pendingHoldJobId = null;
		let pendingHoldReqNo = null;
		let pendingResumeJobId = null;
		let pendingResumeReqNo = null;
		let pendingModifyJobId = null;
		let pendingModifyReqNo = null;
		let pendingDeleteJobId = null;
		let pendingDeleteReqNo = null;
		let pendingDeleteJobStatus = null;
		let longPressTimer = null;
		let lastTapTime = 0;
		let lastTapJobId = null;
		let menuOpenedAt = 0;

		function hideRowContextMenu() {
			const menu = document.getElementById("rowContextMenu");
			if (menu) {
				menu.style.setProperty("display", "none", "important");
			}
		}

		function showGlobalLoader() {
			const loader = document.getElementById("global-loader");
			if (loader) {
				loader.style.display = "flex";
			}
		}

		function submitWithLoader() {
			showGlobalLoader();
			document.getElementById('userForm').submit();
		}

		function filterUsers() {
			const filterType = document.getElementById('filterType').value.trim();
			const data = document.getElementById('data').value.trim();

			document.getElementById('error-filter').innerText = "";
			document.getElementById('error-data').innerText = "";

			if (filterType !== "" && !data) {
				document.getElementById('error-data').innerText = "Please enter a search value.";
				return false;
			}
			if (filterType === "" && data) {
				document.getElementById('error-filter').innerText = "Please select a filter field.";
				return false;
			}

			submitWithLoader();
			return true;
		}

		function exportJobDetailExcel() {
			const filterType = document.getElementById('filterType').value;
			const data = document.getElementById('data').value;

			let jobTypeRadio = 'all';
			const radios = document.getElementsByName('jobTypeRadio');
			for (const radio of radios) {
				if (radio.checked) {
					jobTypeRadio = radio.value;
					break;
				}
			}

			const url = `${pageContext.request.contextPath}/jobDetail-excel?filterType=\${encodeURIComponent(filterType)}&data=\${encodeURIComponent(data)}&jobTypeRadio=\${encodeURIComponent(jobTypeRadio)}`;
			window.location.href = url;
		}

		function exportDepartmentwiseExcel() {
			const processName = document.getElementById('processName').value;
			const url = `${pageContext.request.contextPath}/departmentwise-excel?processName=\${encodeURIComponent(processName)}`;
			window.location.href = url;
		}

 
 function openJobDetailPage(jobId, reqNo) {
		if (!jobId && !reqNo) return;

		const url = "${pageContext.request.contextPath}/job-status-Report"
			+ "?jobId=" + encodeURIComponent(jobId || "")
			+ "&requisitionSlipNo=" + encodeURIComponent(reqNo || "");

		/* window.open(url, "_blank", "noopener,noreferrer"); */
		
		window.location.href = url;
		
	}
		function formatJobInfoText(jobId, reqNo) {
			const parts = [];
			if (jobId) parts.push("Job ID: " + jobId);
			if (reqNo) parts.push("Requisition Slip No: " + reqNo);
			return parts.join(" | ");
		}

		function normalizeJobStatus(status) {
			return String(status || "")
				.trim()
				.toLowerCase()
				.replace(/[\s_-]+/g, "");
		}

		function openHoldConfirmModal(jobId, reqNo) {
			pendingHoldJobId = jobId || "";
			pendingHoldReqNo = reqNo || "";

			const infoEl = document.getElementById("holdConfirmJobInfo");
			if (infoEl) {
				infoEl.textContent = formatJobInfoText(pendingHoldJobId, pendingHoldReqNo);
			}

			const modalEl = document.getElementById("holdConfirmModal");
			if (modalEl && window.bootstrap && bootstrap.Modal) {
				bootstrap.Modal.getOrCreateInstance(modalEl).show();
			} else if (confirm("Are you sure? You want to hold this job?")) {
				confirmHoldJob();
			}
		}

		function confirmHoldJob() {
			if (!pendingHoldJobId && !pendingHoldReqNo) return;

			const modalEl = document.getElementById("holdConfirmModal");
			if (modalEl && window.bootstrap && bootstrap.Modal) {
				const instance = bootstrap.Modal.getInstance(modalEl);
				if (instance) instance.hide();
			}

			const url = "${pageContext.request.contextPath}/job-holdReason"
				+ "?jobId=" + encodeURIComponent(pendingHoldJobId || "")
				+ "&requisitionSlipNo=" + encodeURIComponent(pendingHoldReqNo || "");

			window.open(url, "_blank", "noopener,noreferrer");
		}

		function openResumeConfirmModal(jobId, reqNo) {
			pendingResumeJobId = jobId || "";
			pendingResumeReqNo = reqNo || "";

			const infoEl = document.getElementById("resumeConfirmJobInfo");
			if (infoEl) {
				infoEl.textContent = formatJobInfoText(pendingResumeJobId, pendingResumeReqNo);
			}

			const modalEl = document.getElementById("resumeConfirmModal");
			if (modalEl && window.bootstrap && bootstrap.Modal) {
				bootstrap.Modal.getOrCreateInstance(modalEl).show();
			} else if (confirm("Are you sure? You want to resume this job?")) {
				confirmResumeJob();
			}
		}

		function confirmResumeJob() {
			if (!pendingResumeJobId && !pendingResumeReqNo) return;

			const modalEl = document.getElementById("resumeConfirmModal");
			if (modalEl && window.bootstrap && bootstrap.Modal) {
				const instance = bootstrap.Modal.getInstance(modalEl);
				if (instance) instance.hide();
			}

			const url = "${pageContext.request.contextPath}/job-resume"
				+ "?jobId=" + encodeURIComponent(pendingResumeJobId || "")
				+ "&requisitionSlipNo=" + encodeURIComponent(pendingResumeReqNo || "");

			window.open(url, "_blank", "noopener,noreferrer");
		}

		function openModifyConfirmModal(jobId, reqNo) {
			pendingModifyJobId = jobId || "";
			pendingModifyReqNo = reqNo || "";

			const infoEl = document.getElementById("modifyConfirmJobInfo");
			if (infoEl) {
				infoEl.textContent = formatJobInfoText(pendingModifyJobId, pendingModifyReqNo);
			}

			const modalEl = document.getElementById("modifyConfirmModal");
			if (modalEl && window.bootstrap && bootstrap.Modal) {
				bootstrap.Modal.getOrCreateInstance(modalEl).show();
			} else if (confirm("Are you sure? You want to modify this job?")) {
				confirmModifyJob();
			}
		}

		function confirmModifyJob() {
			if (!pendingModifyJobId && !pendingModifyReqNo) return;

			const modalEl = document.getElementById("modifyConfirmModal");
			if (modalEl && window.bootstrap && bootstrap.Modal) {
				const instance = bootstrap.Modal.getInstance(modalEl);
				if (instance) instance.hide();
			}

			const url = "${pageContext.request.contextPath}/job-detail-entry"
				+ "?jobId=" + encodeURIComponent(pendingModifyJobId || "")
				+ "&requisitionSlipNo=" + encodeURIComponent(pendingModifyReqNo || "");

			window.open(url, "_blank", "noopener,noreferrer");
		}

		function openDeleteConfirmModal(jobId, reqNo, jobStatus) {
			pendingDeleteJobId = jobId || "";
			pendingDeleteReqNo = reqNo || "";
			pendingDeleteJobStatus = jobStatus || "";

			const infoEl = document.getElementById("deleteConfirmJobInfo");
			if (infoEl) {
				infoEl.textContent = formatJobInfoText(pendingDeleteJobId, pendingDeleteReqNo);
			}

			const modalEl = document.getElementById("deleteConfirmModal");
			if (modalEl && window.bootstrap && bootstrap.Modal) {
				bootstrap.Modal.getOrCreateInstance(modalEl).show();
			} else if (confirm("Are you sure? You want to delete this job?")) {
				confirmDeleteJob();
			}
		}

		function confirmDeleteJob() {
			if (!pendingDeleteJobId && !pendingDeleteReqNo) return;

			const modalEl = document.getElementById("deleteConfirmModal");
			if (modalEl && window.bootstrap && bootstrap.Modal) {
				const instance = bootstrap.Modal.getInstance(modalEl);
				if (instance) instance.hide();
			}

			if (normalizeJobStatus(pendingDeleteJobStatus) === "inprocess") {
				const inprocessInfoEl = document.getElementById("inprocessDeleteConfirmJobInfo");
				if (inprocessInfoEl) {
					inprocessInfoEl.textContent = formatJobInfoText(pendingDeleteJobId, pendingDeleteReqNo);
				}

				const secondModalEl = document.getElementById("inprocessDeleteConfirmModal");
				if (secondModalEl && window.bootstrap && bootstrap.Modal) {
					bootstrap.Modal.getOrCreateInstance(secondModalEl).show();
					return;
				}
				if (!confirm("Job is already processed by user? Still you wants to delete job?")) {
					return;
				}
			}

			proceedWithDeleteNavigation();
		}

		function proceedWithDeleteNavigation() {
			if (!pendingDeleteJobId && !pendingDeleteReqNo) return;

			const secondModalEl = document.getElementById("inprocessDeleteConfirmModal");
			if (secondModalEl && window.bootstrap && bootstrap.Modal) {
				const instance = bootstrap.Modal.getInstance(secondModalEl);
				if (instance) instance.hide();
			}

			const url = "${pageContext.request.contextPath}/job-delete"
				+ "?jobId=" + encodeURIComponent(pendingDeleteJobId || "")
				+ "&requisitionSlipNo=" + encodeURIComponent(pendingDeleteReqNo || "");

			window.open(url, "_blank", "noopener,noreferrer");
		}

		function showStatusInfoModal(titleText, messageText) {
			const titleEl = document.getElementById("statusInfoTitle");
			const msgEl = document.getElementById("statusInfoMessage");
			if (titleEl) titleEl.textContent = titleText;
			if (msgEl) msgEl.textContent = messageText;

			const modalEl = document.getElementById("statusInfoModal");
			if (modalEl && window.bootstrap && bootstrap.Modal) {
				bootstrap.Modal.getOrCreateInstance(modalEl).show();
			} else {
				alert(titleText + "\n" + messageText);
			}
		}

		function syncHoldResumeMenuItem(jobStatus) {
			const btn = document.getElementById("menuHoldResumeBtn");
			const icon = document.getElementById("menuHoldResumeIcon");
			const label = document.getElementById("menuHoldResumeLabel");
			if (!btn || !icon || !label) return;

			if (normalizeJobStatus(jobStatus) === "hold") {
				btn.setAttribute("data-action", "resume");
				label.textContent = "Resume";
				icon.className = "bi bi-play-circle me-2 text-success";
			} else {
				btn.setAttribute("data-action", "hold");
				label.textContent = "Hold";
				icon.className = "bi bi-pause-circle me-2 text-warning";
			}
		}

		function positionAndShowContextMenu(clientX, clientY, jobId, reqNo, jobStatus) {
			selectedContextJobId = jobId || "";
			selectedContextReqNo = reqNo || "";
			selectedContextJobStatus = jobStatus || "";

			syncHoldResumeMenuItem(selectedContextJobStatus);

			const menu = document.getElementById("rowContextMenu");
			if (!menu) return;

			if (menu.parentElement !== document.body) {
				document.body.appendChild(menu);
			}

			menu.style.setProperty("position", "fixed", "important");
			menu.style.setProperty("display", "block", "important");
			menuOpenedAt = Date.now();

			const menuWidth = menu.offsetWidth || 160;
			const menuHeight = menu.offsetHeight || 130;
			const maxX = window.innerWidth - menuWidth - 10;
			const maxY = window.innerHeight - menuHeight - 10;

			const xPos = Number.isFinite(clientX) ? Math.max(10, Math.min(clientX, maxX)) : 20;
			const yPos = Number.isFinite(clientY) ? Math.max(10, Math.min(clientY, maxY)) : 20;

			menu.style.left = xPos + "px";
			menu.style.top = yPos + "px";
		}

		function showRowContextMenu(event, jobId, reqNo, jobStatus) {
			event.preventDefault();
			event.stopPropagation();

			const targetEl = event.target && event.target.closest ? event.target.closest("tr[data-job-id]") : event.currentTarget;
			const resolvedJobId = jobId || (targetEl ? targetEl.getAttribute("data-job-id") : "");
			const resolvedReqNo = reqNo || (targetEl ? targetEl.getAttribute("data-req-no") : "");
			const resolvedStatus = jobStatus || (targetEl ? targetEl.getAttribute("data-job-status") : "");

			positionAndShowContextMenu(event.clientX, event.clientY, resolvedJobId, resolvedReqNo, resolvedStatus);
		}

		// Delegated right-click handler so right-clicking any cell inside a job row always opens the menu
		document.addEventListener("contextmenu", function(event) {
			const row = event.target && event.target.closest ? event.target.closest("tr[data-job-id]") : null;
			if (!row) return;
			event.preventDefault();
			event.stopPropagation();
			positionAndShowContextMenu(
				event.clientX,
				event.clientY,
				row.getAttribute("data-job-id"),
				row.getAttribute("data-req-no"),
				row.getAttribute("data-job-status")
			);
		}, true);

		// Close context menu on outside left-click / tap (ignore right-click button 2)
		document.addEventListener("pointerdown", function(event) {
			if (event.button === 2) return;
			const menu = document.getElementById("rowContextMenu");
			if (!menu || getComputedStyle(menu).display === "none") return;
			if (Date.now() - menuOpenedAt < 350) return;
			if (!menu.contains(event.target)) {
				hideRowContextMenu();
			}
		});

		document.addEventListener("keydown", function(event) {
			if (event.key === "Escape") {
				hideRowContextMenu();
			}
		});

		function handleRowAction(action) {
			hideRowContextMenu();

			if (!selectedContextJobId && !selectedContextReqNo) return;

			if (action === "modify") {
				const normalizedStatus = normalizeJobStatus(selectedContextJobStatus);

				if (normalizedStatus === "pending") {
					openModifyConfirmModal(selectedContextJobId, selectedContextReqNo);
				} else if (normalizedStatus === "hold") {
					showStatusInfoModal("Status - Hold", "You can't modify job because job status is Hold.");
				} else if (normalizedStatus === "inprocess") {
					showStatusInfoModal("Status - Inprocess", "You can't modify job because job status is Inprocess or Done.");
				} else if (normalizedStatus === "done") {
					showStatusInfoModal("Status - Done", "You can't modify job because job status is Inprocess or Done.");
				} else {
					const statusLabel = selectedContextJobStatus || "Unknown";
					showStatusInfoModal("Status - " + statusLabel, "You can't modify job because job status is " + (selectedContextJobStatus || "not Pending") + ".");
				}
			} else if (action === "delete") {
				openDeleteConfirmModal(selectedContextJobId, selectedContextReqNo, selectedContextJobStatus);
			} else if (action === "hold") {
				openHoldConfirmModal(selectedContextJobId, selectedContextReqNo);
			} else if (action === "resume") {
				openResumeConfirmModal(selectedContextJobId, selectedContextReqNo);
			}
		}

		// Mobile Touch Support: Long-Press (Context Menu) & Double-Tap (Task Planning)
		function initMobileRowGestures() {
			const jobRows = document.querySelectorAll("tr[data-job-id]");

			jobRows.forEach(function(row) {
				let touchMoved = false;
				let startX = 0;
				let startY = 0;

				row.addEventListener("touchstart", function(e) {
					if (e.touches.length !== 1) return;
					touchMoved = false;

					const touch = e.touches[0];
					startX = touch.clientX;
					startY = touch.clientY;

					const jobId = row.getAttribute("data-job-id");
					const reqNo = row.getAttribute("data-req-no");
					const jobStatus = row.getAttribute("data-job-status");

					clearTimeout(longPressTimer);
					longPressTimer = setTimeout(function() {
						if (!touchMoved) {
							if (navigator.vibrate) navigator.vibrate(30);
							positionAndShowContextMenu(startX, startY, jobId, reqNo, jobStatus);
							lastTapTime = 0;
							lastTapJobId = null;
						}
					}, 450);
				}, { passive: true });

				row.addEventListener("touchmove", function(e) {
					if (e.touches.length !== 1) return;
					const touch = e.touches[0];
					if (Math.abs(touch.clientX - startX) > 10 || Math.abs(touch.clientY - startY) > 10) {
						touchMoved = true;
						clearTimeout(longPressTimer);
					}
				}, { passive: true });

				row.addEventListener("touchend", function(e) {
					clearTimeout(longPressTimer);
					if (touchMoved) return;

					if (Date.now() - menuOpenedAt < 600) {
						e.preventDefault();
						return;
					}

					const menu = document.getElementById("rowContextMenu");
					if (menu && getComputedStyle(menu).display !== "none") return;

					const currentTime = Date.now();
					const jobId = row.getAttribute("data-job-id");
					const reqNo = row.getAttribute("data-req-no");

					if (lastTapJobId === jobId && (currentTime - lastTapTime) < 350) {
						e.preventDefault();
						lastTapTime = 0;
						lastTapJobId = null;
						openJobDetailPage(jobId, reqNo);
					} else {
						lastTapTime = currentTime;
						lastTapJobId = jobId;
					}
				});

				row.addEventListener("touchcancel", function() {
					clearTimeout(longPressTimer);
				});
			});
		}

		// Auto-refresh scheduler (every 5 minutes)
		const REFRESH_INTERVAL_MS = 60000 * 5;

		function startAutoRefresh() {
			setInterval(function() {
				const activeElement = document.activeElement;
				if (activeElement && activeElement.id === 'data') {
					return;
				}
				submitWithLoader();
			}, REFRESH_INTERVAL_MS);
		}

		window.addEventListener("load", function() {
			initMobileRowGestures();
			startAutoRefresh();
		});
	</script>

	<!-- Local Third-Party Libraries Script dependencies -->
	<script
		src="${pageContext.request.contextPath}/assets/libs/bootstrap/js/bootstrap.bundle.min.js"></script>
	<script
		src="${pageContext.request.contextPath}/assets/libs/apexcharts/apexcharts.min.js"></script>
	<script
		src="${pageContext.request.contextPath}/assets/libs/flatpickr/flatpickr.min.js"></script>

	<!-- Local dashboard interactions controller -->
	<script
		src="${pageContext.request.contextPath}/assets/js/dashboard.js"></script>

</body>

</html>