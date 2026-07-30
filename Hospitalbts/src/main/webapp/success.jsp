<%@ page language="java" contentType="text/html;charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Success</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<style>
body {
	font-family: Arial, sans-serif;
	background-color: #f8f9fa;
}

.hero {
	min-height: 300px;
	display: flex;
	justify-content: center;
	align-items: center;
	flex-direction: column;
}

.hero h2 {
	color: #198754;
	font-size: 42px;
	font-weight: 700;
}

.bed-id-box {
	background: white;
	border: 2px dashed #198754;
	border-radius: 12px;
	padding: 20px 40px;
	margin: 25px 0;
	text-align: center;
}

.bed-id-box .label {
	font-size: 16px;
	color: #6c757d;
}

.bed-id-box .value {
	font-size: 36px;
	font-weight: 700;
	color: #198754;
	letter-spacing: 2px;
}

.hero a {
	text-decoration: none;
	background: #198754;
	color: white;
	padding: 8px 15px;
	border-radius: 8px;
	font-size: 18px;
	font-weight: 600;
	margin-top: 10px;
}

.hero a:hover {
	background: #146c43;
}
</style>

</head>

<body>

	<section class="hero">

		<div class="text-center">

			<h2>✅ Patient Added Successfully</h2>

			<% if (request.getAttribute("patientName") != null) { %>
				<p class="mb-0">Patient: <strong><%= request.getAttribute("patientName") %></strong></p>
			<% } %>

			<div class="bed-id-box">
				<div class="label">Allocated Smart Bed ID</div>
				<div class="value">
					<%= request.getAttribute("allocatedBedId") != null ? request.getAttribute("allocatedBedId") : "N/A" %>
				</div>
			</div>

			<a href="dashboard.jsp"> Go To Dashboard </a>

		</div>

	</section>

</body>
</html>
