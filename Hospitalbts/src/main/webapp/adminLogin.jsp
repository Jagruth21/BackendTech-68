<%@ page language="java" contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Admin Login</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<link rel="stylesheet" href="css/style.css">

</head>

<body>

	<section class="hero">

		<div class="text-center"
			style="background-color: #212529; color: white; padding: 0px;">

			<h1>Admin Control Panel</h1>

			<p>Hospital Ward Patient Bed Trace System</p>

		</div>

	</section>

	<section class="py-5 bg-light">

		<div class="container">

			<div class="row justify-content-center">

				<div class="col-md-5">

					<div class="card shadow-lg border-0">

						<div class="card-body p-5">

							<h2 class="text-center mb-4">Admin Login</h2>

							<% if (request.getAttribute("errorMsg") != null) { %>
								<div class="alert alert-danger">
									<%= request.getAttribute("errorMsg") %>
								</div>
							<% } %>

							<form action="adminLogin" method="post">

								<div class="mb-3">
									<input type="text" name="username" class="form-control"
										placeholder="Admin Username" required>
								</div>

								<div class="mb-3">
									<input type="password" name="password" class="form-control"
										placeholder="Admin Password" required>
								</div>

								<div class="d-grid">
									<button type="submit" class="btn btn-dark">Login</button>
								</div>

							</form>

							<div class="text-center mt-4">
								New Admin? <a href="adminRegister.jsp">Register Here</a>
							</div>

							<div class="text-center mt-2">
								<a href="index.jsp">Back to Staff Login</a>
							</div>

						</div>

					</div>

				</div>

			</div>

		</div>

	</section>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
