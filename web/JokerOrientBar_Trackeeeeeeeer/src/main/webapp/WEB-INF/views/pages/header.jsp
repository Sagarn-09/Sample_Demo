<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>


<style>
/* Enable multi-level dropdowns in Bootstrap */
.dropdown-submenu {
	position: relative;
}

.dropdown-submenu>.dropdown-menu {
	top: 0;
	left: 100%;
	margin-top: -6px;
	margin-left: -1px;
}

/* Optional: Show submenu on hover for desktop */
.dropdown-submenu:hover>.dropdown-menu {
	display: block;
}
</style>

<!-- START: Top Navbar Component -->
<header class="navbar-custom">
	<div class="navbar-left d-flex align-items-center">
		<!-- Mobile Menu Toggle Button (Left Side) -->
		<button
			class="btn btn-link text-dark d-lg-none me-3 p-0 border-0 shadow-none"
			type="button" data-bs-toggle="offcanvas"
			data-bs-target="#mobileMenuOffcanvas"
			aria-controls="mobileMenuOffcanvas" aria-label="Toggle navigation">
			<i class="bi bi-list fs-3"></i>
		</button>

		<!-- Desktop Navigation Items (Hidden on Mobile) -->
		<div class="d-none d-lg-flex align-items-center">
			<!-- Quick Actions Dropdown -->
			<div class="dropdown ms-2">
				<a class="text-decoration-none text-dark" type="button"
					id="quick-actions-dropdown-home" href="home?mm=home"> <span>Home</span>
				</a>
			</div>

			<div class="dropdown ms-4">
				<a class="dropdown-toggle text-decoration-none text-dark"
					type="button" data-bs-toggle="dropdown" aria-expanded="false"
					id="quick-actions-dropdown-files"> <span>Files</span>
				</a>

				<ul class="dropdown-menu dropdown-menu-quick-action"
					aria-labelledby="quick-actions-dropdown-files">
					<li><a class="dropdown-item"
						href="job-detail-entry?mm=add-user"><i
							class="bi bi-person-badge"></i> Co-Ordinator (Add Entry)</a></li>
					<li><a class="dropdown-item"
						href="po-master?mm=display-poMaster"><i
							class="bi bi-file-earmark-plus"></i> PO (Purchase Order) Master</a></li>
					<li><a class="dropdown-item" href="po-edit?mm=save-po-edit"><i
							class="bi bi-pencil-square"></i> Edit PO (Purchase Order)</a></li>
					<!--      <li><a class="dropdown-item" href="#"><i class="bi bi-gear"></i> Forcefully Logout</a></li> -->
					<li><a class="dropdown-item" href="change-password"><i
							class="bi bi-key"></i> Change Password</a></li>
					<li><a class="dropdown-item"
						href="terminate-po?mm=save-terminatePo"><i
							class="bi bi-x-circle text-danger"></i> Terminate / Cancel PO</a></li>
				</ul>
			</div>

			<div class="dropdown ms-4">
				<a class="dropdown-toggle text-decoration-none text-dark"
					type="button" data-bs-toggle="dropdown" aria-expanded="false"
					id="quick-actions-dropdown-tasks"> <span>Task Management</span>
				</a>
				<ul class="dropdown-menu dropdown-menu-quick-action"
					aria-labelledby="quick-actions-dropdown-tasks">

					<li class="dropdown-submenu dropend"><a
						class="dropdown-item dropdown-toggle" href="#"
						id="desktop-task-planning" data-bs-toggle="dropdown"
						aria-expanded="false"> <i class="bi bi-file-earmark-plus"></i>
							Task Planning
					</a>
						<ul class="dropdown-menu">
							<li><a class="dropdown-item"
								href="task-planning?mm=task-planning">Scheduling</a></li>

						</ul></li>

					<li><a class="dropdown-item"
						href="job-procesMaster?mm=job-procesMaster"><i
							class="bi bi-file-earmark-plus"></i>Production Capacity View</a></li>
					<li><a class="dropdown-item" href="#"><i
							class="bi bi-file-earmark-plus"></i>Process Outsourcing</a></li>
					<li><a class="dropdown-item" href="#"><i
							class="bi bi-file-earmark-plus"></i>Future Production Forecasting</a></li>
				</ul>
			</div>

			<div class="dropdown ms-4">
				<a class="dropdown-toggle text-decoration-none text-dark"
					type="button" data-bs-toggle="dropdown" aria-expanded="false"
					id="quick-actions-dropdown-schedule"> <span>View Day
						Wise Schedule</span>
				</a>
				<ul class="dropdown-menu dropdown-menu-quick-action"
					aria-labelledby="quick-actions-dropdown-schedule">
					<li><a class="dropdown-item" href="#"><i
							class="bi bi-file-earmark-plus"></i> New Schedule</a></li>
				</ul>
			</div>

			<div class="dropdown ms-4">
				<a class="dropdown-toggle text-decoration-none text-dark"
					type="button" data-bs-toggle="dropdown" aria-expanded="false"
					id="quick-actions-dropdown-jobs"> <span>Pending Jobs</span>
				</a>
				<ul class="dropdown-menu dropdown-menu-quick-action"
					aria-labelledby="quick-actions-dropdown-jobs">
					<li><a class="dropdown-item" href="#"><i
							class="bi bi-file-earmark-plus"></i> Jobs List</a></li>
				</ul>
			</div>

			<div class="dropdown ms-4">
				<a class="dropdown-toggle text-decoration-none text-dark"
					type="button" data-bs-toggle="dropdown" aria-expanded="false"
					id="quick-actions-dropdown-report"> <span>Report</span>
				</a>
				<ul class="dropdown-menu dropdown-menu-quick-action"
					aria-labelledby="quick-actions-dropdown-report">
					<li><a class="dropdown-item" href="#"><i
							class="bi bi-file-earmark-plus"></i>Job Status View (Department Wise)</a></li>
				</ul>
			</div>

			<div class="dropdown ms-4">
				<a class="dropdown-toggle text-decoration-none text-dark"
					type="button" data-bs-toggle="dropdown" aria-expanded="false"
					id="quick-actions-dropdown-master"> <span>Master</span>
				</a>
				<ul class="dropdown-menu dropdown-menu-quick-action"
					aria-labelledby="quick-actions-dropdown-master">
					<li><a class="dropdown-item"
						href="job-OffSetMaster?mm=job-OffSetMaster"><i
							class="bi bi-file-earmark-plus"></i>Offset</a></li>
					<li><a class="dropdown-item"
						href="job-DigitalMaster?mm=job-job-DigitalMaster"><i
							class="bi bi-file-earmark-plus"></i>Digital</a></li>
					<li><a class="dropdown-item"
						href="job-FusingLaminationMaster?mm=job-FusingLaminationMaster"><i
							class="bi bi-file-earmark-plus"></i>Fusing</a></li>
					<li><a class="dropdown-item"
						href="job-PvcCardCuttingMaster?mm=job-PvcCardCuttingMaster"><i
							class="bi bi-file-earmark-plus"></i>Card Cutting</a></li>
					<li><a class="dropdown-item"
						href="job-CapacityMaster?mm=job-CapacityMaster"><i
							class="bi bi-file-earmark-plus"></i>Dahisar Bindar</a></li>
				</ul>
			</div>

			<div class="dropdown ms-4">
				<a class="dropdown-toggle text-decoration-none text-dark"
					type="button" data-bs-toggle="dropdown" aria-expanded="false"
					id="quick-actions-dropdown-helps"> <span>Help</span>
				</a>
				<ul class="dropdown-menu dropdown-menu-quick-action"
					aria-labelledby="quick-actions-dropdown-helps">
					<li><a class="dropdown-item"
						href="jobTracker-help?mm=jobTracker-help"><i
							class="bi bi-file-earmark-plus"></i>Job Search</a></li>
				</ul>
			</div>
		</div>
	</div>

	<!-- Right actions (User Profile Icon) -->
	<div class="navbar-actions">
		<!-- Profile Dropdown -->
		<div class="dropdown ms-2">
			<button class="navbar-profile-btn dropdown-toggle" type="button"
				data-bs-toggle="dropdown" aria-expanded="false"
				id="profile-dropdown">
				<img src="assets/images/avatar.png" alt="Profile Image"
					class="navbar-profile-img"> <span
					class="navbar-profile-name d-none d-md-inline">${loggedInUser.name}</span>
				<i class="bi bi-chevron-down navbar-profile-caret"></i>
			</button>
			<ul class="dropdown-menu dropdown-menu-end dropdown-menu-profile"
				aria-labelledby="profile-dropdown">
				<li class="dropdown-header">Welcome, ${loggedInUser.name} !</li>
				<li><hr class="dropdown-divider"></li>
				<li><a class="dropdown-item text-danger" href="logout"><i
						class="bi bi-box-arrow-right"></i> Logout</a></li>
			</ul>
		</div>
	</div>
</header>
<!-- END: Top Navbar Component -->


<!-- START: Mobile Menu Offcanvas Component -->
<div class="offcanvas offcanvas-start" tabindex="-1"
	id="mobileMenuOffcanvas" aria-labelledby="mobileMenuOffcanvasLabel">
	<div class="offcanvas-header border-bottom">
		<h5 class="offcanvas-title" id="mobileMenuOffcanvasLabel">Menu</h5>
		<button type="button" class="btn-close text-reset"
			data-bs-dismiss="offcanvas" aria-label="Close"></button>
	</div>
	<div class="offcanvas-body p-0">
		<div class="accordion accordion-flush" id="mobileMenuAccordion">

			<!-- Home Link -->
			<div class="accordion-item border-bottom">
				<a href="home?mm=home"
					class="text-decoration-none text-dark d-block p-3 fw-semibold">Home</a>
			</div>

			<!-- Files Accordion -->
			<div class="accordion-item border-bottom">
				<h2 class="accordion-header" id="mobile-files-heading">
					<button class="accordion-button collapsed fw-semibold"
						type="button" data-bs-toggle="collapse"
						data-bs-target="#mobile-files-collapse" aria-expanded="false"
						aria-controls="mobile-files-collapse">Files</button>
				</h2>
				<div id="mobile-files-collapse" class="accordion-collapse collapse"
					aria-labelledby="mobile-files-heading"
					data-bs-parent="#mobileMenuAccordion">
					<div class="accordion-body py-2 bg-light">
						<ul class="list-unstyled mb-0">
							<li class="py-2"><a
								class="text-decoration-none text-dark d-block"
								href="job-detail-entry?mm=add-user"><i
									class="bi bi-person-badge"></i> Co-Ordinator (Add Entry)</a></li>
							<li class="py-2"><a
								class="text-decoration-none text-dark d-block"
								href="po-master?mm=display-poMaster"><i
									class="bi bi-file-earmark-plus"></i> PO (Purchase Order) Master</a></li>
							<li class="py-2"><a
								class="text-decoration-none text-dark d-block"
								href="po-edit?mm=save-po-edit"><i
									class="bi bi-pencil-square"></i> Edit PO (Purchase Order)</a></li>
							<!--  <li class="py-2"><a class="text-decoration-none text-dark d-block" href="#"><i class="bi bi-gear me-2"></i> Forcefully Logout</a></li> -->
							<li class="py-2"><a
								class="text-decoration-none text-dark d-block"
								href="change-password"><i class="bi bi-key"></i> Change
									Password</a></li>
							<li class="py-2"><a
								class="text-decoration-none text-dark d-block"
								href="terminate-po?mm=save-terminatePo"><i
									class="bi bi-x-circle text-danger"></i> Terminate / Cancel PO</a></li>
						</ul>
					</div>
				</div>
			</div>

			<!-- Task Management Accordion -->
			<div class="accordion-item border-bottom">
				<h2 class="accordion-header" id="mobile-tasks-heading">
					<button class="accordion-button collapsed fw-semibold"
						type="button" data-bs-toggle="collapse"
						data-bs-target="#mobile-tasks-collapse" aria-expanded="false"
						aria-controls="mobile-tasks-collapse">Task Management</button>
				</h2>
				<div id="mobile-tasks-collapse" class="accordion-collapse collapse"
					aria-labelledby="mobile-tasks-heading"
					data-bs-parent="#mobileMenuAccordion">
					<div class="accordion-body py-2 bg-light">
						<!-- Nested Mobile Sub-Accordion for Task Planning -->
						<ul class="list-unstyled mb-0 mt-2">

							<li class="py-2"><a
								class="text-decoration-none text-dark d-flex justify-content-between align-items-center"
								data-bs-toggle="collapse" href="#mobile-taskplanning-sub"
								role="button" aria-expanded="false"
								aria-controls="mobile-taskplanning-sub"> <span><i
										class="bi bi-file-earmark-plus me-2"></i> Task Planning</span> <i
									class="bi bi-chevron-down small"></i>
							</a>
								<div class="collapse ps-3 pt-2" id="mobile-taskplanning-sub">
									<ul class="list-unstyled mb-0 border-start ps-3">
										<li class="py-1"><a
											class="text-decoration-none text-dark d-block" href="#">Scheduling</a></li>
									</ul>
								</div></li>
							<li class="py-2"><a
								class="text-decoration-none text-dark d-block" href="#"><i
									class="bi bi-file-earmark-plus me-2"></i> Production Capacity
									View</a></li>
							<li class="py-2"><a
								class="text-decoration-none text-dark d-block" href="#"><i
									class="bi bi-file-earmark-plus me-2"></i> Process Outsourcing</a></li>
							<li class="py-2"><a
								class="text-decoration-none text-dark d-block" href="#"><i
									class="bi bi-file-earmark-plus me-2"></i> Future Production
									Forecasting</a></li>
						</ul>
					</div>
				</div>
			</div>

			<!-- View Day Wise Schedule Accordion -->
			<div class="accordion-item border-bottom">
				<h2 class="accordion-header" id="mobile-schedule-heading">
					<button class="accordion-button collapsed fw-semibold"
						type="button" data-bs-toggle="collapse"
						data-bs-target="#mobile-schedule-collapse" aria-expanded="false"
						aria-controls="mobile-schedule-collapse">View Day Wise
						Schedule</button>
				</h2>
				<div id="mobile-schedule-collapse"
					class="accordion-collapse collapse"
					aria-labelledby="mobile-schedule-heading"
					data-bs-parent="#mobileMenuAccordion">
					<div class="accordion-body py-2 bg-light">
						<ul class="list-unstyled mb-0">
							<li class="py-2"><a
								class="text-decoration-none text-dark d-block" href="#"><i
									class="bi bi-file-earmark-plus me-2"></i> New Schedule</a></li>
						</ul>
					</div>
				</div>
			</div>

			<!-- Pending Jobs Accordion -->
			<div class="accordion-item border-bottom">
				<h2 class="accordion-header" id="mobile-jobs-heading">
					<button class="accordion-button collapsed fw-semibold"
						type="button" data-bs-toggle="collapse"
						data-bs-target="#mobile-jobs-collapse" aria-expanded="false"
						aria-controls="mobile-jobs-collapse">Pending Jobs</button>
				</h2>
				<div id="mobile-jobs-collapse" class="accordion-collapse collapse"
					aria-labelledby="mobile-jobs-heading"
					data-bs-parent="#mobileMenuAccordion">
					<div class="accordion-body py-2 bg-light">
						<ul class="list-unstyled mb-0">
							<li class="py-2"><a
								class="text-decoration-none text-dark d-block" href="#"><i
									class="bi bi-file-earmark-plus me-2"></i> Jobs List</a></li>
						</ul>
					</div>
				</div>
			</div>

			<!-- Report Accordion -->
			<div class="accordion-item border-bottom">
				<h2 class="accordion-header" id="mobile-report-heading">
					<button class="accordion-button collapsed fw-semibold"
						type="button" data-bs-toggle="collapse"
						data-bs-target="#mobile-report-collapse" aria-expanded="false"
						aria-controls="mobile-report-collapse">Report</button>
				</h2>
				<div id="mobile-report-collapse" class="accordion-collapse collapse"
					aria-labelledby="mobile-report-heading"
					data-bs-parent="#mobileMenuAccordion">
					<div class="accordion-body py-2 bg-light">
						<ul class="list-unstyled mb-0">
							<li class="py-2"><a
								class="text-decoration-none text-dark d-block" href="#"><i
									class="bi bi-file-earmark-plus me-2"></i> Schedule List</a></li>
						</ul>
					</div>
				</div>
			</div>

			<!-- Master Accordion -->
			<div class="accordion-item border-bottom">
				<h2 class="accordion-header" id="mobile-master-heading">
					<button class="accordion-button collapsed fw-semibold"
						type="button" data-bs-toggle="collapse"
						data-bs-target="#mobile-master-collapse" aria-expanded="false"
						aria-controls="mobile-master-collapse">Master</button>
				</h2>
				<div id="mobile-master-collapse" class="accordion-collapse collapse"
					aria-labelledby="mobile-master-heading"
					data-bs-parent="#mobileMenuAccordion">
					<div class="accordion-body py-2 bg-light">
						<ul class="list-unstyled mb-0">
							<li class="py-2"><a
								class="text-decoration-none text-dark d-block" href="#"><i
									class="bi bi-file-earmark-plus me-2"></i>Offset</a></li>
						</ul>
					</div>
				</div>
			</div>

			<!-- Help Accordion -->
			<div class="accordion-item border-bottom">
				<h2 class="accordion-header" id="mobile-helps-heading">
					<button class="accordion-button collapsed fw-semibold"
						type="button" data-bs-toggle="collapse"
						data-bs-target="#mobile-helps-collapse" aria-expanded="false"
						aria-controls="mobile-helps-collapse">Help</button>
				</h2>
				<div id="mobile-helps-collapse" class="accordion-collapse collapse"
					aria-labelledby="mobile-helps-heading"
					data-bs-parent="#mobileMenuAccordion">
					<div class="accordion-body py-2 bg-light">
						<ul class="list-unstyled mb-0">
							<li class="py-2"><a
								class="text-decoration-none text-dark d-block" href="#"><i
									class="bi bi-file-earmark-plus me-2"></i> Job Search</a></li>
						</ul>
					</div>
				</div>
			</div>

		</div>
	</div>
</div>
<!-- END: Mobile Menu Offcanvas Component -->