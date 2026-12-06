<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<c:url var="homeRedirectUrl" value="/home">
	<c:param name="mm" value="home" />
</c:url>
<c:url var="offsetMasterSearchUrl" value="/job-OffSetMaster" />
<c:url var="offsetMasterSaveUrl" value="/job-OffSetMaster" />

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Offset Capacity Master</title>

<link rel="icon" type="image/png"
	href="${pageContext.request.contextPath}/assets/images/fevicon.png">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/libs/bootstrap/css/bootstrap.min.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/libs/bootstrap-icons/bootstrap-icons.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/main.css">

<style>
.compact-card {
	padding: 16px 20px !important;
}

.filter-bar-row {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	justify-content: space-between;
	gap: 16px;
	margin-bottom: 14px;
	padding-bottom: 12px;
	border-bottom: 1px solid #dee2e6;
}

.filter-group {
	display: flex;
	align-items: center;
	gap: 8px;
}

.filter-label {
	font-weight: 600;
	font-size: 13px;
	color: #333;
	margin-bottom: 0;
	white-space: nowrap;
}

.filter-control {
	min-width: 220px;
	font-size: 13px;
}

.search-btn-compact {
	height: 31px;
	padding: 0 12px;
	font-size: 12.5px;
	line-height: 1;
	display: inline-flex;
	align-items: center;
	gap: 5px;
	white-space: nowrap;
}

.entry-row-box {
	display: flex;
	flex-wrap: nowrap;
	align-items: flex-end;
	gap: 10px;
	margin-top: 14px;
	padding: 10px 12px;
	background-color: #f8f9fa;
	border: 1px solid #dee2e6;
	border-radius: 4px;
	overflow-x: auto;
}

.entry-col {
	display: flex;
	flex-direction: column;
	gap: 4px;
	flex: 1 1 0;
	min-width: 120px;
}

.entry-col-type {
	flex: 1.6 1 0;
	min-width: 180px;
}

.entry-col-btn {
	flex: 0 0 auto;
	min-width: auto;
}

.entry-top-header {
	font-weight: 600;
	font-size: 12px;
	color: #495057;
	margin-bottom: 0;
	white-space: nowrap;
}

.entry-top-header-spacer {
	visibility: hidden;
}

.capacity-table-wrapper {
	width: 100%;
	overflow-x: auto;
	background-color: #ffffff;
}

.capacity-table {
	width: 100%;
	border-collapse: collapse;
	table-layout: fixed;
	text-align: center;
	margin-bottom: 0;
	background-color: #ffffff;
}

#offsetCapacityTable th, #offsetCapacityTable td {
	border: 1px solid #dee2e6;
	padding: 6px 8px;
	vertical-align: middle;
	font-size: 13px;
	background-color: #ffffff;
	color: inherit;
}

#offsetCapacityTable th {
	font-weight: 600;
	white-space: normal;
	background-color: #f8f9fa;
}

#offsetCapacityTable tbody td {
	cursor: pointer;
	user-select: none;
}

#offsetCapacityTable tbody tr.schedule-match td {
	background-color: #eef6ff;
}

#offsetCapacityTable tbody td.cell-selected {
	background-color: #0d6efd !important;
	color: #ffffff !important;
}

#offsetCapacityTable tbody td.cell-selected a {
	color: #ffffff !important;
}

.capacity-table .process-name-cell {
	text-align: left;
	font-weight: 500;
	padding-left: 10px;
	white-space: nowrap;
	overflow: hidden;
	text-overflow: ellipsis;
}

.capacity-table .date-cell {
	white-space: nowrap;
}

.capacity-table .num-cell {
	text-align: right;
	padding-right: 10px;
	font-weight: 500;
}

.action-link {
	color: #0d6efd;
	font-weight: 500;
	text-decoration: underline;
	cursor: pointer;
}

.action-link:hover {
	color: #0a58ca;
}

.delete-link {
	color: #dc3545;
	font-weight: 500;
	text-decoration: underline;
	cursor: pointer;
}

.delete-link:hover {
	color: #b02a37;
}

@media ( max-width : 768px) {
	.filter-bar-row {
		flex-direction: column;
		align-items: stretch;
	}
	.filter-control {
		min-width: 0;
		width: 100%;
	}
	.search-btn-compact {
		justify-content: center;
	}
	.entry-row-box {
		flex-wrap: wrap;
		align-items: stretch;
	}
	.entry-col, .entry-col-type {
		flex: 1 1 100%;
		min-width: 0;
	}
	.entry-top-header-spacer {
		display: none;
	}
	.capacity-table {
		min-width: 860px;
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
		<div class="page-header mb-2">
			<div>
				<h1 class="page-title">Offset Capacity Master</h1>
			</div>
		</div>

		<c:if test="${not empty errorMessage}">
			<div class="alert-custom alert-custom-danger mb-3" role="alert">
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
			<div class="alert-custom alert-custom-success mb-3" role="alert">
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
				<div class="row g-4 align-items-center">

					<!-- Type Dropdown, Compact Search Button & Last Job Schedule Date on Same Row -->
					<form id="offsetMasterFilterForm"
						action="<c:out value='${offsetMasterSearchUrl}'/>" method="post"
						class="filter-bar-row">

						<div class="filter-group">
							<label for="machineTypeSelect" class="filter-label">Type:</label>
							<select id="machineTypeSelect" name="machineName"
								class="form-select form-select-sm filter-control">
								<c:forEach var="machine" items="${machineNames}">
									<option value="<c:out value='${machine}'/>"
										<c:if test="${selectedMachine eq machine}">selected="selected"</c:if>>
										<c:out value="${machine}" />
									</option>
								</c:forEach>
							</select>
							<button type="submit" id="searchMachineBtn"
								class="btn btn-primary btn-sm search-btn-compact">
								<i class="bi bi-search"></i> <span>Search</span>
							</button>
						</div>

						<div class="filter-group">
							<label for="lastJobScheduleDate" class="filter-label">Last
								Job Schedule Date:</label>
							<c:if
								test="${empty formattedScheduleDate and not empty lastJobScheduleDate}">
								<fmt:formatDate var="formattedScheduleDate"
									value="${lastJobScheduleDate}" pattern="dd-MMM-yyyy" />
							</c:if>
							<input type="text" id="lastJobScheduleDate"
								name="lastJobScheduleDate"
								value="<c:out value='${formattedScheduleDate}'/>"
								placeholder="dd-MMM-yyyy" readonly="readonly"
								class="form-control form-control-sm filter-control" />
						</div>
					</form>

					<!-- Capacity Table (Non-Scrollable Height) -->
					<div class="capacity-table-wrapper">
						<table id="offsetCapacityTable" class="table capacity-table">
							<thead>
								<tr>
									<th style="width: 8%;">Serial No</th>
									<th style="width: 18%;">Process Name</th>
									<th style="width: 12%;">From Date</th>
									<th style="width: 12%;">To Date</th>
									<th style="width: 13%;">Total Capacity</th>
									<th style="width: 13%;">Routine Capacity</th>
									<th style="width: 12%;">Modify</th>
									<th style="width: 12%;">Delete</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach var="row" items="${offsetMasterList}"
									varStatus="loop">
									<fmt:formatDate var="fromIso" value="${row.fromDate}"
										pattern="yyyy-MM-dd" />
									<fmt:formatDate var="toIso" value="${row.toDate}"
										pattern="yyyy-MM-dd" />
									<c:set var="rowLastDate"
										value="${not empty toIso and (empty fromIso or toIso ge fromIso) ? toIso : fromIso}" />

									<c:url var="modifyUrl" value="/offset-master-modify">
										<c:param name="id" value="${row.offsetMasterAutoId}" />
									</c:url>
									<c:url var="deletePageUrl" value="/offset-master-delete">
										<c:param name="id" value="${row.offsetMasterAutoId}" />
										<c:param name="machineName" value="${row.machineName}" />
									</c:url>

									<tr data-machine-name="<c:out value='${row.machineName}'/>"
										data-from-date="<c:out value='${fromIso}'/>"
										data-to-date="<c:out value='${toIso}'/>"
										data-last-date="<c:out value='${rowLastDate}'/>">
										<td>${loop.index + 1}</td>
										<td class="process-name-cell"
											title="<c:out value='${row.machineName}'/>"><c:out
												value="${row.machineName}" /></td>
										<td class="date-cell"><c:if
												test="${not empty row.fromDate}">
												<fmt:formatDate value="${row.fromDate}"
													pattern="dd-MMM-yyyy" />
											</c:if></td>
										<td class="date-cell"><c:if
												test="${not empty row.toDate}">
												<fmt:formatDate value="${row.toDate}" pattern="dd-MMM-yyyy" />
											</c:if></td>
										<td class="num-cell"><c:out
												value="${row.totalCapacity != null ? row.totalCapacity : 0}" /></td>
										<td class="num-cell"><c:out
												value="${row.routineCapacity != null ? row.routineCapacity : 0}" /></td>
										<td><a href="<c:out value='${modifyUrl}'/>"
											class="action-link">Modify</a></td>
										<td><a href="<c:out value='${deletePageUrl}'/>"
											class="delete-link">Delete</a></td>
									</tr>
								</c:forEach>

								<c:if test="${empty offsetMasterList}">
									<tr>
										<td colspan="8" class="text-center py-3 text-muted">No
											offset master records found.</td>
									</tr>
								</c:if>
							</tbody>
						</table>
					</div>

					<!-- Single Row with Top Headers Before Exit Button -->
					<form id="offsetCapacityEntryForm"
						action="<c:out value='${offsetMasterSaveUrl}'/>" method="post"
						class="entry-row-box">
						<div class="entry-col entry-col-type">
							<label for="selectedTypeNameInput" class="entry-top-header">Type</label>
							<input type="text" id="selectedTypeNameInput"
								name="selectedTypeName"
								value="<c:out value='${selectedMachine}'/>" readonly="readonly"
								class="form-control form-control-sm" />
						</div>

						<div class="entry-col">
							<label for="entryFromDate" class="entry-top-header">From
								Date</label> <input type="date" id="entryFromDate" name="fromDate"
								class="form-control form-control-sm" />
						</div>

						<div class="entry-col">
							<label for="entryToDate" class="entry-top-header">To Date</label>
							<input type="date" id="entryToDate" name="toDate"
								class="form-control form-control-sm" />
						</div>

						<div class="entry-col">
							<label for="extraField1" class="entry-top-header">Field 1</label>
							<input type="text" id="extraField1" name="extraField1"
								class="form-control form-control-sm" />
						</div>

						<div class="entry-col">
							<label for="extraField2" class="entry-top-header">Field 2</label>
							<input type="text" id="extraField2" name="extraField2"
								class="form-control form-control-sm" />
						</div>

						<div class="entry-col entry-col-btn">
							<span class="entry-top-header entry-top-header-spacer">Save</span>
							<button type="submit" id="saveEntryBtn"
								class="btn btn-success btn-sm search-btn-compact">
								<i class="bi bi-check-lg"></i> <span>Save</span>
							</button>
						</div>
					</form>

					<!-- Action Buttons -->
					<div
						class="d-flex justify-content-center gap-2 pt-2 mt-3 border-top">
						<button type="button" class="btn-custom btn-custom-secondary px-4"
							onclick="exitCapacityPage()">
							<i class="bi bi-box-arrow-left me-1"></i> Exit
						</button>
					</div>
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
			const filterForm = document.getElementById("offsetMasterFilterForm");
			const entryForm = document.getElementById("offsetCapacityEntryForm");
			const capacityTable = document.getElementById("offsetCapacityTable");
			const machineTypeSelect = document.getElementById("machineTypeSelect");
			const scheduleDateInput = document.getElementById("lastJobScheduleDate");
			const selectedTypeNameInput = document.getElementById("selectedTypeNameInput");
			const entryFromDate = document.getElementById("entryFromDate");
			const entryToDate = document.getElementById("entryToDate");
			const machineLastDates = {
				<c:forEach var="entry" items="${machineLastDatesMap}" varStatus="st">
					"<c:out value='${fn:escapeXml(entry.key)}'/>": "<c:out value='${entry.value}'/>"<c:if test="${!st.last}">,</c:if>
				</c:forEach>
			};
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

			function getTodayIsoDate() {
				const now = new Date();
				const year = now.getFullYear();
				const month = String(now.getMonth() + 1).padStart(2, "0");
				const day = String(now.getDate()).padStart(2, "0");
				return year + "-" + month + "-" + day;
			}

			function syncSelectedTypeName(selectedType) {
				if (selectedTypeNameInput) {
					selectedTypeNameInput.value = (selectedType || "").trim();
				}
			}

			function updateLastDateForSelectedMachine(selectedType) {
				if (!scheduleDateInput) {
					return;
				}
				const key = (selectedType || "").trim();
				if (Object.prototype.hasOwnProperty.call(machineLastDates, key)) {
					scheduleDateInput.value = machineLastDates[key] || "";
				} else {
					scheduleDateInput.value = "";
				}
			}

			if (filterForm) {
				filterForm.addEventListener("submit", function() {
					showLoader();
				});
			}

			if (entryForm) {
				entryForm.addEventListener("submit", function() {
					showLoader();
				});
			}

			if (machineTypeSelect) {
				machineTypeSelect.addEventListener("change", function() {
					updateLastDateForSelectedMachine(machineTypeSelect.value);
					syncSelectedTypeName(machineTypeSelect.value);
				});
			}

			if (capacityTable) {
				capacityTable.addEventListener("click", function(event) {
					if (event.target.closest("a.action-link, a.delete-link")) {
						showLoader();
						return;
					}

					const clickedCell = event.target.closest("tbody td");
					if (!clickedCell || !capacityTable.contains(clickedCell)) {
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
					if (!capacityTable.contains(event.target)) {
						clearSelectedCell();
					}
				});
			}

			window.exitCapacityPage = function() {
				showLoader();
				window.location.href = "<c:out value='${homeRedirectUrl}'/>";
			};

			const todayIso = getTodayIsoDate();
			if (entryFromDate && !entryFromDate.value) {
				entryFromDate.value = todayIso;
			}
			if (entryToDate && !entryToDate.value) {
				entryToDate.value = todayIso;
			}
			if (machineTypeSelect) {
				if (!selectedTypeNameInput.value) {
					syncSelectedTypeName(machineTypeSelect.value);
				}
				if (scheduleDateInput && !scheduleDateInput.value) {
					updateLastDateForSelectedMachine(machineTypeSelect.value);
				}
			}

			window.addEventListener("pageshow", hideLoader);
		})();
	</script>

</body>
</html>