<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Schedule</title>
</head>
<body>
	<h1>Enter Schedule Details</h1>
	<form action="MainServlet" method="post">
		<input type="hidden" name="operation" value="newSchedule">
		<table>
			<tr>
				<td>Source:</td>
				<td><input type="text" name="source"></td>
			</tr>
			<tr>
				<td>Destination:</td>
				<td><input type="text" name="destination"></td>
			</tr>
			<tr>
				<td>Start Time:</td>
				<td><input type="text" name="startTime"></td>
			</tr>
			<tr>
				<td>Arrival Time:</td>
				<td><input type="text" name="arrivalTime"></td>
			</tr>
		</table>
		<button type="submit">Create Schedule</button>
	</form>
</body>
</html>