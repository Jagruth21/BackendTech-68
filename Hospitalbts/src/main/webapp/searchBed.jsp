<%@ page language="java" contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Search Bed</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<link rel="stylesheet" href="css/style.css">

</head>

<body>


	<section class="text-center">

		<div class="text-center"
			style="background-color: #198754; color: white; padding: 0px;">

			<h1>Search Patient</h1>

			<p>Using Smart Bed ID</p>

		</div>

	</section>

	<div class="container py-5">

		<div class="row justify-content-center">

			<div class="col-lg-6">

				<div class="card shadow border-0">

					<div class="card-body p-5">

						<h2 class="text-center text-success mb-4">Bed Details</h2>

						<form action="searchBed" method="post">

							<div class="mb-4">

								<label class="form-label"> Smart Bed ID </label> <input
									type="text" name="bedId" class="form-control"
									placeholder="ICU101" required>

							</div>

							<button type="submit" class="btn btn-success w-100">

								Search</button>

						</form>

					</div>

				</div>

			</div>

		</div>

	</div>


</body>
</html>
