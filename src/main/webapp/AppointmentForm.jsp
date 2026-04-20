<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>Insert title here</title>
	<style>
		body {
		font-family: Arial, sans-serif; 
		background: #f4f4f4; 
		padding: 40px;
		}
		h1 { 
		text-align: center; 
		color: #2c3e50; 
		}
		.container { 
		max-width: 600px; 
		margin: 0 auto; 
		background: white; 
		padding: 30px; 
		border-radius: 8px; 
		}
		label { 
		display: block; 
		margin-top: 15px; 
		font-weight: bold; 
		}
		input, select, textarea { 
		width: 100%; 
		padding: 8px; 
		margin-top: 5px; 
		box-sizing: border-box; 
		}
		button { 
		margin-top: 20px; 
		padding: 12px 30px; 
		background: #e67e22; 
		color: white; 
		border: none; 
		border-radius: 4px; 
		cursor: pointer; 
		font-size: 16px; 
		}
		button:hover { 
		background: #d35400; 
		}
	</style>
</head>
<body>
	<h1>Medical Appointment Form</h1>
	
	<div class="container">
		<h2>Make an Appointment</h2>
		
		<form action="AppointmentServlet" method="post">
			<label for="pname">Patient Name</label>
			<input type="text" id="pname" name="pname" required>
			
			<label for="phone">Phone Number</label>
			<input type="text" id="phome" name="phone" required>
			
			<label for="email">Email</label>
			<input type="email" id="email" name="email" required>
			
			<label for="symptoms">Symptoms</label>
			<input type="text" id="symptoms" name="symptoms" required>
			
			<label for="apptDate">Select Date </label>
			<input type="date" id="apptDate" name="apptDate" required>
			
			<label for="depatment">Department</label>
			<select id="department" name="department" required>
				<option value="">Select Department </option>
				<option value="General">General</option>
				<option value="Cardiology">Cardiology</option>
				<option value="Dermatology">Dermatology</option>
				<option value="Orthopedics">Orthopedics</option>
			</select>
			
			<label for="gender">Gender</label>
			<select id="gender" name="gender" required>
				<option value="">Select Gender </option>
				<option value="Female">Female</option>
				<option value="Male">Male</option>
				<option value="Other">Other</option>
			</select>
			
			<label for="apptTime">Time</label>
			<input type="time" id="apptTime" name="apptTime" required>
			
			<button type="submit">Make an Appointment</button>
		</form>
	</div>
</body>
</html>