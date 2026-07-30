<%@ page language="java" contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Admin Dashboard</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<link rel="stylesheet" href="css/style.css">

</head>

<body>

	<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
		<div class="container">
			<a class="navbar-brand" href="adminDashboard.jsp">🛡️ Admin Panel</a>
			<button class="navbar-toggler" type="button" data-bs-toggle="collapse"
				data-bs-target="#navbarNav">
				<span class="navbar-toggler-icon"></span>
			</button>
			<div class="collapse navbar-collapse" id="navbarNav">
				<ul class="navbar-nav ms-auto">
					<li class="nav-item"><a class="nav-link" href="viewPatients">All Patients</a></li>
					<li class="nav-item"><a class="nav-link" href="viewBeds">Bed Availability</a></li>
					<li class="nav-item"><a class="nav-link" href="addPatient.jsp">Add Patient</a></li>
					<li class="nav-item"><a class="nav-link text-danger fw-bold" href="adminLogout">Logout</a></li>
				</ul>
			</div>
		</div>
	</nav>

	<section class="hero" style="height:250px;">
		<div class="text-center">
			<h1>Admin Dashboard</h1>
			<p>Full control over patients, beds, and admissions</p>
		</div>
	</section>

	<div class="container py-5">
		<div class="row g-4">

			<div class="col-md-4">
				<div class="card shadow border-0 text-center p-4">
					<h4>All Patients</h4>
					<p>View, edit, delete, or discharge any patient.</p>
					<a href="viewPatients" class="btn btn-dark">Manage Patients</a>
				</div>
			</div>

			<div class="col-md-4">
				<div class="card shadow border-0 text-center p-4">
					<h4>Bed Availability</h4>
					<p>Check available / occupied beds by ward.</p>
					<a href="viewBeds" class="btn btn-dark">View Beds</a>
				</div>
			</div>

			<div class="col-md-4">
				<div class="card shadow border-0 text-center p-4">
					<h4>Add Patient</h4>
					<p>Register a new patient and allocate a bed.</p>
					<a href="addPatient.jsp" class="btn btn-dark">Add Patient</a>
				</div>
			</div>

		</div>
	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
