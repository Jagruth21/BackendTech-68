<%@ page language="java" contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Login</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<link
	href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600&display=swap"
	rel="stylesheet">

<link rel="stylesheet" href="css/style.css">

</head>

<body>

	<!-- Hero Section -->
	<section class="hero">

		<div>

			<section class="hero">

				<div class="text-center"
					style="background-color: #198754; color: white; padding: 0px;">

					<h1>Hospital Ward Patient Bed Trace System</h1>

					<p>Smart Bed Allocation</p>

				</div>

			</section>
		</div>

	</section>

	<!-- Login Section -->
	<section class="py-5 bg-light">

		<div class="container">

			<div class="row justify-content-center">

				<div class="col-md-8">

					<div class="card shadow-lg border-0">

						<div class="card-body p-5">

							<div class="row align-items-center">

								<div class="col-md-5 text-center">

									<img src="images/PBTS.jpg" alt="Hospital Login"
										class="img-fluid">

								</div>

								<!-- Right Side Form -->
								<div class="col-md-7">

									<h2 class="text-center mb-4">Login</h2>

									<form action="login" method="post">

										<div class="mb-3">

											<input type="text" name="username" class="form-control"
												placeholder="Enter Username" required>

										</div>

										<div class="mb-3">

											<input type="password" name="password" class="form-control"
												placeholder="Enter Password" required>

										</div>

										<div class="d-grid">

											<button type="submit" class="btn btn-success">Login

											</button>

										</div>

									</form>

									<div class="text-center mt-4">

										New User? <a href="register.jsp"> Register Here </a>

									</div>

									<div class="text-center mt-2">

										<a href="adminLogin.jsp"> Admin Login </a>

									</div>

								</div>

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
