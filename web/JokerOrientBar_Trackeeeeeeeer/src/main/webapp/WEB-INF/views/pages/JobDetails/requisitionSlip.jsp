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

<title>Job Requisition</title>

<!-- SEO Optimization -->
<meta name="description" content="Job Requisition - Printography">
<meta name="author" content="Printography">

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
	.section-box .form-control:not(:read-only),
	.section-box .form-select:not(:disabled) {
		background-color: #ffffff;
	}
</style>
</head>

<body>

	<!-- Global Loader Overlay Element -->
	<div id="global-loader"
		style="display: none; position: fixed; top: 0; left: 0; width: 100%; height: 100%; background: rgba(255, 255, 255, 0.7); z-index: 9999; justify-content: center; align-items: center;">
		<div class="spinner-border text-primary" role="status"
			style="width: 3rem; height: 3rem;">
			<span class="visually-hidden">Loading...</span>
		</div>
	</div>

	<div class="main-wrapper">

		<jsp:include page="/WEB-INF/views/pages/header.jsp" />

		<!-- START: Header Banner -->
		<div class="page-header">
			<div>
				<h1 class="page-title">Job Requisition</h1>
			</div>
		</div>
		<!-- END: Header Banner -->

		<form:form modelAttribute="command"
			action="${pageContext.request.contextPath}/job-requisition?mm=display-jobRequisition"
			method="POST" id="jobRequisitionForm">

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

			<!-- MAIN CARD WRAPPER -->
			<div class="card border-light shadow-sm p-4 mb-4">

				<!-- SINGLE COLUMN FULL-WIDTH STACK -->
				<div class="w-100">

					<fieldset class="po-fieldset mb-3">

						<div class="row g-3">
							<!-- Proof Date -->
							<div class="col-12 col-md-3">
								<div class="d-flex align-items-center gap-2">
									<label for="proofDate"
										class="form-label-custom mb-0 text-nowrap">Proof Date</label>
									<div class="input-group w-100" id="proofDatePicker">
										<form:input type="text" cssClass="form-control bg-white"
											path="proofDate" id="proofDate" placeholder="Select Date"
											data-input="true" autocomplete="off" />
										<button class="btn btn-outline-secondary" type="button"
											data-toggle="true">
											<i class="bi bi-calendar3"></i>
										</button>
									</div>
								</div>
							</div>


							<div class="col-12 col-md-3"></div>

							<!-- Job Size -->
							<div class="col-12 col-md-3">
								<div class="d-flex align-items-center gap-2">
									<label for="jobSize" class="form-label-custom mb-0 text-nowrap">
										Size</label>
									<form:input type="text" cssClass="form-control bg-white w-100"
										path="jobSize" id="jobSize"
										placeholder="Enter Job Size (e.g., A4)" />
								</div>
							</div>
						</div>
					</fieldset>

					<!-- 2. Book / Brochure / Leaflets / Answer Papers Section -->
					<fieldset class="po-fieldset mb-3">
						<div class="border rounded p-3 bg-light section-box">
							<!-- Checkbox Header inside the same box -->
							<div
								class="d-flex align-items-center gap-2 mb-3 pb-2 border-bottom">
								<input type="checkbox" class="form-check-input m-0"
									id="enableBookSection" value="true"> <label
									for="enableBookSection" class="form-check-label fw-bold mb-0">Book
									/ Brochure / Leaflets / Answer Papers</label>
							</div>

							<!-- Field Labels Header Row (Displayed only once) -->
							<div class="row g-2 align-items-center mb-2 d-none d-md-flex">
								<div class="col-md-4">
									<label class="form-label small fw-bold mb-0 text-muted">Section</label>
								</div>
								<div class="col-md-2">
									<label class="form-label small fw-bold mb-0 text-muted">Paper</label>
								</div>
								<div class="col-md-2">
									<label class="form-label small fw-bold mb-0 text-muted">GSM</label>
								</div>
								<div class="col-md-2">
									<label class="form-label small fw-bold mb-0 text-muted">Front
										Colour</label>
								</div>
								<div class="col-md-2">
									<label class="form-label small fw-bold mb-0 text-muted">Back
										Colour</label>
								</div>
							</div>

							<!-- Section 1 Row -->
							<div class="row g-2 align-items-center mb-2 pb-2 border-bottom">
								<div class="col-12 col-md-4">
									<label class="form-label small fw-medium mb-1 d-md-none">Section
										1</label>
									<div class="input-group input-group-sm">
										<span class="input-group-text fw-bold text-secondary">Section
											1</span>
										<form:input path="section1ColorFront" cssClass="form-control bg-white book-section-field"
											placeholder="Section 1 Input" />
									</div>
								</div>
								<div class="col-12 col-md-2">
									<label class="form-label small fw-medium mb-1 d-md-none">Paper</label>
									<form:select path="section1Paper"
										cssClass="form-select form-select-sm bg-white book-section-field">
										<option value="Total">Maplito</option>
										<option value="Per Year">Laser</option>
									</form:select>
								</div>
								<div class="col-12 col-md-2">
									<label class="form-label small fw-medium mb-1 d-md-none">GSM</label>
									<form:select path="section1GSM"
										cssClass="form-select form-select-sm bg-white book-section-field">
										<option value="Total">60</option>
										<option value="Per Year">65</option>
										<option value="Total">70</option>
										<option value="Per Year">75</option>
										<option value="Total">80</option>

									</form:select>
								</div>
								<div class="col-12 col-md-2">
									<label class="form-label small fw-medium mb-1 d-md-none">Front
										Colour</label>
									<form:input path="section1ColorFront"
										cssClass="form-control form-control-sm bg-white book-section-field"
										placeholder="Front Colour" />
								</div>
								<div class="col-12 col-md-2">
									<label class="form-label small fw-medium mb-1 d-md-none">Back
										Colour</label>
									<form:input path="section1ColorBack"
										cssClass="form-control form-control-sm bg-white book-section-field"
										placeholder="Back Colour" />
								</div>
							</div>

							<!-- Section 2 Row -->
							<div class="row g-2 align-items-center mb-2 pb-2 border-bottom">
								<div class="col-12 col-md-4">
									<label class="form-label small fw-medium mb-1 d-md-none">Section
										2</label>
									<div class="input-group input-group-sm">
										<span class="input-group-text fw-bold text-secondary">Section
											2</span>
										<form:input path="section2ColorFront" cssClass="form-control bg-white book-section-field"
											placeholder="Section 2 Input" />
									</div>
								</div>
								<div class="col-12 col-md-2">
									<label class="form-label small fw-medium mb-1 d-md-none">Paper</label>
									<form:select path="section2Paper"
										cssClass="form-select form-select-sm bg-white book-section-field">
										<option value="Total">Maplito</option>
										<option value="Per Year">Laser</option>
									</form:select>
								</div>
								<div class="col-12 col-md-2">
									<label class="form-label small fw-medium mb-1 d-md-none">GSM</label>
									<form:select path="section2GSM"
										cssClass="form-select form-select-sm bg-white book-section-field">
										<option value="Total">60</option>
										<option value="Per Year">65</option>
										<option value="Total">70</option>
										<option value="Per Year">75</option>
										<option value="Total">80</option>
									</form:select>
								</div>
								<div class="col-12 col-md-2">
									<label class="form-label small fw-medium mb-1 d-md-none">Front
										Colour</label>
									<form:input path="section2ColorFront"
										cssClass="form-control form-control-sm bg-white book-section-field"
										placeholder="Front Colour" />
								</div>
								<div class="col-12 col-md-2">
									<label class="form-label small fw-medium mb-1 d-md-none">Back
										Colour</label>
									<form:input path="section2ColorBack"
										cssClass="form-control form-control-sm bg-white book-section-field"
										placeholder="Back Colour" />
								</div>
							</div>

							<!-- Section 3 Row -->
							<div class="row g-2 align-items-center mb-3 pb-2 border-bottom">
								<div class="col-12 col-md-4">
									<label class="form-label small fw-medium mb-1 d-md-none">Section
										3</label>
									<div class="input-group input-group-sm">
										<span class="input-group-text fw-bold text-secondary">Section
											3</span>
										<form:input path="section3ColorFront" cssClass="form-control bg-white book-section-field"
											placeholder="Section 3 Input" />
									</div>
								</div>
								<div class="col-12 col-md-2">
									<label class="form-label small fw-medium mb-1 d-md-none">Paper</label>
									<form:select path="section3Paper"
										cssClass="form-select form-select-sm bg-white book-section-field">
										<option value="Total">Maplito</option>
										<option value="Per Year">Laser</option>
									</form:select>
								</div>
								<div class="col-12 col-md-2">
									<label class="form-label small fw-medium mb-1 d-md-none">GSM</label>
									<form:select path="section3GSM"
										cssClass="form-select form-select-sm bg-white book-section-field">
										<option value="Total">60</option>
										<option value="Per Year">65</option>
										<option value="Total">70</option>
										<option value="Per Year">75</option>
										<option value="Total">80</option>
									</form:select>
								</div>
								<div class="col-12 col-md-2">
									<label class="form-label small fw-medium mb-1 d-md-none">Front
										Colour</label>
									<form:input path="section3ColorFront"
										cssClass="form-control form-control-sm bg-white book-section-field"
										placeholder="Front Colour" />
								</div>
								<div class="col-12 col-md-2">
									<label class="form-label small fw-medium mb-1 d-md-none">Back
										Colour</label>
									<form:input path="section3ColorBack"
										cssClass="form-control form-control-sm bg-white book-section-field"
										placeholder="Back Colour" />
								</div>
							</div>

							<!-- Fabrication Field inside the same box -->
							<div class="col-12">
								<div class="d-flex align-items-center gap-2">
									<label for="fabrication"
										class="form-label small fw-medium mb-0 fw-bold text-muted text-nowrap">Binding
										/ Fabrication</label>
									<form:input path="fabrication"
										cssClass="form-control form-control-sm bg-white w-100 book-section-field" id="fabrication"
										placeholder="Fabrication" />
								</div>
							</div>
						</div>
					</fieldset>

					<!-- 3. Certificate / Mark Sheets / PVC Cards Section -->
					<fieldset class="po-fieldset mb-3">
						<div class="border rounded p-3 bg-light section-box">
							<!-- Checkbox Header inside the same box -->
							<div
								class="d-flex align-items-center gap-2 mb-3 pb-2 border-bottom">
								<input type="checkbox" class="form-check-input m-0"
									id="enableCertSection" value="true"> <label
									for="enableCertSection" class="form-check-label fw-bold mb-0">Certificate
									/ Mark Sheets / PVC Cards</label>
							</div>

							<div class="row g-2 align-items-center">

								<!-- ================= ROW 1 ================= -->
								<!-- Paper -->
								<div class="col-12 col-md-6 col-lg-2">
									<div class="d-flex align-items-center gap-2">
										<label for="cardCertPaper"
											class="form-label small fw-medium mb-0 text-muted text-nowrap">Paper</label>
										<form:select path="cardCertPaper"
											cssClass="form-select form-select-sm bg-white w-100 cert-section-field"
											id="cardCertPaper">
											<option value="Total">Maplito</option>
											<option value="Per Year">Laser</option>

										</form:select>
									</div>
								</div>

								<!-- GSM -->
								<div class="col-12 col-md-6 col-lg-2">
									<div class="d-flex align-items-center gap-2">
										<label for="cardCertGSM"
											class="form-label small fw-medium mb-0 text-muted text-nowrap">GSM</label>
										<form:select path="cardCertGSM"
											cssClass="form-select form-select-sm bg-white w-100 cert-section-field" id="cardCertGSM">
											<option value="Total">60</option>
											<option value="Per Year">65</option>
											<option value="Total">70</option>
											<option value="Per Year">75</option>
											<option value="Total">80</option>
										</form:select>
									</div>
								</div>

								<!-- Microns -->
								<div class="col-12 col-md-6 col-lg-2">
									<div class="d-flex align-items-center gap-2">
										<label for="cardCertMicron"
											class="form-label small fw-medium mb-0 text-muted text-nowrap">Microns</label>
										<form:input path="cardCertMicron"
											cssClass="form-control form-control-sm bg-white w-100 cert-section-field"
											id="cardCertMicron" placeholder="Microns" />
									</div>
								</div>

								<!-- Colour (Common Label on left, Front/Back inputs with stacked headers side-by-side) -->
								<div class="col-12 col-md-6 col-lg-4">
									<div class="d-flex align-items-start gap-2">
										<label
											class="form-label small fw-medium mb-0 text-muted text-nowrap pt-1">Colour</label>
										<div class="row g-1 w-100">
											<div class="col-6">
												<span class="d-block text-muted text-center"
													style="font-size: 9px; font-weight: 600; text-transform: uppercase; line-height: 1;">Front</span>
												<form:input path="cardCertColorFront"
													cssClass="form-control form-control-sm bg-white mt-1 cert-section-field"
													id="cardCertColorFront" placeholder="Front" />
											</div>
											<div class="col-6">
												<span class="d-block text-muted text-center"
													style="font-size: 9px; font-weight: 600; text-transform: uppercase; line-height: 1;">Back</span>
												<form:input path="cardCertColorBack"
													cssClass="form-control form-control-sm bg-white mt-1 cert-section-field"
													id="cardCertColorBack" placeholder="Back" />
											</div>
										</div>
									</div>
								</div>

								<!-- Size -->
								<div class="col-12 col-md-6 col-lg-2">
									<div class="d-flex align-items-center gap-2">
										<label for="cardCertColorSize"
											class="form-label small fw-medium mb-0 text-muted text-nowrap">Size</label>
										<form:input path="cardCertColorSize"
											cssClass="form-control form-control-sm bg-white w-100 cert-section-field"
											id="cardCertColorSize" placeholder="Size" />
									</div>
								</div>


								<!-- ================= ROW 2 ================= -->
								<!-- VDP -->
								<div class="col-12 col-md-4 col-lg-3">
									<div class="d-flex align-items-center gap-2">
										<label for="cardCertVDPSimplexDuplex"
											class="form-label small fw-medium mb-0 text-muted text-nowrap">VDP</label>
										<form:select path="cardCertVDPSimplexDuplex"
											cssClass="form-select form-select-sm bg-white w-100 cert-section-field"
											id="cardCertVDPSimplexDuplex">
											<option value="Total">Select</option>

											<option value="Per Year">One Side</option>
											<option value="Total">Both Side</option>
										</form:select>
									</div>
								</div>

								<!-- Colour Dropdown -->
								<div class="col-12 col-md-4 col-lg-3">
									<div class="d-flex align-items-center gap-2">
										<label for="cardCertColor"
											class="form-label small fw-medium mb-0 text-muted text-nowrap">Colour</label>
										<form:select path="cardCertColor"
											cssClass="form-select form-select-sm bg-white w-100 cert-section-field"
											id="cardCertColor">
											<option value="Total">Select</option>

											<option value="Per Year">Color</option>
											<option value="Total">B/W</option>
										</form:select>
									</div>
								</div>

								<!-- Foil -->
								<div class="col-12 col-md-4 col-lg-3">
									<div class="d-flex align-items-center gap-2">
										<label for="cardCertFoil"
											class="form-label small fw-medium mb-0 text-muted text-nowrap">Foil</label>
										<form:select path="cardCertFoil"
											cssClass="form-select form-select-sm bg-white w-100 cert-section-field" id="cardCertFoil">
											<option value="Total">Select</option>

											<option value="Per Year">Gold</option>
											<option value="Total">Silver</option>
										</form:select>
									</div>
								</div>

								<!-- Emboss Checkbox -->
								<div class="col-6 col-md-3 col-lg-1 d-flex align-items-center">
									<div class="form-check mb-0 d-flex align-items-center gap-2">
										<form:checkbox path="cardCertEmboss" id="cardCertEmboss"
											value="true" cssClass="form-check-input m-0 cert-section-field" />
										<label
											class="form-check-label small fw-medium text-muted mb-0 text-nowrap"
											for="cardCertEmboss">Emboss</label>
									</div>
								</div>

								<!-- Hologram Checkbox -->
								<div class="col-6 col-md-3 col-lg-1 d-flex align-items-center">
									<div class="form-check mb-0 d-flex align-items-center gap-2">
										<form:checkbox path="cardCertHologram" id="cardCertHologram"
											value="true" cssClass="form-check-input m-0 cert-section-field" />
										<label
											class="form-check-label small fw-medium text-muted mb-0 text-nowrap"
											for="cardCertHologram">Hologram</label>
									</div>
								</div>


								<!-- ================= ROW 3 ================= -->
								<!-- Lamination -->
								<div class="col-12 col-md-4 col-lg-5">
									<div class="d-flex align-items-center gap-2">
										<label for="cardCertLamination"
											class="form-label small fw-medium mb-0 text-muted text-nowrap">Lamination</label>
										<form:select path="cardCertLamination"
											cssClass="form-select form-select-sm bg-white w-100 cert-section-field"
											id="cardCertLamination">
											<option value="Total">Select</option>

											<option value="Per Year">Gloss</option>
											<option value="Total">Matt</option>
										</form:select>
									</div>
								</div>

								<!-- Inlay Checkbox -->
								<div class="col-6 col-md-3 col-lg-1 d-flex align-items-center">
									<div class="form-check mb-0 d-flex align-items-center gap-2">
										<form:checkbox path="cardCertInlay" id="cardCertInlay"
											value="true" cssClass="form-check-input m-0 cert-section-field" />
										<label
											class="form-check-label small fw-medium text-muted mb-0 text-nowrap"
											for="cardCertInlay">Inlay</label>
									</div>
								</div>

								<!-- Chip Checkbox -->
								<div class="col-6 col-md-3 col-lg-1 d-flex align-items-center">
									<div class="form-check mb-0 d-flex align-items-center gap-2">
										<form:checkbox path="cardCertChip" id="cardCertChip"
											value="true" cssClass="form-check-input m-0 cert-section-field" />
										<label
											class="form-check-label small fw-medium text-muted mb-0 text-nowrap"
											for="cardCertChip">Chip</label>
									</div>
								</div>

								<!-- Chip Type -->
								<div class="col-12 col-md-4 col-lg-5">
									<div class="d-flex align-items-center gap-2">
										<label for="cardCertChipType"
											class="form-label small fw-medium mb-0 text-muted text-nowrap">Type</label>
										<form:select path="cardCertChipType"
											cssClass="form-select form-select-sm bg-white w-100 cert-section-field"
											id="cardCertChipType">

											<option value="Per Year">Mifare Ultra</option>
											<option value="Total">Ultra Light</option>
										</form:select>
									</div>
								</div>


								<!-- ================= ROW 4 ================= -->
								<!-- Serial Number (Full Width) -->
								<div class="col-12">
									<div class="d-flex align-items-center gap-2">
										<label for="cardCertSerialNumber"
											class="form-label small fw-medium mb-0 text-muted text-nowrap">Serial
											Number</label>
										<form:input path="cardCertSerialNumber"
											cssClass="form-control form-control-sm bg-white w-100 cert-section-field"
											id="cardCertSerialNumber" placeholder="Serial Number" />
									</div>
								</div>

							</div>

						</div>
					</fieldset>

					<!-- Side-by-Side Wrapper for Additional Information & Security Features -->
					<div class="row g-3 mb-3">

						<!-- 5. Additional Information Section -->
						<div class="col-12 col-lg-6">
							<fieldset class="po-fieldset h-100 mb-0">


								<div class="mb-3">
									<label for="splRequest" class="form-label-custom mb-1">Any
										Special Request</label>
									<form:textarea path="splRequest" id="splRequest" rows="2"
										cssClass="form-control bg-white"
										placeholder="Enter special requests..." />
								</div>

								<div class="row g-2 mb-2">
									<div class="col-12 mb-2">
										<label for="deliveryInstructions"
											class="form-label-custom mb-1">Delivery Instructions</label>
										<form:input path="deliveryInstructions"
											id="deliveryInstructions" cssClass="form-control bg-white"
											placeholder="Delivery instructions" />
									</div>
									<div class="col-12 col-md-6 mb-2">
										<label for="contactPerson" class="form-label-custom mb-1">Contact
											Person</label>
										<form:input path="contactPerson" id="contactPerson"
											cssClass="form-control bg-white" placeholder="Contact person name" />
									</div>
									<div class="col-12 col-md-6 mb-2">
										<label for="telephoneNo" class="form-label-custom mb-1">Contact
											No.</label>
										<form:input path="telephoneNo" id="telephoneNo"
											cssClass="form-control bg-white" placeholder="Contact number" />
									</div>
								</div>
							</fieldset>
						</div>

						<!-- 4. Security Features Section -->
						<div class="col-12 col-lg-6">
							<fieldset class="po-fieldset h-100 mb-0">

								<div class="process-panel-card">
									<div class="process-heading mb-2 fw-bold text-muted small">
										<span>Select Security Features</span>
									</div>

									<!-- Scrollable Security Features List -->
									<div class="process-list" id="securityFeaturesListContainer"
										style="max-height: 295px; overflow-y: auto; border: 1px solid #dee2e6; border-radius: 4px; padding: 10px; background-color: #fff;">
										<c:choose>
											<c:when test="${not empty securityFeaturesList}">
												<c:forEach items="${securityFeaturesList}" var="feature"
													varStatus="loop">
													<div class="process-item mb-2 form-check"
														data-name="${fn:toLowerCase(feature.securityFeaturesName)}">
														<input type="checkbox" id="securityFeature_${loop.index}"
															name="selectedSecurityFeatures"
															value="${feature.securityFeaturesName}"
															class="form-check-input"
															<c:if test="${fn:contains(fn:toUpperCase(command.securityFeatures), fn:toUpperCase(feature.securityFeaturesName))}">
		                                               checked
		                                           </c:if>>
														<label for="securityFeature_${loop.index}"
															class="form-check-label ms-1"> <c:out
																value="${feature.securityFeaturesName}" />
														</label>
													</div>
												</c:forEach>
											</c:when>
											<c:otherwise>
												<div class="process-empty text-center py-3 text-muted">
													<i class="bi bi-folder2-open"
														style="font-size: 32px; display: block; margin-bottom: 8px;"></i>
													No security features records available.
												</div>
											</c:otherwise>
										</c:choose>
									</div>
								</div>
							</fieldset>
						</div>

					</div>

					<!-- 6. Remarks & Actions Section -->
					<fieldset class="po-fieldset">

						<div class="mb-3">
							<label for="remark" class="form-label-custom mb-1">Remark</label>
							<form:textarea path="remark" id="remark" rows="2"
								cssClass="form-control bg-white" placeholder="Enter remarks..." />
						</div>

						<div class="d-flex justify-content-end gap-2">
							<button type="button" class="btn btn-outline-secondary"
								onclick="window.print();">
								<i class="bi bi-printer me-1"></i>Print
							</button>
							<button type="button" class="btn btn-primary" id="saveBtn"
								onclick="submitRequisitionForm()">
								<i class="bi bi-save me-1"></i>Save
							</button>
						</div>
					</fieldset>

				</div>

			</div>

		</form:form>

		<jsp:include page="/WEB-INF/views/pages/footer.jsp" />

	</div>

	<script
		src="${pageContext.request.contextPath}/assets/libs/bootstrap/js/bootstrap.bundle.min.js"></script>

	<script
		src="${pageContext.request.contextPath}/assets/libs/flatpickr/flatpickr.min.js"></script>

	<script>
		(function() {
			"use strict";

			const form = document.getElementById("jobRequisitionForm");
			const loader = document.getElementById("global-loader");

			const enableBookSectionCheckbox = document.getElementById("enableBookSection");
			const bookSectionFields = document.querySelectorAll(".book-section-field");

			const enableCertSectionCheckbox = document.getElementById("enableCertSection");
			const certSectionFields = document.querySelectorAll(".cert-section-field");

			function showLoader() {
				if (loader)
					loader.style.display = "flex";
			}

			function hideLoader() {
				if (loader)
					loader.style.display = "none";
			}

			// Reusable toggle function for section checkboxes
			function toggleSectionFields(checkboxEl, fields) {
				if (!checkboxEl) return;
				const isChecked = checkboxEl.checked;

				fields.forEach(function(field) {
					if (field.tagName === "SELECT" || field.type === "checkbox") {
						field.disabled = !isChecked;
					} else {
						field.readOnly = !isChecked;
					}

					if (!isChecked) {
						field.classList.remove("bg-white");
						field.classList.add("bg-light");
					} else {
						field.classList.remove("bg-light");
						field.classList.add("bg-white");
					}
				});
			}

			if (enableBookSectionCheckbox) {
				toggleSectionFields(enableBookSectionCheckbox, bookSectionFields);
				enableBookSectionCheckbox.addEventListener("change", function() {
					toggleSectionFields(enableBookSectionCheckbox, bookSectionFields);
				});
			}

			if (enableCertSectionCheckbox) {
				toggleSectionFields(enableCertSectionCheckbox, certSectionFields);
				enableCertSectionCheckbox.addEventListener("change", function() {
					toggleSectionFields(enableCertSectionCheckbox, certSectionFields);
				});
			}

			window.submitRequisitionForm = function() {
				if (form && typeof form.reportValidity === "function"
						&& !form.reportValidity()) {
					return;
				}
				showLoader();
				form.requestSubmit();
			};

			if (typeof flatpickr !== "undefined") {
				const proofPicker = document.getElementById("proofDatePicker");
				const proofInput = document.getElementById("proofDate");

				if (proofPicker && proofInput) {
					flatpickr(proofPicker, {
						wrap : true,
						dateFormat : "Y-m-d",
						allowInput : true,
						clickOpens : false
					});
				}
			}

			window.addEventListener("pageshow", hideLoader);

		})();
	</script>

</body>
</html>