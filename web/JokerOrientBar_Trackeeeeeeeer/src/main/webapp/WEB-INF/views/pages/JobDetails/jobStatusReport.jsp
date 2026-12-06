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
<title>JobStatusReport</title>

<link rel="icon" type="image/png"
	href="${pageContext.request.contextPath}/assets/images/fevicon.png">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/libs/bootstrap/css/bootstrap.min.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/libs/bootstrap-icons/bootstrap-icons.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/main.css">

<style>
.job-details {
	display: grid;
	grid-template-columns: repeat(2, minmax(0, 1fr));
	column-gap: 28px;
	row-gap: 12px;
}

.detail-item {
	display: flex;
	align-items: baseline;
	gap: 6px;
	min-width: 0;
}

.detail-label {
	font-weight: 600;
	min-width: 150px;
	margin-bottom: 0;
	color: #333;
}

.detail-value {
	color: #333;
	overflow-wrap: anywhere;
}

.tracking-table-wrapper {
	width: 100%;
	overflow-x: auto;
}

.tracking-table {
	width: 100%;
	border-collapse: collapse;
	table-layout: fixed;
	text-align: center;
	margin-bottom: 0;
	background-color: #ffffff;
}

#productionTrackingTable th, #productionTrackingTable td {
	border: 1px solid #dee2e6;
	padding: 9px 6px;
	vertical-align: middle;
	font-size: 13px;
	background-color: #ffffff;
	color: inherit;
}

#productionTrackingTable th {
	font-weight: 600;
	white-space: normal;
}

#productionTrackingTable tbody td {
	cursor: pointer;
	user-select: none;
}

#productionTrackingTable tbody td.cell-selected {
	background-color: #0d6efd !important;
	color: #ffffff !important;
}

.tracking-table .process-name {
	text-align: left;
	font-weight: 500;
	padding-left: 14px;
	white-space: nowrap;
	overflow: hidden;
	text-overflow: ellipsis;
}

.tracking-table .date-cell {
	min-width: 105px;
}

.tracking-table .qty-cell {
	min-width: 75px;
	font-weight: 500;
}

@media ( max-width : 768px) {
	.job-details {
		grid-template-columns: 1fr;
		row-gap: 10px;
	}
	.detail-label {
		min-width: 130px;
	}
	.tracking-table {
		min-width: 880px;
	}
}
</style>
</head>

<body>

	<div id="global-loader"
		style="display: none; position: fixed; inset: 0; background: rgba(255, 255, 255, 0.75); z-index: 9999; justify-content: center; align-items: center;">
		<div class="spinner-border text-primary" role="status"
			style="width: 3rem; height: 3rem;">
			<span class="visually-hidden">Loading...</span>
		</div>
	</div>

	<div class="main-wrapper">

		<jsp:include page="/WEB-INF/views/pages/header.jsp" />

		<div class="page-header">
			<div>
				<h1 class="page-title">Job Status Report</h1>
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

		<div class="card shadow-sm mb-4">
			<div class="card-body p-0">

				<!-- Job Details -->
				<div class="job-details mb-4 pb-3 border-bottom">
					<div class="detail-item">
						<span class="detail-label">Job ID:</span> <span
							class="detail-value"><c:out value="${bean.jobId}" /></span>
					</div>

					<div class="detail-item">
						<span class="detail-label">Client Name:</span> <span
							class="detail-value"> <c:out
								value="${not empty bean.clientName ? bean.clientName : bean.clientID.clientName}" />
						</span>
					</div>

					<div class="detail-item">
						<span class="detail-label">Quantity:</span> <span
							class="detail-value"><c:out value="${bean.quantity}" /></span>
					</div>

					<div class="detail-item">
						<span class="detail-label">Category:</span> <span
							class="detail-value"> <c:out
								value="${fn:trim(not empty bean.jobCategory.jobCategoryName ? bean.jobCategory.jobCategoryName : bean.jobCategoryName)}" />
						</span>
					</div>

					<div class="detail-item">
						<span class="detail-label">Incharge:</span> <span
							class="detail-value"> <c:out
								value="${bean.inchargeId.name}" />
						</span>
					</div>

					<div class="detail-item">
						<span class="detail-label">Sub Category:</span> <span
							class="detail-value"> <c:out
								value="${fn:trim(not empty bean.jobSubCategory.jobName ? bean.jobSubCategory.jobName : bean.subCategoryName)}" />
						</span>
					</div>

					<div class="detail-item">
						<span class="detail-label">Sales Person:</span> <span
							class="detail-value"> <c:out value="${bean.salesId.name}" />
						</span>
					</div>

					<div class="detail-item">
						<span class="detail-label">Expected Del. Date:</span> <span
							class="detail-value"> <c:if
								test="${not empty bean.expectedDeliveyDate}">
								<fmt:formatDate value="${bean.expectedDeliveyDate}"
									pattern="dd-MMM-yyyy" />
							</c:if>
						</span>
					</div>
				</div>

				<!-- Production Process Table -->
				<div class="tracking-table-wrapper">
					<table id="productionTrackingTable"
						class="table table-bordered tracking-table">
						<thead>
							<tr>
								<th style="width: 17%;">Process Type</th>
								<th style="width: 12%;">Task Commence Date</th>
								<th style="width: 12%;">Task End Date</th>
								<th style="width: 12%;">Actual Start Date</th>
								<th style="width: 12%;">Actual End Date</th>
								<th style="width: 9%;">Done Qty</th>
								<th style="width: 9%;">Wastage</th>
								<th style="width: 10%;">Total Done Qty</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach var="row" items="${trackingList}">
								<tr>
									<td class="process-name"
										title="<c:out value='${row.processType}'/>"><c:out
											value="${row.processType}" /></td>
									<td class="date-cell"><c:if
											test="${not empty row.taskCommenceDate}">
											<fmt:formatDate value="${row.taskCommenceDate}"
												pattern="dd-MMM-yyyy" />
										</c:if></td>
									<td class="date-cell"><c:if
											test="${not empty row.taskEndDate}">
											<fmt:formatDate value="${row.taskEndDate}"
												pattern="dd-MMM-yyyy" />
										</c:if></td>
									<td class="date-cell"><c:if
											test="${not empty row.actualStartDate}">
											<fmt:formatDate value="${row.actualStartDate}"
												pattern="dd-MMM-yyyy" />
										</c:if></td>
									<td class="date-cell"><c:if
											test="${not empty row.actualEndDate}">
											<fmt:formatDate value="${row.actualEndDate}"
												pattern="dd-MMM-yyyy" />
										</c:if></td>
									<td class="qty-cell"><c:out
											value="${row.doneQty != null ? row.doneQty : 0}" /></td>
									<td class="qty-cell"><c:out
											value="${row.wastage != null ? row.wastage : 0}" /></td>
									<td class="qty-cell"><c:out
											value="${row.totalDoneQty != null ? row.totalDoneQty : 0}" /></td>
								</tr>
							</c:forEach>

							<c:if test="${empty trackingList}">
								<tr>
									<td colspan="8" class="text-center py-4 text-muted">No
										process records found.</td>
								</tr>
							</c:if>
						</tbody>
					</table>
				</div>

				<!-- Action Buttons -->
				<div
					class="d-flex justify-content-center gap-2 pt-3 mt-4 border-top">
					<c:if test="${hasHoldStatus}">
						<button type="button" class="btn-custom btn-custom-warning px-4"
							onclick="openHoldStatusAction()">
							<i class="bi bi-pause-circle me-1"></i> Hold Status
						</button>
					</c:if>

					<button type="button" class="btn-custom btn-custom-secondary px-4"
						onclick="exitTrackingPage()">
						<i class="bi bi-box-arrow-left me-1"></i> Exit
					</button>
				</div>

			</div>
		</div>

		<jsp:include page="/WEB-INF/views/pages/footer.jsp" />

	</div>

	<script
		src="${pageContext.request.contextPath}/assets/libs/bootstrap/js/bootstrap.bundle.min.js"></script>
	<script>
		(function() {
			"use strict";

			const loader = document.getElementById("global-loader");
			const trackingTable = document
					.getElementById("productionTrackingTable");
			let activeCell = null;

			function showLoader() {
				if (loader) {
					loader.style.display = "flex";
				}
			}

			function hideLoader() {
				if (loader) {
					loader.style.display = "none";
				}
			}

			function clearSelectedCell() {
				if (activeCell) {
					activeCell.classList.remove("cell-selected");
					activeCell = null;
				}
			}

			if (trackingTable) {
				trackingTable.addEventListener("click", function(event) {
					const clickedCell = event.target.closest("tbody td");
					if (!clickedCell || !trackingTable.contains(clickedCell)) {
						return;
					}
					if (clickedCell.hasAttribute("colspan")) {
						clearSelectedCell();
						return;
					}
					if (activeCell === clickedCell) {
						return;
					}
					clearSelectedCell();
					clickedCell.classList.add("cell-selected");
					activeCell = clickedCell;
				});

				document.addEventListener("click", function(event) {
					if (!trackingTable.contains(event.target)) {
						clearSelectedCell();
					}
				});
			}

			window.openHoldStatusAction = function() {
				const jobId = "<c:out value='${bean.jobId}'/>";
				const url = "${pageContext.request.contextPath}/job-Hold-ResumeHistory"
						+ "?jobId=" + encodeURIComponent(jobId);
				window.open(url, "_blank", "noopener,noreferrer");
			};

			window.exitTrackingPage = function() {
				showLoader();
				window.location.href = "${pageContext.request.contextPath}/home?mm=home";
			};

			window.addEventListener("pageshow", hideLoader);
		})();
	</script>

</body>
</html>