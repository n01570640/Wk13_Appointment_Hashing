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
		text-align: center; 
		}
		.container { 
		max-width: 500px; 
		margin: 0 auto; 
		background: white; 
		padding: 40px; 
		border-radius: 8px; 
		}
		h1 { 
		color: #27ae60; 
		}
		a { 
		display: inline-block; 
		margin-top: 20px; 
		padding: 10px 20px; 
		background: #3498db; 
		color: white; 
		text-decoration: none; 
		border-radius: 4px; 
		}
	</style>
</head>
<body>
	<div class="container">
		<h1>Appointment Saved</h1>
		<p>Your appointment details have been hashed and saved to the datbase.</p>
		<p>All fields were hashed using Sha-256 before being stored.</p>
		<a href="AppointmentForm.jsp">Book Another Appointment</a>
	</div>
</body>
</html>