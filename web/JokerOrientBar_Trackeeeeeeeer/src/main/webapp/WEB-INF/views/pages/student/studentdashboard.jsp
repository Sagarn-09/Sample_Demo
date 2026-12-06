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
<style>
body {
	/* background: linear-gradient(135deg, #f4f7f6 0%, #e9ecef 100%); */
	
	background: linear-gradient(rgba(0, 0, 0, 0.4), rgba(0, 0, 0, 0.4)), url('${pageContext.request.contextPath}/assets/images/background.png') no-repeat center center fixed;
	background-size: cover;
	min-height: 100vh;
	display: flex;
	flex-direction: column;
	align-items: center;
	justify-content: center;
	margin: 0;
	padding: 40px 20px;
}

.profile-container {
	width: 100%;
	max-width: 1100px;
}

.public-card {
	background: #ffffff;
	border-radius: 16px;
	box-shadow: 0 12px 35px rgba(0, 0, 0, 0.08);
	border: none;
	overflow: hidden;
}
</style>
<script>
    function encodeAndSubmit(event) {
        event.preventDefault();
        const plainPasswordInput = document.getElementById('plainPassword');
        const errorMsg = document.getElementById('passwordRequiredMsg');
        const plainPassword = plainPasswordInput.value.trim();
        
        // Check if password field is empty
        if (!plainPassword) {
            errorMsg.style.display = 'block';
            plainPasswordInput.classList.add('is-invalid');
            return;
        } else {
            errorMsg.style.display = 'none';
            plainPasswordInput.classList.remove('is-invalid');
        }

        // Base64 encode and submit
        document.getElementById('encodedPassword').value = btoa(plainPassword);
        document.getElementById('unlockForm').submit();
    }
</script>
</head>
<body>

	<div class="profile-container">
		<div class="public-card p-4 p-md-5">

			<!-- 1. Password Protection Gate -->
			<c:if test="${passwordProtected == true}">
				<div class="text-center py-4 px-3">
					<div class="mb-3 text-primary">
						<i class="bi bi-shield-lock display-1"></i>
					</div>
					<h3 class="fw-bold text-dark mb-2">Protected Student Record</h3>
					<p class="text-muted mb-4">Please enter the security access password to view details.</p>

					<c:if test="${not empty passwordError}">
						<div class="alert alert-danger py-2 mb-3 mx-auto" style="max-width: 400px;">
							<i class="bi bi-exclamation-triangle-fill me-1"></i> ${passwordError}
						</div>
					</c:if>

					<form id="unlockForm" method="GET" action="${pageContext.request.contextPath}/students" class="mx-auto text-start" style="max-width: 400px;" onsubmit="encodeAndSubmit(event)">
						<input type="hidden" name="id" value="${param.id}">
						<!-- This hidden input will hold the Base64 encoded string -->
						<input type="hidden" name="accessPassword" id="encodedPassword">
						
						<div class="input-group mb-1 shadow-sm">
							<input type="password" id="plainPassword" class="form-control" placeholder="Enter access password" autofocus>
							<button class="btn btn-primary px-4" type="submit">Unlock</button>
						</div>
						<!-- Validation error message below the input -->
						<div id="passwordRequiredMsg" class="text-danger small mt-1" style="display: none;">
							<i class="bi bi-exclamation-circle me-1"></i> Access password is required.
						</div>
					</form>
				</div>
			</c:if>

			<!-- 2. Error / Not Found State -->
			<c:if test="${passwordProtected != true and not empty errorMessage}">
				<div class="text-center py-5 px-3">
					<div class="mb-4 text-danger">
						<i class="bi bi-shield-exclamation display-1"></i>
					</div>
					<h3 class="fw-bold text-dark mb-2">Access Restricted or Not Found</h3>
					<p class="text-muted mb-4 fs-6">${errorMessage}</p>
				</div>
			</c:if>

			<!-- 3. Success State with Valid Password and Data -->
			<c:if test="${passwordProtected != true and empty errorMessage and not empty student}">
				<div
					class="page-header border-bottom pb-3 mb-4 d-flex flex-column flex-md-row justify-content-between align-items-md-center gap-3">
					<div>
						<h1 class="page-title fs-3 fw-bold text-dark">Student Profile & Documents</h1>
						<p class="page-subtitle text-muted mb-0">Detailed view of credentials and marksheets.</p>
					</div>
					<div>
						<span
							class="badge bg-success bg-opacity-10 text-success border border-success border-opacity-25 px-3 py-2 rounded-pill fw-semibold">
							<i class="bi bi-patch-check-fill me-1"></i> Verified Student
						</span>
					</div>
				</div>

				<div class="card border-light shadow-sm p-4 mb-4 bg-light rounded-3">
					<h5 class="fw-bold mb-3 text-secondary">Personal Information</h5>
					<div class="row g-3">
						<div class="col-md-3 col-6">
							<strong>Serial Number:</strong><br> <span class="text-muted">${student.serialNumber}</span>
						</div>
						<div class="col-md-3 col-6">
							<strong>Candidate Name:</strong><br> <span
								class="text-muted">${student.name}</span>
						</div>
						<div class="col-md-3 col-6">
							<strong>Email Address:</strong><br> <span
								class="text-muted text-break">${student.email}</span>
						</div>
						<div class="col-md-3 col-6">
							<strong>Mobile Number:</strong><br> <span class="text-muted">${student.mobileNo}</span>
						</div>
					</div>
				</div>

				<div class="table-card-custom border rounded-3 overflow-hidden mb-4">
					<h5 class="fw-bold p-3 mb-0 bg-white border-bottom">Attached Documents &amp; Marksheets</h5>
					<div class="table-responsive">
						<table
							class="table-custom align-middle mb-0 w-100 table table-hover">
							<thead class="table-light">
								<tr>
									<th class="ps-3">Type</th>
									<th>Document Title</th>
									<th>Uploaded On</th>
									<th class="text-center pe-3">Action</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach items="${student.documents}" var="doc">
									<tr>
										<td class="ps-3"><span class="badge bg-secondary">${doc.documentType}</span></td>
										<td class="fw-medium text-dark">${doc.title}</td>
										<td class="text-muted"><fmt:formatDate
												value="${doc.createdOn}" pattern="dd-MM-yyyy HH:mm" /></td>
										<td class="text-center pe-3"><a
											href="${pageContext.request.contextPath}/viewFile/${doc.filePath}"
											target="_blank" class="btn btn-sm btn-outline-primary me-2"
											title="Open File"> <i class="bi bi-eye"></i> Open
										</a> <a
											href="${pageContext.request.contextPath}/downloadFile/${doc.filePath}"
											class="btn btn-sm btn-outline-success" title="Download File">
												<i class="bi bi-download"></i> Download
										</a></td>
									</tr>
								</c:forEach>
								<c:if test="${empty student.documents}">
									<tr>
										<td colspan="4" class="text-center py-4 text-muted">No
											documents uploaded for this candidate.</td>
									</tr>
								</c:if>
							</tbody>
						</table>
					</div>
				</div>
			</c:if>

			<!-- Minimal Footer inside Card Layout -->
			<div class="pt-3 mt-4 border-top text-center text-muted small">
				&copy; 2026 Powered by 
				<a href="https://www.printography.com/" target="_blank">Printography Systems (India) Pvt. Ltd.</a>
				All rights reserved
			</div>

		</div>
	</div>

	<!-- Local Third-Party Libraries Script dependencies -->
	<script
		src="${pageContext.request.contextPath}/assets/libs/bootstrap/js/bootstrap.bundle.min.js"></script>

</body>
</html>