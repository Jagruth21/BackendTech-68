<%@ page language="java" contentType="text/html;charset=UTF-8"%>
<%@ page import="com.model.Patient"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Edit Patient</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<link rel="stylesheet" href="css/style.css">

</head>

<body>

	<%
	Patient patient = (Patient) request.getAttribute("patient");
	%>

	<div class="container py-5">

		<div class="row justify-content-center">

			<div class="col-lg-6">

				<div class="card shadow border-0">

					<div class="card-body p-5">

						<h2 class="text-center text-primary mb-4">Edit Patient</h2>

						<form action="editPatient" method="post">

							<input type="hidden" name="patientId" value="<%= patient.getPatientId() %>">

							<div class="mb-3">
								<label class="form-label">Patient Name</label>
								<input type="text" name="patientName" class="form-control"
									value="<%= patient.getPatientName() %>" required>
							</div>

							<div class="mb-3">
								<label class="form-label">Contact Number</label>
								<input type="text" name="contactNumber" class="form-control"
									value="<%= patient.getContactNumber() == null ? "" : patient.getContactNumber() %>">
							</div>

							<div class="mb-3">
								<label class="form-label">Age</label>
								<input type="number" name="age" class="form-control"
									value="<%= patient.getAge() %>" required>
							</div>

							<div class="mb-3">
								<label class="form-label">Gender</label>
								<select name="gender" class="form-select">
									<option <%= "Male".equals(patient.getGender()) ? "selected" : "" %>>Male</option>
									<option <%= "Female".equals(patient.getGender()) ? "selected" : "" %>>Female</option>
								</select>
							</div>

							<div class="mb-4">
								<label class="form-label">Disease</label>
								<input type="text" name="disease" class="form-control"
									value="<%= patient.getDisease() %>" required>
							</div>

							<div class="alert alert-secondary">
								Ward, Floor, Block and Bed ID are managed through admission / discharge,
								not edited directly here.
							</div>

							<button type="submit" class="btn btn-primary w-100">Save Changes</button>

						</form>

						<div class="text-center mt-4">
							<a href="viewPatients">Back to All Patients</a>
						</div>

					</div>

				</div>

			</div>

		</div>

	</div>

</body>
</html>
