<%@ page language="java" contentType="text/html;charset=UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.model.Patient"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>All Patients</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<link rel="stylesheet" href="css/style.css">

</head>

<body>

	<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
		<div class="container">
			<a class="navbar-brand" href="adminDashboard.jsp">🛡️ Admin Panel</a>
			<div class="collapse navbar-collapse">
				<ul class="navbar-nav ms-auto">
					<li class="nav-item"><a class="nav-link" href="adminDashboard.jsp">Dashboard</a></li>
					<li class="nav-item"><a class="nav-link" href="viewBeds">Bed Availability</a></li>
					<li class="nav-item"><a class="nav-link text-danger fw-bold" href="adminLogout">Logout</a></li>
				</ul>
			</div>
		</div>
	</nav>

	<div class="container py-5">

		<h2 class="text-center mb-4">All Patients</h2>

		<%
		List<Patient> patients = (List<Patient>) request.getAttribute("patients");
		%>

		<div class="table-responsive">
			<table class="table table-bordered table-striped align-middle">
				<thead class="table-dark">
					<tr>
						<th>ID</th>
						<th>Name</th>
						<th>Contact</th>
						<th>Age</th>
						<th>Gender</th>
						<th>Disease</th>
						<th>Ward</th>
						<th>Floor</th>
						<th>Block</th>
						<th>Bed ID</th>
						<th>Status</th>
						<th>Actions</th>
					</tr>
				</thead>
				<tbody>
					<% if (patients != null) {
						for (Patient p : patients) { %>
					<tr>
						<td><%= p.getPatientId() %></td>
						<td><%= p.getPatientName() %></td>
						<td><%= p.getContactNumber() == null ? "-" : p.getContactNumber() %></td>
						<td><%= p.getAge() %></td>
						<td><%= p.getGender() %></td>
						<td><%= p.getDisease() %></td>
						<td><%= p.getWardType() %></td>
						<td><%= p.getFloorNo() %></td>
						<td><%= p.getBlockName() %></td>
						<td><%= p.getSmartBedId() %></td>
						<td>
							<% if ("Admitted".equalsIgnoreCase(p.getStatus())) { %>
								<span class="badge bg-success">Admitted</span>
							<% } else { %>
								<span class="badge bg-secondary">Discharged</span>
							<% } %>
						</td>
						<td class="text-nowrap">
							<a href="editPatient?patientId=<%= p.getPatientId() %>" class="btn btn-sm btn-primary">Edit</a>
							<% if ("Admitted".equalsIgnoreCase(p.getStatus())) { %>
								<a href="dischargePatient?patientId=<%= p.getPatientId() %>"
								   class="btn btn-sm btn-warning"
								   onclick="return confirm('Discharge this patient and free their bed?');">Discharge</a>
							<% } %>
							<a href="deletePatient?patientId=<%= p.getPatientId() %>"
							   class="btn btn-sm btn-danger"
							   onclick="return confirm('Permanently delete this patient record?');">Delete</a>
						</td>
					</tr>
					<% } } %>
				</tbody>
			</table>
		</div>

	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
