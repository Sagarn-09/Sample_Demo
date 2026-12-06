<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<c:url var="homeRedirectUrl" value="/home">
	<c:param name="mm" value="home" />
</c:url>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Process-Master</title>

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

.process-table-wrapper {
	width: 100%;
	max-height: 380px;
	overflow: auto;
	border: 1px solid #dee2e6;
	border-radius: 4px;
	background-color: #ffffff;
}

.process-table {
	width: 100%;
	border-collapse: separate;
	border-spacing: 0;
	table-layout: fixed;
	text-align: center;
	margin-bottom: 0;
	background-color: #ffffff;
}

#processSelectTable thead th {
	position: sticky;
	top: 0;
	z-index: 2;
	font-weight: 600;
	white-space: normal;
	background-color: #f8f9fa;
	border-bottom: 1px solid #dee2e6;
	border-right: 1px solid #dee2e6;
	padding: 7px 8px;
	font-size: 13px;
}

#processSelectTable thead th:last-child {
	border-right: none;
}

#processSelectTable td {
	border-bottom: 1px solid #dee2e6;
	border-right: 1px solid #dee2e6;
	padding: 6px 8px;
	vertical-align: middle;
	font-size: 13px;
	background-color: #ffffff;
	color: inherit;
}

#processSelectTable td:last-child {
	border-right: none;
}

#processSelectTable tbody tr:last-child td {
	border-bottom: none;
}

#processSelectTable tbody td {
	cursor: pointer;
	user-select: none;
}

#processSelectTable tbody td.cell-selected {
	background-color: #0d6efd !important;
	color: #ffffff !important;
}

#processSelectTable tbody td.cell-selected a {
	color: #ffffff !important;
}

.process-table .process-name-cell {
	text-align: left;
	font-weight: 500;
	padding-left: 12px;
	white-space: nowrap;
	overflow: hidden;
	text-overflow: ellipsis;
}

.show-link {
	color: #0d6efd;
	font-weight: 500;
	text-decoration: underline;
	cursor: pointer;
}

.show-link:hover {
	color: #0a58ca;
}

@media ( max-width : 768px) {
	.process-table-wrapper {
		max-height: 240px;
	}
	.process-table {
		min-width: 520px;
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
				<h1 class="page-title">Production Capacity View</h1>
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

		<div class="row g-3 mb-3 justify-content-center">
			<div class="col-12 col-xl-11">
				<div class="card border-light shadow-sm compact-card">

					<!-- Scrollable 3-Column Process Table -->
					<div class="process-table-wrapper">
						<table id="processSelectTable"
							class="table process-table">
							<thead>
								<tr>
									<th style="width: 10%;">Serial.No</th>
									<th style="width: 35%;">ProcessName</th>
									<th style="width: 10%;">Select</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach var="process" items="${processNames}"
									varStatus="loop">
									<tr>
										<td>${loop.index + 1}</td>
										<td class="process-name-cell"
											title="<c:out value='${process}'/>"><c:out
												value="${process}" /></td>
										<td><a href="<c:out value='${homeRedirectUrl}'/>"
											class="show-link">Show</a></td>
									</tr>
								</c:forEach>

								<c:if test="${empty processNames}">
									<tr>
										<td colspan="3" class="text-center py-3 text-muted">No
											process names found.</td>
									</tr>
								</c:if>
							</tbody>
						</table>
					</div>

					<!-- Action Buttons -->
					<div
						class="d-flex justify-content-center gap-2 pt-2 mt-3 border-top">
						<button type="button" class="btn-custom btn-custom-secondary px-4"
							onclick="exitRequisitionPage()">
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
			const processTable = document.getElementById("processSelectTable");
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

			if (processTable) {
				processTable.addEventListener("click", function(event) {
					if (event.target.closest(".show-link")) {
						showLoader();
						return;
					}

					const clickedCell = event.target.closest("tbody td");
					if (!clickedCell || !processTable.contains(clickedCell)) {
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
					if (!processTable.contains(event.target)) {
						clearSelectedCell();
					}
				});
			}

			window.exitRequisitionPage = function() {
				showLoader();
				window.location.href = "${pageContext.request.contextPath}/home?mm=home";
			};

			window.addEventListener("pageshow", hideLoader);
		})();
	</script>

</body>
</html>