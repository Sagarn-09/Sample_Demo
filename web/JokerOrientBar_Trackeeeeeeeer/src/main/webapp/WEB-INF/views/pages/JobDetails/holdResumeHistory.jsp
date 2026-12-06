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
<title>Job Hold-Resume History</title>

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
	gap: 8px;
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

.hold-table-wrapper {
	width: 100%;
	overflow-x: auto;
}

.hold-table {
	width: 100%;
	border-collapse: collapse;
	table-layout: fixed;
	text-align: center;
	margin-bottom: 0;
	background-color: #ffffff;
}

#holdStatusTable th, #holdStatusTable td {
	border: 1px solid #dee2e6;
	padding: 9px 8px;
	vertical-align: middle;
	font-size: 13px;
	background-color: #ffffff;
	color: inherit;
}

#holdStatusTable th {
	font-weight: 600;
	white-space: normal;
}

#holdStatusTable tbody td {
	cursor: pointer;
	user-select: none;
}

#holdStatusTable tbody td.cell-selected {
	background-color: #0d6efd !important;
	color: #ffffff !important;
}

.hold-table .text-cell {
	text-align: left;
	padding-left: 12px;
	white-space: nowrap;
	overflow: hidden;
	text-overflow: ellipsis;
}

.hold-table .date-cell {
	min-width: 150px;
	white-space: nowrap;
}

@media ( max-width : 768px) {
	.job-details {
		grid-template-columns: 1fr;
		row-gap: 10px;
	}
	.detail-label {
		min-width: 130px;
	}
	.hold-table {
		min-width: 820px;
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
				<h1 class="page-title">Job Hold-Resume History</h1>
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
				</div>

				<!-- Hold Status Table -->
				<div class="hold-table-wrapper">
					<table id="holdStatusTable" class="table table-bordered hold-table">
						<thead>
							<tr>
								<th style="width: 9%;">Serial No</th>
								<th style="width: 12%;">Job ID</th>
								<th style="width: 14%;">Type</th>
								<th style="width: 22%;">Hold Reason</th>
								<th style="width: 25%;">Reason</th>
								<th style="width: 18%;">Hold Date Time</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach var="item" items="${holdStatusList}" varStatus="loop">
								<tr>
									<td>${loop.index + 1}</td>
									<td><c:out value="${item.jobId}" /></td>
									<td class="text-cell" title="<c:out value='${item.type}'/>">
										<c:out value="${item.type}" />
									</td>
									<td class="text-cell"
										title="<c:out value='${item.holdReason}'/>"><c:out
											value="${item.holdReason}" /></td>
									<td class="text-cell"
										title="<c:out value='${item.deleteRemark}'/>"><c:out
											value="${item.deleteRemark}" /></td>
									<td class="date-cell"><c:if
											test="${not empty item.deleteDateTime}">
											<fmt:formatDate value="${item.deleteDateTime}"
												pattern="dd-MMM-yyyy HH:mm" />
										</c:if></td>
								</tr>
							</c:forEach>

							<c:if test="${empty holdStatusList}">
								<tr>
									<td colspan="6" class="text-center py-4 text-muted">No
										hold status records found.</td>
								</tr>
							</c:if>
						</tbody>
					</table>
				</div>

				<!-- Action Buttons -->
				<div
					class="d-flex justify-content-center gap-2 pt-3 mt-4 border-top">
					<button type="button" class="btn-custom btn-custom-secondary px-4"
						onclick="exitHoldStatusPage()">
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
			const holdTable = document.getElementById("holdStatusTable");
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

			if (holdTable) {
				holdTable.addEventListener("click", function(event) {
					const clickedCell = event.target.closest("tbody td");
					if (!clickedCell || !holdTable.contains(clickedCell)) {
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
					if (!holdTable.contains(event.target)) {
						clearSelectedCell();
					}
				});
			}

			window.exitHoldStatusPage = function() {
				showLoader();
				window.location.href = "${pageContext.request.contextPath}/home?mm=home";
			};

			window.addEventListener("pageshow", hideLoader);
		})();
	</script>

</body>
</html>