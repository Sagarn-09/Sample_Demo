<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title><c:choose>
		<c:when test="${not empty student.id && student.id > 0}">Edit Student</c:when>
		<c:otherwise>Register Student</c:otherwise>
	</c:choose></title>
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
				<h1 class="page-title">
					<c:choose>
						<c:when test="${not empty student.id && student.id > 0}">Edit Student Profile</c:when>
						<c:otherwise>Student Registration &amp; Uploads</c:otherwise>
					</c:choose>
				</h1>
				<p class="page-subtitle">
					<c:choose>
						<c:when test="${not empty student.id && student.id > 0}">Update candidate profile details and documents.</c:when>
						<c:otherwise>Add or edit unique candidate profile details with dynamic certificates and marksheets.</c:otherwise>
					</c:choose>
				</p>
			</div>
			<nav aria-label="breadcrumb">
				<ol class="breadcrumb mb-0">
					<li class="breadcrumb-item"><a
						href="${pageContext.request.contextPath}/home"
						class="text-decoration-none text-muted-green">Home</a></li>
					<li class="breadcrumb-item text-muted-green">Student</li>
					<li class="breadcrumb-item active text-main" aria-current="page">
						<c:choose>
							<c:when test="${not empty student.id && student.id > 0}">Edit Student</c:when>
							<c:otherwise>New Student</c:otherwise>
						</c:choose>
					</li>
				</ol>
			</nav>
		</div>

		<c:if test="${not empty errorMessage}">
			<div class="alert-custom alert-custom-danger mb-4" role="alert">
				<i class="bi bi-exclamation-triangle-fill alert-custom-icon"></i>
				<div class="alert-custom-content">
					<strong>Error:</strong>
					<c:out value="${errorMessage}" />
				</div>
			</div>
		</c:if>

		<div class="card border-light shadow-sm p-4 mb-4">
			<form:form modelAttribute="student"
				action="${pageContext.request.contextPath}/save-student?mm=add-student"
				method="POST" enctype="multipart/form-data" id="studentForm"
				onsubmit="return validateForm()">
				<form:hidden path="id" />

				<div class="row g-3">
					<div class="col-md-12">
						<label for="serialNumber" class="form-label-custom">Serial
							Number <span class="text-danger">*</span>
						</label>
						<form:input path="serialNumber" id="serialNumber"
							cssClass="form-control-custom"
							placeholder="Enter serial number (e.g. SN-001)" maxlength="50"
							autocomplete="off" />
						<div class="form-text">Example: SN-001 or enter manually.</div>
						<span id="error-serial" class="text-danger small d-none mt-1">Serial
							number is required.</span>
					</div>
					<div class="col-md-4">
						<label for="name" class="form-label-custom">Candidate Full
							Name <span class="text-danger">*</span>
						</label>
						<form:input path="name" cssClass="form-control-custom"
							placeholder="Enter full name" maxlength="100" autocomplete="off" />
						<div class="form-text">Example: John Doe, Jane Smith (Max
							100 characters).</div>
						<span id="error-name" class="text-danger small d-none mt-1">Candidate
							name is required.</span>
					</div>
					<div class="col-md-4">
						<label for="email" class="form-label-custom">Email Address
							<span class="text-danger">*</span>
						</label>
						<form:input path="email" type="email"
							cssClass="form-control-custom" placeholder="candidate@email.com"
							maxlength="100" autocomplete="off" />
						<div class="form-text">Example: name@example.com format.</div>
						<span id="error-email" class="text-danger small d-none mt-1">A
							valid email address is required.</span>
					</div>
					<div class="col-md-4">
						<label for="mobileNo" class="form-label-custom">Mobile
							Number <span class="text-danger">*</span>
						</label>
						<form:input path="mobileNo" cssClass="form-control-custom"
							placeholder="9876543210" maxlength="10" autocomplete="off" />
						<div class="form-text">Example: 9876543210 (10-digit mobile
							number).</div>
						<span id="error-mobile" class="text-danger small d-none mt-1">Valid
							10-digit mobile number is required.</span>
					</div>

					<hr class="my-4">

					<!-- Dynamic Document Section -->
					<div class="col-12">
						<div
							class="d-flex justify-content-between align-items-center mb-3">
							<h5 class="mb-0">Student Documents</h5>
							<button type="button" class="btn btn-sm btn-outline-primary"
								id="addDocRowBtn">
								<i class="bi bi-plus-circle me-1"></i> Add Document
							</button>
						</div>

						<div id="documentContainer">
							<c:choose>
								<c:when test="${not empty student.documents}">
									<c:forEach var="doc" items="${student.documents}"
										varStatus="status">
										<div
											class="row g-2 align-items-center document-row mb-3 border p-3 rounded bg-light">

											<input type="hidden" name="docIds" value="${doc.id}" />

											<div class="col-md-4">
												<label class="form-label-custom">Document Title <span
													class="text-danger">*</span></label> <input type="text"
													name="docTitles" value="${doc.title}"
													class="form-control-custom doc-title-input"
													placeholder="e.g. 1st Sem or 2nd Sem" maxlength="100" /> <span
													class="text-danger small d-none mt-1 error-doc-title">Document
													title is required.</span>
											</div>
											<div class="col-md-3">
												<label class="form-label-custom">Document Type</label> <select
													name="docTypes" class="form-select-custom">
													<option value="CERTIFICATE"
														${doc.documentType == 'CERTIFICATE' ? 'selected' : ''}>Certificate</option>
													<option value="MARKSHEET"
														${doc.documentType == 'MARKSHEET' ? 'selected' : ''}>Marksheet</option>
													<option value="OTHER"
														${doc.documentType == 'OTHER' ? 'selected' : ''}>Other</option>
												</select>
											</div>
											<div class="col-md-4">
												<label class="form-label-custom">File (PNG, JPEG,
													PDF) <small class="text-muted">(Leave blank to keep
														existing)</small>
												</label> <input type="file" name="documentFiles"
													class="form-control-custom doc-file-input"
													accept=".png, .jpg, .jpeg, .pdf" /> <input type="hidden"
													name="existingFilePaths" value="${doc.filePath}" />
												<c:if test="${not empty doc.filePath}">
													<a
														href="${pageContext.request.contextPath}/viewFile/${doc.filePath}"
														target="_blank" class="small text-primary d-block mt-1">
														<i class="bi bi-file-earmark-text"></i> View Current File
													</a>
												</c:if>
												<span class="text-danger small d-none mt-1 error-doc-file">Only
													PNG, JPEG, and PDF files are allowed.</span>
											</div>
											<div class="col-md-1 text-end mt-4">
												<button type="button"
													class="btn btn-danger btn-sm removeDocRowBtn">
													<i class="bi bi-trash"></i>
												</button>
											</div>
										</div>
									</c:forEach>
								</c:when>
								<c:otherwise>
									<div
										class="row g-2 align-items-center document-row mb-3 border p-3 rounded bg-light">
										<div class="col-md-4">
											<label class="form-label-custom">Document Title <span
												class="text-danger">*</span></label> <input type="text"
												name="docTitles" class="form-control-custom doc-title-input"
												placeholder="e.g. 1st Sem or 2nd Sem" maxlength="100" /> <span
												class="text-danger small d-none mt-1 error-doc-title">Document
												title is required.</span>
										</div>
										<div class="col-md-3">
											<label class="form-label-custom">Document Type</label> <select
												name="docTypes" class="form-select-custom">
												<option value="CERTIFICATE">Certificate</option>
												<option value="MARKSHEET">Marksheet</option>
												<option value="OTHER">Other</option>
											</select>
										</div>
										<div class="col-md-4">
											<label class="form-label-custom">Upload File <span
												class="text-danger">*</span> <small class="text-muted">(PNG,
													JPEG, PDF)</small></label> <input type="file" name="documentFiles"
												class="form-control-custom doc-file-input"
												accept=".png, .jpg, .jpeg, .pdf" /> <input type="hidden"
												name="existingFilePaths" value="" /> <span
												class="text-danger small d-none mt-1 error-doc-file">Document
												file (PNG, JPEG, PDF) is required.</span>
										</div>
										<div class="col-md-1 text-end mt-4">
											<button type="button"
												class="btn btn-danger btn-sm removeDocRowBtn">
												<i class="bi bi-trash"></i>
											</button>
										</div>
									</div>
								</c:otherwise>
							</c:choose>
						</div>
					</div>

					<div class="col-12 mt-4 text-end">
						<button type="submit" class="btn-custom btn-custom-primary">
							<i class="bi bi-save me-1"></i>
							<c:choose>
								<c:when test="${not empty student.id && student.id > 0}">Update Student Record</c:when>
								<c:otherwise>Save Student Record</c:otherwise>
							</c:choose>
						</button>
					</div>

				</div>
			</form:form>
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

	<script>
	function validateForm() {
		var isValid = true;

		// Grab field elements safely
		var serialField = document.getElementById("serialNumber");
		var nameField = document.getElementById("name");
		var emailField = document.getElementById("email");
		var mobileField = document.getElementById("mobileNo");

		// Grab error spans safely
		var errorSerial = document.getElementById("error-serial");
		var errorName = document.getElementById("error-name");
		var errorEmail = document.getElementById("error-email");
		var errorMobile = document.getElementById("error-mobile");

		// Clear previous main errors if elements exist
		if (errorSerial) errorSerial.classList.add("d-none");
		if (errorName) errorName.classList.add("d-none");
		if (errorEmail) errorEmail.classList.add("d-none");
		if (errorMobile) errorMobile.classList.add("d-none");

		var serialNumber = serialField ? serialField.value.trim() : "";
		var name = nameField ? nameField.value.trim() : "";
		var email = emailField ? emailField.value.trim() : "";
		var mobileNo = mobileField ? mobileField.value.trim() : "";

		// 0. Serial Number Validation
		if (serialNumber === "") {
			if (errorSerial) {
				errorSerial.innerText = "Serial number is required.";
				errorSerial.classList.remove("d-none");
			}
			if (serialField) serialField.focus();
			isValid = false;
		}

		// 1. Name Validation
		if (name === "") {
			if (errorName) {
				errorName.innerText = "Candidate name is required.";
				errorName.classList.remove("d-none");
			}
			if (nameField && isValid) nameField.focus();
			isValid = false;
		}

		// 2. Email Validation
		var emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
		if (email === "") {
			if (errorEmail) {
				errorEmail.innerText = "Email address is required.";
				errorEmail.classList.remove("d-none");
			}
			if (emailField && isValid) emailField.focus();
			isValid = false;
		} else if (!emailRegex.test(email)) {
			if (errorEmail) {
				errorEmail.innerText = "Please enter a valid email address format.";
				errorEmail.classList.remove("d-none");
			}
			if (emailField && isValid) emailField.focus();
			isValid = false;
		}

		// 3. Mobile Validation
		var mobileRegex = /^[0-9]{10}$/;
		if (mobileNo === "") {
			if (errorMobile) {
				errorMobile.innerText = "Mobile number is required.";
				errorMobile.classList.remove("d-none");
			}
			if (mobileField && isValid) mobileField.focus();
			isValid = false;
		} else if (!mobileRegex.test(mobileNo)) {
			if (errorMobile) {
				errorMobile.innerText = "Please enter a valid 10-digit mobile number.";
				errorMobile.classList.remove("d-none");
			}
			if (mobileField && isValid) mobileField.focus();
			isValid = false;
		}

		// 4. Validate Dynamic Document Rows & File Extensions (PNG, JPEG, PDF)
		var docRows = document.querySelectorAll('.document-row');
		var allowedExtensions = /(\.jpg|\.jpeg|\.png|\.pdf)$/i;

		docRows.forEach(function(row) {
			var titleInput = row.querySelector('.doc-title-input');
			var fileInput = row.querySelector('.doc-file-input');
			var existingPathInput = row.querySelector('input[name="existingFilePaths"]');
			
			var errorTitle = row.querySelector('.error-doc-title');
			var errorFile = row.querySelector('.error-doc-file');

			if (errorTitle) errorTitle.classList.add('d-none');
			if (errorFile) errorFile.classList.add('d-none');

			var titleVal = titleInput ? titleInput.value.trim() : "";
			var hasExistingFile = existingPathInput && existingPathInput.value.trim() !== "";
			var hasUploadedFile = fileInput && fileInput.files.length > 0;

			if (titleVal === "") {
				if (errorTitle) {
					errorTitle.innerText = "Document title (e.g. 1st Sem / 2nd Sem) is required.";
					errorTitle.classList.remove('d-none');
				}
				if (titleInput && isValid) titleInput.focus();
				isValid = false;
			}

			if (!hasExistingFile && !hasUploadedFile) {
				if (errorFile) {
					errorFile.innerText = "Document file (PNG, JPEG, PDF) is required.";
					errorFile.classList.remove('d-none');
				}
				if (fileInput && isValid) fileInput.focus();
				isValid = false;
			} else if (hasUploadedFile) {
				var filePath = fileInput.value;
				if (!allowedExtensions.exec(filePath)) {
					if (errorFile) {
						errorFile.innerText = "Only PNG, JPEG, and PDF files are allowed.";
						errorFile.classList.remove('d-none');
					}
					if (fileInput && isValid) fileInput.focus();
					isValid = false;
				}
			}
		});

		return isValid;
	}

	// Add Document Row Dynamic Handler
	document.getElementById('addDocRowBtn').addEventListener('click', function () {
	    const container = document.getElementById('documentContainer');
	    const newRow = document.createElement('div');
	    newRow.className = 'row g-2 align-items-center document-row mb-3 border p-3 rounded bg-light';
	    newRow.innerHTML = `
	        <input type="hidden" name="docIds" value="" />
	        <div class="col-md-4">
	            <label class="form-label-custom">Document Title <span class="text-danger">*</span></label>
	            <input type="text" name="docTitles" class="form-control-custom doc-title-input" placeholder="e.g. 1st Sem or 2nd Sem" maxlength="100" />
	            <span class="text-danger small d-none mt-1 error-doc-title">Document title is required.</span>
	        </div>
	        <div class="col-md-3">
	            <label class="form-label-custom">Document Type</label>
	            <select name="docTypes" class="form-select-custom">
	                <option value="CERTIFICATE">Certificate</option>
	                <option value="MARKSHEET">Marksheet</option>
	                <option value="OTHER">Other</option>
	            </select>
	        </div>
	        <div class="col-md-4">
	            <label class="form-label-custom">Upload File <span class="text-danger">*</span> <small class="text-muted">(PNG, JPEG, PDF)</small></label>
	            <input type="file" name="documentFiles" class="form-control-custom doc-file-input" accept=".png, .jpg, .jpeg, .pdf" />
	            <input type="hidden" name="existingFilePaths" value="" />
	            <span class="text-danger small d-none mt-1 error-doc-file">Only PNG, JPEG, and PDF files are allowed.</span>
	        </div>
	        <div class="col-md-1 text-end mt-4">
	            <button type="button" class="btn btn-danger btn-sm removeDocRowBtn">
	                <i class="bi bi-trash"></i>
	            </button>
	        </div>
	    `;
	    container.appendChild(newRow);
	});

	// Remove Document Row Handler
	document.addEventListener('click', function (e) {
		if (e.target.closest('.removeDocRowBtn')) {
			const row = e.target.closest('.document-row');
			const totalRows = document.querySelectorAll('.document-row').length;
			if (totalRows > 1) {
				row.remove();
			} else {
				alert('At least one document entry row must remain.');
			}
		}
	});
</script>

</body>
</html>