<%@page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<!-- ==========================================
       START: Sidebar Component
       Highly polished, dark-green sticky navigation
       ========================================== -->
<div class="sidebar-wrapper" id="sidebar">
	<!-- Brand Logo / Identity -->
	<!-- <a href="home?mm=home" class="sidebar-brand"
		style="display: flex; justify-content: center; align-items: center; width: 100%;">
		<span
		style="display: flex; justify-content: center; align-items: center; width: 100%;">
			<img src="assets/images/logo.png" alt="logo"
			style="display: block; width: 195px; height: auto; margin: 0 auto;">
	</span>
	</a> -->

	<!-- Navigation Menu -->
<%-- 	<div class="flex-grow-1 overflow-y-auto">
		<!-- Group: Menu -->
		<div class="sidebar-menu-section">
			<div class="sidebar-menu-title">Menu</div>
			<ul class="sidebar-menu-list">
				<li class="sidebar-menu-item"><a href="home?mm=home"
					class="sidebar-menu-link ${mm == 'home' ? 'active' : ''}"
					id="menu-overview" title="Overview"> <i class="bi bi-grid-fill"></i>
						<span>Dashboard</span>
				</a></li>
			</ul>
			
			<ul class="sidebar-menu-list">
				<li class="sidebar-menu-item"><a href="display-JobDetail?mm=display-JobDetail"
					class="sidebar-menu-link ${mm == 'home' ? 'active' : ''}"
					id="menu-overview" title="Overview"> <i class="bi bi-grid-fill"></i>
						<span>Dashboard1</span>
				</a></li>
			</ul>
		</div>
 --%>
<!-- Group: Student (Academic Icons) -->
		<%-- <div class="sidebar-menu-section">
			<div class="sidebar-menu-title">Student</div>
			<ul class="sidebar-menu-list">
				<c:if
					test="${sessionScope.menuMasterUser.containsKey('Student') && sessionScope.menuMasterUser['Student'].insertRecord == true}">
					<li class="sidebar-menu-item"><a
						href="add-student?mm=add-student"
						class="sidebar-menu-link ${mm == 'add-student' ? 'active' : ''}"
						id="menu-basictables" title="New Student"> <i
							class="bi bi-mortarboard"></i> <span>New Student</span>
					</a></li>
				</c:if>
				<c:if test="${mm == 'edit-student'}">
					<li class="sidebar-menu-item"><a
						class="sidebar-menu-link active" title="Edit Student"> <i
							class="bi bi-pencil-square"></i> <span>Edit Student</span>
					</a></li>
				</c:if>
				<c:if
					test="${sessionScope.menuMasterUser.containsKey('Student') && sessionScope.menuMasterUser['Student'].displayRecord == true}">
					<li class="sidebar-menu-item"><a
						href="display-student?mm=display-student"
						class="sidebar-menu-link ${mm == 'display-student' ? 'active' : ''}"
						id="menu-uiforms" title="Student List"> <i
							class="bi bi-journal-text"></i> <span>Student List</span>
					</a></li>
				</c:if>
				<c:if test="${mm == 'view-student'}">
					<li class="sidebar-menu-item"><a
						class="sidebar-menu-link active" title="View Student"> <i
							class="bi bi-person-badge"></i> <span>Student Profile
								Details</span>
					</a></li>
				</c:if>
			</ul>
		</div> --%>
		<!-- Group: User (Account/System Icons) -->
		<!-- <div class="sidebar-menu-section">
			<div class="sidebar-menu-title">User</div>
			<ul class="sidebar-menu-list"> -->
				<%-- <c:if
					test="${sessionScope.menuMasterUser.containsKey('User') && sessionScope.menuMasterUser['User'].insertRecord == true}">
					<li class="sidebar-menu-item"><a href="add-user?mm=add-user"
						class="sidebar-menu-link ${mm == 'add-user' ? 'active' : ''}"
						id="menu-basictables" title="New User"> <i
							class="bi bi-person-plus-fill"></i> <span>New User</span>
					</a></li>
				</c:if>
				<c:if test="${mm == 'edit-user'}">
					<li class="sidebar-menu-item"><a
						class="sidebar-menu-link active" title="Edit User"> <i
							class="bi bi-person-gear"></i> <span>Edit User</span>
					</a></li>
				</c:if> --%>
				<%-- <c:if
					test="${sessionScope.menuMasterUser.containsKey('User') && sessionScope.menuMasterUser['User'].displayRecord == true}">
				 --%>	<%-- <li class="sidebar-menu-item"><a
						href="display-user?mm=display-user"
						class="sidebar-menu-link ${mm == 'display-user' ? 'active' : ''}"
						id="menu-uiforms" title="User List"> <i
							class="bi bi-people-fill"></i> <span>User List</span>
					</a></li> --%>
				<%-- </c:if> --%>
				<%-- <c:if test="${mm == 'view-user'}">
					<li class="sidebar-menu-item"><a
						class="sidebar-menu-link active" title="View User"> <i
							class="bi bi-person-lines-fill"></i> <span>User Profile
								Details</span>
					</a></li>
				</c:if> --%>
			<!-- </ul>
		</div> -->

		<!-- Group: Role -->
		<%-- <div class="sidebar-menu-section">
			<div class="sidebar-menu-title">Role</div>
			<ul class="sidebar-menu-list">
				<c:if
					test="${sessionScope.menuMasterUser.containsKey('Role') && sessionScope.menuMasterUser['Role'].insertRecord=='true'}">
					<li class="sidebar-menu-item"><a href="add-role?mm=add-role"
						class="sidebar-menu-link ${mm == 'add-role' ? 'active' : ''}"
						id="menu-basictables" title="New Role"> <i
							class="bi bi-shield-plus"></i> <span>New Role</span>
					</a></li>
				</c:if>
				<c:if test="${sessionScope.mm == 'edit-role'}">
					<li class="sidebar-menu-item"><a
						class="sidebar-menu-link active" title="Edit Role"> <i
							class="bi bi-pencil-square"></i> <span>Edit Role</span>
					</a></li>
				</c:if>
				<c:if
					test="${sessionScope.menuMasterUser.containsKey('Role') && sessionScope.menuMasterUser['Role'].displayRecord=='true'}">
					<li class="sidebar-menu-item"><a
						href="display-role?mm=display-role"
						class="sidebar-menu-link ${mm == 'display-role' ? 'active' : ''}"
						id="menu-uiforms" title="Role List"> <i
							class="bi bi-shield-check"></i> <span>Role List</span>
					</a></li>
				</c:if>
				<c:if
					test="${sessionScope.menuMasterUser.containsKey('Role Menu Access') && sessionScope.menuMasterUser['Role Menu Access'].insertRecord=='true'}">
					<li class="sidebar-menu-item"><a
						href="role-menu-access?mm=role-menu-access"
						class="sidebar-menu-link ${mm == 'role-menu-access' ? 'active' : ''}"
						id="menu-uiforms" title="Role Menu Access"> <i
							class="bi bi-shield-lock"></i> <span>Role Menu Access</span>
					</a></li>
				</c:if>
			</ul>
		</div>
		 --%>
		

		<!-- Group: Logout -->
		<!-- <div class="sidebar-menu-section">
			<ul class="sidebar-menu-list">
				<li class="sidebar-menu-item"><a href="logout"
					class="sidebar-menu-link" id="menu-basictables" title="New Role">
						<i class="bi bi-box-arrow-right"></i> <span>Logout</span>
				</a></li>
			</ul>
		</div> -->
	</div>

	<!-- Sidebar Profile Card (Dynamic Footer) -->
	<%-- <div class="sidebar-profile">
		<img
			src="${not empty loggedInUser.image ? loggedInUser.image : 'assets/images/avatar.png'}"
			alt="${loggedInUser.name}" class="sidebar-profile-img">
		<div class="sidebar-profile-info">
			<div class="sidebar-profile-name">${loggedInUser.name}</div>
			<div class="sidebar-profile-email">${loggedInUser.userName}</div>
		</div>
	</div> --%>
</div>
<!-- ==========================================
       END: Sidebar Component
       ========================================== -->