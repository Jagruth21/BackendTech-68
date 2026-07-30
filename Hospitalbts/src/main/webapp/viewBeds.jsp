<%@ page language="java" contentType="text/html;charset=UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="java.util.Map"%>
<%@ page import="com.model.Bed"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Bed Availability</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<link rel="stylesheet" href="css/style.css">

</head>

<body>

	<%
	String adminUser = (session != null) ? (String) session.getAttribute("adminUsername") : null;
	String homeLink = (adminUser != null) ? "adminDashboard.jsp" : "dashboard.jsp";
	%>

	<nav class="navbar navbar-expand-lg navbar-dark bg-success">
		<div class="container">
			<a class="navbar-brand" href="<%= homeLink %>">🏥 HWPBTS</a>
			<div class="collapse navbar-collapse">
				<ul class="navbar-nav ms-auto">
					<li class="nav-item"><a class="nav-link" href="<%= homeLink %>">Home</a></li>
					<% if (adminUser != null) { %>
						<li class="nav-item"><a class="nav-link" href="viewPatients">All Patients</a></li>
					<% } %>
				</ul>
			</div>
		</div>
	</nav>

	<div class="container py-5">

		<h2 class="text-center mb-4">Bed Availability</h2>

		<%
		List<Bed> beds = (List<Bed>) request.getAttribute("beds");
		Map<String, Integer> availableCountByWard = (Map<String, Integer>) request.getAttribute("availableCountByWard");
		%>

		<div class="row mb-4 text-center">
			<div class="col-md-4">
				<div class="card shadow-sm p-3">
					<h5>ICU Available</h5>
					<h2 class="text-success"><%= availableCountByWard != null && availableCountByWard.get("ICU") != null ? availableCountByWard.get("ICU") : 0 %></h2>
				</div>
			</div>
			<div class="col-md-4">
				<div class="card shadow-sm p-3">
					<h5>GENERAL Available</h5>
					<h2 class="text-success"><%= availableCountByWard != null && availableCountByWard.get("GENERAL") != null ? availableCountByWard.get("GENERAL") : 0 %></h2>
				</div>
			</div>
			<div class="col-md-4">
				<div class="card shadow-sm p-3">
					<h5>EMERGENCY Available</h5>
					<h2 class="text-success"><%= availableCountByWard != null && availableCountByWard.get("EMERGENCY") != null ? availableCountByWard.get("EMERGENCY") : 0 %></h2>
				</div>
			</div>
		</div>

		<div class="table-responsive">
			<table class="table table-bordered table-striped align-middle">
				<thead class="table-dark">
					<tr>
						<th>Smart Bed ID</th>
						<th>Ward Type</th>
						<th>Floor No</th>
						<th>Block</th>
						<th>Status</th>
					</tr>
				</thead>
				<tbody>
					<% if (beds != null) {
						for (Bed b : beds) { %>
					<tr>
						<td><%= b.getSmartBedId() %></td>
						<td><%= b.getWardType() %></td>
						<td><%= b.getFloorNo() %></td>
						<td><%= b.getBlockName() %></td>
						<td>
							<% if ("Available".equalsIgnoreCase(b.getStatus())) { %>
								<span class="badge bg-success">Available</span>
							<% } else { %>
								<span class="badge bg-danger">Occupied</span>
							<% } %>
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
