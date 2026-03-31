<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Index Page</title>
<link rel="stylesheet" type="text/css" href="./base.css">
<!--  BootStrap css link -->
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css"
	integrity="sha384-xOolHFLEh07PJGoPkLv1IbcEPTNtaed2xpHsD9ESMhqIYd0nLMwNLD69Npy4HI+N"
	crossorigin="anonymous">
</head>
<body>

	<!-- Java Script -->
	<script
		src="https://cdn.jsdelivr.net/npm/jquery@3.5.1/dist/jquery.slim.min.js"
		integrity="sha384-DfXdz2htPH0lsSSs5nCTpuj/zy4C+OGpamoFVy38MVBnE+IbbVYUew+OrCXaRkfj"
		crossorigin="anonymous"></script>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/js/bootstrap.bundle.min.js"
		integrity="sha384-Fy6S3B9q64WdZWQUiU+q4/2Lc9npb8tCaSX9FK7E8HnRr0Jz8D6OP9dO5Vg3Q9ct"
		crossorigin="anonymous"></script>
	<!--end Script  -->

	<!-- Navbar Start -->
	<nav class="navbar navbar-expand-lg navbar-dark bg-primary"> <a
		class="navbar-brand" href="#">SOFTRONIX</a>
	<button class="navbar-toggler" type="button" data-toggle="collapse"
		data-target="#navbarSupportedContent"
		aria-controls="navbarSupportedContent" aria-expanded="false"
		aria-label="Toggle navigation">
		<span class="navbar-toggler-icon"></span>
	</button>

	<div class="collapse navbar-collapse" id="navbarSupportedContent">
		<ul class="navbar-nav mr-auto">
			<li class="nav-item active"><a class="nav-link" href="#">Home
					<span class="sr-only">(current)</span>
			</a></li>
			<li class="nav-item"><a class="nav-link" href="#">About Us</a></li>

			<li class="nav-item"><a class="nav-link" href="#">Services</a></li>

			<li class="nav-item"><a class="nav-link" href="#">Contact</a></li>

			<li class="nav-item"><a class="nav-link" href="#">Career</a></li>


		</ul>
		<form class="form-inline my-2 my-lg-0">
			<input class="form-control mr-sm-2" type="search"
				placeholder="Search" aria-label="Search">
			<button class="btn btn-outline-success my-2 my-sm-0" type="submit">Search</button>
		</form>
	</div>
	</nav>

	<!-- Navbar End -->
	<!-- ------------------------------------------------------------------------------ -->
	<div class="cantainer" align="center">

		<divclass="jumbotron">

		<h1 align="center">Welcome to SOFTRONIX PORTAL</h1>
		<br>
		<br>
		<br>

		<form action="../edit/${employee.eid}" method="post" align="center">
		<table align="center">

			<tr>

				<td>Employee ID</td>
				<td><input type="text" name="eid" value="${employee.eid}" readonly="readonly"></td>

			</tr>
			
			<tr>

				<td>Employee Name</td>
				<td><input type="text" name="ename" value="${employee.ename}"></td>

			</tr>
			
			<tr>

				<td>Employee Salary</td>
				<td><input type="text" name="esal" value="${employee.esal}"></td>

			</tr>
			
			<tr>

				<td>Employee Gender</td>
				<td><input type="text" name="gender" value="${employee.gender}"></td>

			</tr>
			
			<tr>

				<td>Employee Address</td>
				<td><input type="text" name="eaddr" value="${employee.eaddr}"></td>

			</tr>

		</table>
		
		<input type="submit" name="button" value="Update" class="btn btn-lg btn-primary">
		
		</form>
	</div>

	</div>

</body>
</html>