<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Help - Job Search Tree</title>

<!-- SEO Optimization -->
<meta name="description" content="Job Process Master - Printography">
<meta name="author" content="Printography">

<link rel="icon" type="image/png"
	href="${pageContext.request.contextPath}/assets/images/fevicon.png">

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/libs/bootstrap/css/bootstrap.min.css">

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/libs/bootstrap-icons/bootstrap-icons.css">

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/main.css">

<style>
	.help-container { max-width: 1050px; }
	.tree-scroll { max-height: 48vh; overflow-y: auto; }
	.tree-row { cursor: pointer; user-select: none; }
	.tree-row:hover { background-color: #f8f9fa; }
	.tree-toggle-btn { width: 26px; height: 26px; line-height: 1; }
	.tree-sub-list { display: none; }
	.tree-sub-item { cursor: pointer; transition: background-color 0.15s ease; }
	.tree-sub-item:hover { background-color: #eef4ff; }
	.tree-sub-item.selected-sub { background-color: #dbeafe; color: #1e3a8a; font-weight: 600; }
	#global-loader { display: none; z-index: 9999; background: rgba(255, 255, 255, 0.75); }
</style>
</head>

<body>

	<!-- Global Loader Overlay -->
	<div id="global-loader"
		class="position-fixed top-0 start-0 w-100 h-100 justify-content-center align-items-center">
		<div class="spinner-border text-primary" role="status">
			<span class="visually-hidden">Loading...</span>
		</div>
	</div>

	<div class="main-wrapper">

		<jsp:include page="/WEB-INF/views/pages/header.jsp" />

		<!-- Left-Aligned Page Header -->
		<div class="page-header">
			<div>
				<h1 class="page-title">Help</h1>
			</div>
		</div>

		<form:form modelAttribute="command"
			action="${pageContext.request.contextPath}/job-procesMaster"
			method="POST" id="processMasterForm" autocomplete="off">

			<input type="hidden" id="selectedCategoryId" name="selectedCategoryId"
				value="<c:out value='${selectedCategoryId}' />" />
			<input type="hidden" id="selectedSubCategoryId" name="selectedSubCategoryId"
				value="<c:out value='${selectedSubCategoryId}' />" />

		<!-- 	<div class="container-fluid help-container mx-auto px-3 mb-4"> -->

				<!-- Alerts -->
				<c:if test="${not empty errorMessage}">
					<div class="alert alert-danger alert-dismissible fade show shadow-sm mb-3" role="alert">
						<div class="d-flex align-items-center gap-2">
							<i class="bi bi-exclamation-triangle-fill fs-5"></i>
							<div>
								<strong>Error:</strong> <c:out value="${errorMessage}" />
							</div>
						</div>
						<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
					</div>
				</c:if>

				<c:if test="${not empty successMessage}">
					<div class="alert alert-success alert-dismissible fade show shadow-sm mb-3" role="alert">
						<div class="d-flex align-items-center gap-2">
							<i class="bi bi-check-circle-fill fs-5"></i>
							<div>
								<strong>Success:</strong> <c:out value="${successMessage}" />
							</div>
						</div>
						<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
					</div>
				</c:if>

				<!-- Main Card -->
				<div class="card border shadow-sm">
					<div class="card-body p-0">

						<fieldset class="po-fieldset mb-3">

							<!-- Card Top Bar: Left Title + Right Controls -->
							<div class="d-flex flex-column flex-md-row justify-content-between align-items-start align-items-md-center gap-2 pb-3 mb-3 border-bottom">
								<div class="text-start w-100">
									<h2 class="h6 fw-bold text-dark mb-0 d-flex align-items-center gap-2">
										<i class="bi bi-diagram-3-fill text-primary"></i>
										<span>Job Search Tree</span>
									</h2>
									<small class="text-muted">Browse categories and select a subcategory below</small>
								</div>

								<div class="d-flex flex-wrap align-items-center gap-2 w-100 w-md-auto justify-content-md-end">
									<div class="input-group input-group-sm" style="max-width: 240px;">
										<span class="input-group-text bg-white border-end-0">
											<i class="bi bi-search text-muted"></i>
										</span>
										<input type="text" id="treeSearchInput"
											class="form-control border-start-0"
											placeholder="Filter jobs..."
											oninput="filterTree(this.value)" />
									</div>
									<button type="button" class="btn btn-sm btn-outline-primary"
										onclick="setAllCategoriesExpanded(true)">
										<i class="bi bi-arrows-expand me-1"></i>Expand All
									</button>
									<button type="button" class="btn btn-sm btn-outline-secondary"
										onclick="setAllCategoriesExpanded(false)">
										<i class="bi bi-arrows-collapse me-1"></i>Collapse All
									</button>
								</div>
							</div>

							<!-- Tree Content -->
							<c:choose>
								<c:when test="${empty jobCategorySubcategoryList}">
									<div class="text-center text-muted py-5 border rounded bg-light">
										<i class="bi bi-folder-x fs-2 d-block mb-2"></i>
										No job categories or subcategories found.
									</div>
								</c:when>
								<c:otherwise>
									<c:set var="renderedCategoryIds" value="," />

									<div class="border rounded bg-white tree-scroll" id="jobCategoryTree">
										<c:forEach var="catRow" items="${jobCategorySubcategoryList}">
											<c:set var="catIdToken" value=",${catRow.jobCategoryMasterAutoId}," />

											<c:if test="${not fn:contains(renderedCategoryIds, catIdToken)}">
												<c:set var="renderedCategoryIds"
													value="${renderedCategoryIds}${catRow.jobCategoryMasterAutoId}," />

												<div class="tree-node border-bottom"
													data-category-id="<c:out value='${catRow.jobCategoryMasterAutoId}' />"
													data-category-name="<c:out value='${fn:toLowerCase(catRow.jobCategoryName)}' />">

													<!-- Category Row -->
													<div class="tree-row d-flex align-items-center gap-2 px-3 py-2"
														onclick="toggleCategoryNode('<c:out value='${catRow.jobCategoryMasterAutoId}' />')">
														<button type="button"
															class="btn btn-outline-primary btn-sm p-0 d-inline-flex align-items-center justify-content-center fw-bold tree-toggle-btn flex-shrink-0"
															id="toggle-btn-<c:out value='${catRow.jobCategoryMasterAutoId}' />"
															aria-expanded="false"
															aria-controls="sublist-<c:out value='${catRow.jobCategoryMasterAutoId}' />"
															onclick="event.stopPropagation(); toggleCategoryNode('<c:out value='${catRow.jobCategoryMasterAutoId}' />');">+</button>

														<i class="bi bi-folder-fill text-warning fs-5 flex-shrink-0"
															id="folder-icon-<c:out value='${catRow.jobCategoryMasterAutoId}' />"></i>

														<span class="fw-semibold text-dark text-break">
															<c:out value="${catRow.jobCategoryName}" />
														</span>
													</div>

													<!-- Subcategory List -->
													<ul class="list-unstyled mb-0 py-1 ps-5 pe-3 bg-light bg-opacity-50 border-top tree-sub-list"
														id="sublist-<c:out value='${catRow.jobCategoryMasterAutoId}' />">
														<c:forEach var="subRow" items="${jobCategorySubcategoryList}">
															<c:if test="${subRow.jobCategoryAutoId eq catRow.jobCategoryMasterAutoId}">
																<li class="tree-sub-item d-flex align-items-center gap-2 px-2 py-1 rounded my-1 text-secondary"
																	id="sub-item-<c:out value='${subRow.jobSubCategoryAutoId}' />"
																	data-category-id="<c:out value='${catRow.jobCategoryMasterAutoId}' />"
																	data-subcategory-id="<c:out value='${subRow.jobSubCategoryAutoId}' />"
																	data-subcategory-name="<c:out value='${fn:toLowerCase(subRow.jobSubCategoryName)}' />"
																	onclick="selectSubcategory('<c:out value='${catRow.jobCategoryMasterAutoId}' />', '<c:out value='${subRow.jobSubCategoryAutoId}' />', this)">
																	<i class="bi bi-file-earmark-text flex-shrink-0"></i>
																	<span class="text-break"><c:out value="${subRow.jobSubCategoryName}" /></span>
																</li>
															</c:if>
														</c:forEach>
													</ul>

												</div>
											</c:if>
										</c:forEach>
									</div>

									<div id="noFilterMatchMsg" class="text-center text-muted py-4 d-none">
										<i class="bi bi-search me-1"></i>No matching categories or subcategories found.
									</div>
								</c:otherwise>
							</c:choose>
						</fieldset>

						<!-- Card Footer -->
						<div class="d-flex flex-column flex-sm-row justify-content-between align-items-start align-items-sm-center gap-3 pt-3 border-top">
							<div class="text-muted small d-flex align-items-center gap-1" id="selectionSummary">
								<i class="bi bi-info-circle text-primary"></i>
								<span>Click <strong>+</strong> to expand or <strong>&minus;</strong> to collapse categories.</span>
							</div>

							<button type="button" class="btn btn-primary px-4 ms-sm-auto"
								id="exitBtn" onclick="exitToHome()">
								<i class="bi bi-box-arrow-left me-1"></i>Exit
							</button>
						</div>

					</div>
				</div>

			<!-- </div> -->

		</form:form>

		<jsp:include page="/WEB-INF/views/pages/footer.jsp" />

	</div>

	<script src="${pageContext.request.contextPath}/assets/libs/bootstrap/js/bootstrap.bundle.min.js"></script>

	<script>
		(function() {
			"use strict";

			const loader = document.getElementById("global-loader");
			const homeUrl = "${pageContext.request.contextPath}/home?mm=home";

			function showLoader() {
				if (loader) loader.style.display = "flex";
			}

			function hideLoader() {
				if (loader) loader.style.display = "none";
			}

			window.exitToHome = function() {
				showLoader();
				window.location.href = homeUrl;
			};

			function applyCategoryState(categoryId, expand) {
				const subList = document.getElementById("sublist-" + categoryId);
				const toggleBtn = document.getElementById("toggle-btn-" + categoryId);
				const folderIcon = document.getElementById("folder-icon-" + categoryId);

				if (!subList || !toggleBtn) return;

				subList.style.display = expand ? "block" : "none";
				toggleBtn.textContent = expand ? "\u2212" : "+";
				toggleBtn.setAttribute("aria-expanded", expand ? "true" : "false");

				if (folderIcon) {
					folderIcon.classList.toggle("bi-folder-fill", !expand);
					folderIcon.classList.toggle("bi-folder2-open", expand);
				}
			}

			window.toggleCategoryNode = function(categoryId) {
				const subList = document.getElementById("sublist-" + categoryId);
				if (!subList) return;
				applyCategoryState(categoryId, subList.style.display !== "block");
			};

			window.setAllCategoriesExpanded = function(expand) {
				document.querySelectorAll("#jobCategoryTree .tree-node").forEach(function(node) {
					const categoryId = node.getAttribute("data-category-id");
					if (categoryId) applyCategoryState(categoryId, expand);
				});
			};

			window.selectSubcategory = function(categoryId, subCategoryId, element) {
				document.querySelectorAll(".tree-sub-item.selected-sub").forEach(function(item) {
					item.classList.remove("selected-sub");
				});

				if (element) element.classList.add("selected-sub");

				const catInput = document.getElementById("selectedCategoryId");
				const subInput = document.getElementById("selectedSubCategoryId");
				if (catInput) catInput.value = categoryId;
				if (subInput) subInput.value = subCategoryId;

				const summary = document.getElementById("selectionSummary");
				const labelText = element ? element.textContent.trim() : "";
				if (summary && labelText) {
					summary.textContent = "";
					const icon = document.createElement("i");
					icon.className = "bi bi-check-circle-fill text-success";
					const span = document.createElement("span");
					span.appendChild(document.createTextNode("Selected: "));
					const strong = document.createElement("strong");
					strong.textContent = labelText;
					span.appendChild(strong);
					summary.appendChild(icon);
					summary.appendChild(span);
				}
			};

			window.filterTree = function(query) {
				const term = (query || "").trim().toLowerCase();
				const nodes = document.querySelectorAll("#jobCategoryTree .tree-node");
				const noMatchMsg = document.getElementById("noFilterMatchMsg");
				let visibleNodes = 0;

				nodes.forEach(function(node) {
					const catId = node.getAttribute("data-category-id");
					const catName = node.getAttribute("data-category-name") || "";
					const subItems = node.querySelectorAll(".tree-sub-item");
					let subMatched = false;

					subItems.forEach(function(item) {
						const subName = item.getAttribute("data-subcategory-name") || "";
						const match = !term || catName.includes(term) || subName.includes(term);
						item.classList.toggle("d-none", !match);
						if (subName.includes(term) && term) subMatched = true;
					});

					const showNode = !term || catName.includes(term) || subMatched;
					node.classList.toggle("d-none", !showNode);

					if (showNode) {
						visibleNodes++;
						if (term) applyCategoryState(catId, true);
					}
				});

				if (noMatchMsg) {
					noMatchMsg.classList.toggle("d-none", visibleNodes > 0 || !term);
				}
			};

			// Restore pre-selected subcategory if present on load
			window.addEventListener("DOMContentLoaded", function() {
				const savedCatId = document.getElementById("selectedCategoryId")?.value;
				const savedSubId = document.getElementById("selectedSubCategoryId")?.value;
				if (savedCatId) {
					applyCategoryState(savedCatId, true);
					if (savedSubId) {
						const el = document.getElementById("sub-item-" + savedSubId);
						if (el) selectSubcategory(savedCatId, savedSubId, el);
					}
				}
			});

			window.addEventListener("pageshow", hideLoader);
		})();
	</script>

</body>
</html>