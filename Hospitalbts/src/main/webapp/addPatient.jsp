<%@ page language="java" contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Add Patient</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet">

<link rel="stylesheet"
      href="css/style.css">

</head>

<body>


<section class="hero">

    <div>

      
        		<section class="hero">

     <div class="text-center"
     style="background-color:#198754; color:white; padding:0px;">

        <h1>Add New Patient</h1>

        <p>
            Register Patient - Allocate Smart Bed
        </p>

    </div>

</section>

    </div>

</section>

<div class="container py-5">

    <div class="row justify-content-center">

        <div class="col-lg-8">

            <div class="card shadow border-0">

                <div class="card-body p-5">

                    <h2 class="text-center text-success mb-4">

                        Patient Registration

                    </h2>

                    <form action="addPatient"
                          method="post">

                        <div class="mb-3">

                            <label class="form-label">
                                Patient Name
                            </label>

                            <input type="text"
                                   name="patientName"
                                   class="form-control"
                                   required>

                        </div>

                        <div class="mb-3">

                            <label class="form-label">
                                Contact Number
                            </label>

                            <input type="text"
                                   name="contactNumber"
                                   class="form-control"
                                   placeholder="10-digit mobile number"
                                   pattern="[0-9]{10}"
                                   title="Enter a 10-digit contact number"
                                   required>

                            <div class="form-text">
                                Used to detect a returning patient so a new bed is allocated
                                without creating a duplicate record.
                            </div>

                        </div>

                        <div class="mb-3">

                            <label class="form-label">
                                Age
                            </label>

                            <input type="number"
                                   name="age"
                                   class="form-control"
                                   required>

                        </div>

                        <div class="mb-3">

                            <label class="form-label">
                                Gender
                            </label>

                            <select name="gender"
                                    class="form-select">

                                <option>Male</option>

                                <option>Female</option>

                            </select>

                        </div>

                        <div class="mb-3">

                            <label class="form-label">
                                Disease
                            </label>

                            <input type="text"
                                   name="disease"
                                   class="form-control"
                                   required>

                        </div>

                        <div class="mb-3">

                            <label class="form-label">
                                Ward Type
                            </label>

                            <select name="wardType"
                                    class="form-select">

                                <option value="ICU">ICU</option>

                                <option value="GENERAL">GENERAL</option>

                                <option value="EMERGENCY">EMERGENCY</option>

                            </select>

                        </div>

                        <div class="mb-3">

                            <label class="form-label">
                                Floor Number
                            </label>

                            <select name="floorNo"
                                    class="form-select">

                                <option value="1">1</option>

                                <option value="2">2</option>

                                <option value="3">3</option>

                            </select>

                        </div>

                        <div class="mb-4">

                            <label class="form-label">
                                Block Name
                            </label>

                            <select name="blockName"
                                    class="form-select">

                                <option value="A">A</option>

                                <option value="B">B</option>

                                <option value="C">C</option>

                            </select>

                        </div>

                        <button type="submit"
                                class="btn btn-success w-100">

                            Allocate Bed

                        </button>

                    </form>

                </div>

            </div>

        </div>

    </div>

</div>


</body>
</html>
