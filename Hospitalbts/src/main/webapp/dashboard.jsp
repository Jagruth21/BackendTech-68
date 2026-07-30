<%@ page language="java" contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Dashboard</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<link
	href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap"
	rel="stylesheet">

<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
}

body {
	font-family: 'Poppins', sans-serif;
}

/* Navbar */
.navbar {
	background: #198754;
}

.navbar-brand {
	font-size: 30px;
	font-weight: bold;
}

/* Hero Section */
.hero {
	height: 600px;
	background: linear-gradient(rgba(0, 0, 0, 0.45), rgba(0, 0, 0, 0.45)),
		url("https://images.unsplash.com/photo-1519494026892-80bbd2d6fd0c?q=80&w=1920");
	background-size: cover;
	background-position: center;
	display: flex;
	justify-content: center;
	align-items: center;
	text-align: center;
	color: white;
}

.hero h1 {
	font-size: 70px;
	font-weight: 700;
}

.hero p {
	font-size: 28px;
}

/* Services */
.services {
	background: #f8f9fa;
	padding: 80px 0;
}

.service-card {
	background: white;
	padding: 40px;
	border-radius: 15px;
	box-shadow: 0px 4px 15px rgba(0, 0, 0, 0.1);
	transition: 0.3s;
}

.service-card:hover {
	transform: translateY(-8px);
}

.service-card h3 {
	margin-bottom: 15px;
}

/* Footer */
.footer {
	background: #198754;
	color: white;
	text-align: center;
	padding: 0px;
}
</style>

</head>

<body>

	<!-- NAVBAR -->

	<nav class="navbar navbar-expand-lg navbar-dark shadow">

		<nav class="navbar navbar-expand-lg navbar-dark bg-success">

			<div class="container">

				<a class="navbar-brand " href="dashboard.jsp"> 🏥 HWPBTS </a>

				<button class="navbar-toggler" type="button"
					data-bs-toggle="collapse" data-bs-target="#navbarNav">

					<span class="navbar-toggler-icon"></span>

				</button>

			</div>

		</nav>

		<div class="collapse navbar-collapse" id="navbarNav">

			<ul class="navbar-nav ms-auto">

				<li class="nav-item"><a class="nav-link active"
					href="dashboard.jsp"> Home </a></li>

				<li class="nav-item"><a class="nav-link" href="addPatient.jsp">
						Add Patient </a></li>

				<li class="nav-item"><a class="nav-link" href="searchBed.jsp">
						Search Bed </a></li>

				<li class="nav-item"><a class="nav-link" href="viewBeds">
						Bed Availability </a></li>

				<li class="nav-item"><a class="nav-link text-danger fw-bold"
					href="logout"> Logout </a></li>

			</ul>

		</div>

		</div>

	</nav>

	<!-- HERO SECTION -->

	<section class="hero">

		<div>

			<h1>Hospital Ward Patient Bed Trace System</h1>

			<p>Smart Bed Allocation</p>

			<br>



		</div>

	</section>

	<!-- SERVICES -->

	<section class="services">

		<div class="container">

			<h2 class="text-center mb-5">More Info</h2>

			<div class="row">

				<div class="col-md-3">

					<div class="service-card text-center">

						<h3>Add Patient</h3>

						<p>Register and allocate beds.</p>

						<a href="addPatient.jsp" class="btn btn-success"> Open </a>

					</div>

				</div>

				<div class="col-md-3">

					<div class="service-card text-center">

						<h3>Search Bed</h3>

						<p>Find patient details instantly.</p>

						<a href="searchBed.jsp" class="btn btn-success"> Open </a>

					</div>

				</div>

				<div class="col-md-3">

					<div class="service-card text-center">

						<h3>Bed Availability</h3>

						<p>Check available / occupied beds live.</p>

						<a href="viewBeds" class="btn btn-success"> Open </a>

					</div>

				</div>

				<div class="col-md-3">

					<div class="service-card text-center">

						<h3>Logout</h3>

						<p>Securely sign out from system.</p>

						<a href="logout" class="btn btn-danger"> Logout </a>

					</div>

				</div>

			</div>

		</div>

	</section>

	<!-- FOOTER -->

	<footer class="footer">

		<h5>THANK YOU..</h5>

		<p>hospitalwpbts@gmail.com/ +91 8000809991/ @2026</p>


	</footer>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
