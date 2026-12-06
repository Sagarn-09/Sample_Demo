<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Student Profile Details</title>
<link rel="icon" type="image/png"
	href="${pageContext.request.contextPath}/assets/images/fevicon.png">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/libs/bootstrap/css/bootstrap.min.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/libs/bootstrap-icons/bootstrap-icons.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/main.css">
</head>
<body>
	<jsp:include page="/WEB-INF/views/pages/sidebar.jsp" />

	<div class="main-wrapper">

		<jsp:include page="/WEB-INF/views/pages/header.jsp" />

		<div class="page-header">
			<div>
				<h1 class="page-title">Student Profile & Documents</h1>
				<p class="page-subtitle">Detailed view of credentials and
					Marksheets.</p>
			</div>
			<nav aria-label="breadcrumb">
				<ol class="breadcrumb mb-0">
					<li class="breadcrumb-item"><a
						href="${pageContext.request.contextPath}/home"
						class="text-decoration-none text-muted-green">Home</a></li>
					<li class="breadcrumb-item text-muted-green">Student</li>
					<li class="breadcrumb-item active text-main" aria-current="page">View
						Student</li>
				</ol>
			</nav>
		</div>

		<div class="card border-light shadow-sm p-4 mb-4">
			<h5 class="fw-bold mb-3">Personal Information</h5>
			<div class="row g-3">
				<div class="col-md-3">
					<strong>Serial Number:</strong><br> <span class="text-muted">${student.serialNumber}</span>
				</div>
				<div class="col-md-3">
					<strong>Candidate Name:</strong><br> <span class="text-muted">${student.name}</span>
				</div>
				<div class="col-md-3">
					<strong>Email Address:</strong><br> <span class="text-muted">${student.email}</span>
				</div>
				<div class="col-md-3">
					<strong>Mobile Number:</strong><br> <span class="text-muted">${student.mobileNo}</span>
				</div>
			</div>
		</div>

		<div class="table-card-custom">
			<h5 class="fw-bold p-3 mb-0">Attached Documents &amp; Marksheets</h5>
			<div class="table-responsive">
				<table class="table-custom align-middle">
					<thead>
						<tr>
							<th>Type</th>
							<th>Document Title</th>
							<th>Uploaded On</th>
							<th class="text-center">Action</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach items="${student.documents}" var="doc">
							<tr>
								<td><span class="badge bg-secondary">${doc.documentType}</span></td>
								<td>${doc.title}</td>
								<td><fmt:formatDate value="${doc.createdOn}"
										pattern="dd-MM-yyyy HH:mm" /></td>
								<td class="text-center"><a
									href="${pageContext.request.contextPath}/viewFile/${doc.filePath}"
									target="_blank" class="btn btn-sm btn-outline-primary me-2"
									title="Open File"> <i class="bi bi-eye"></i> Open
								</a>
								
								 <a
									href="${pageContext.request.contextPath}/downloadFile/${doc.filePath}"
									class="btn btn-sm btn-outline-success" title="Download File">
										<i class="bi bi-download"></i> Download
								</a></td>
							</tr>
						</c:forEach>
						<c:if test="${empty student.documents}">
							<tr>
								<td colspan="5" class="text-center py-4 text-muted">No
									documents uploaded for this candidate.</td>
							</tr>
						</c:if>
					</tbody>
				</table>
			</div>
		</div>

		<jsp:include page="/WEB-INF/views/pages/footer.jsp" />

	</div>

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