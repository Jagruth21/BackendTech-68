<%@ page language="java" contentType="text/html;charset=UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.model.Patient"%>
<%@ page import="com.dao.PatientDAO"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>No Bed Available</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<link rel="stylesheet" href="css/style.css">

</head>

<body>

	<%
	String wardType = request.getParameter("wardType");
	Patient pending = (Patient) session.getAttribute("pendingPatient");

	if (pending == null) {
		response.sendRedirect("addPatient.jsp");
		return;
	}

	PatientDAO dao = new PatientDAO();
	List<Patient> wardPatients = dao.getPatientsByWardAndStatus(wardType, "Admitted");
	%>

	<div class="container py-5">

		<div class="alert alert-warning text-center">
			<h3>No beds currently available in <%= wardType %> ward</h3>
			<p>
				New patient <strong><%= pending.getPatientName() %></strong> is waiting for a bed.
				You can discharge one of the currently admitted patients below to free a bed for them,
				or go back and choose a different ward.
			</p>
		</div>

		<div class="table-responsive">
			<table class="table table-bordered table-striped align-middle">
				<thead class="table-dark">
					<tr>
						<th>ID</th>
						<th>Name</th>
						<th>Disease</th>
						<th>Bed ID</th>
						<th>Action</th>
					</tr>
				</thead>
				<tbody>
					<% if (wardPatients.isEmpty()) { %>
					<tr>
						<td colspan="5" class="text-center">No admitted patients found in this ward.</td>
					</tr>
					<% } else {
						for (Patient p : wardPatients) { %>
					<tr>
						<td><%= p.getPatientId() %></td>
						<td><%= p.getPatientName() %></td>
						<td><%= p.getDisease() %></td>
						<td><%= p.getSmartBedId() %></td>
						<td>
							<form action="dischargeAndAdmit" method="post"
								onsubmit="return confirm('Discharge this patient and admit the new patient in their bed?');">
								<input type="hidden" name="patientIdToDischarge" value="<%= p.getPatientId() %>">
								<button type="submit" class="btn btn-sm btn-warning">
									Discharge &amp; Allocate Bed
								</button>
							</form>
						</td>
					</tr>
					<% } } %>
				</tbody>
			</table>
		</div>

		<div class="text-center mt-4">
			<a href="addPatient.jsp" class="btn btn-outline-secondary">Back to Add Patient</a>
		</div>

	</div>

</body>
</html>
