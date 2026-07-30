<%@ page language="java" contentType="text/html;charset=UTF-8"%>
<%@ page import="com.model.Patient"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Patient Details</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<link rel="stylesheet" href="css/style.css">

</head>

<body>


	<section class="hero">

		<div>

			<section class="hero">


				<div class="text-center"
					style="background-color: #198754; color: white; padding: 0px;">

					<h1>Patient Information</h1>

					<p>View Complete Patient - Bed Details</p>

				</div>

			</section>
		</div>

	</section>

	<%
	Patient patient = (Patient) request.getAttribute("patient");
	%>

	<div class="container py-5">

		<div class="row justify-content-center">

			<div class="col-lg-8">

				<div class="card shadow border-0">

					<div class="card-body p-5">

						<h2 class="text-success text-center mb-4">Patient Details</h2>

						<table class="table table-bordered table-striped">

							<tr>
								<th>Patient Name</th>
								<td><%=patient.getPatientName()%></td>
							</tr>

							<tr>
								<th>Age</th>
								<td><%=patient.getAge()%></td>
							</tr>

							<tr>
								<th>Gender</th>
								<td><%=patient.getGender()%></td>
							</tr>

							<tr>
								<th>Disease</th>
								<td><%=patient.getDisease()%></td>
							</tr>

							<tr>
								<th>Ward Type</th>
								<td><%=patient.getWardType()%></td>
							</tr>

							<tr>
								<th>Floor No</th>
								<td><%=patient.getFloorNo()%></td>
							</tr>

							<tr>
								<th>Block Name</th>
								<td><%=patient.getBlockName()%></td>
							</tr>

							<tr>
								<th>Smart Bed ID</th>
								<td><%=patient.getSmartBedId()%></td>
							</tr>

						</table>

						<div class="text-center mt-4">

							<a href="dashboard.jsp" class="btn btn-success"> Back To
								Dashboard </a>

						</div>

					</div>

				</div>

			</div>

		</div>

	</div>


</body>
</html>
