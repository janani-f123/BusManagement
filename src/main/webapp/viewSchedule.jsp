<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Schedule</title>
</head>
<body>
	<form action="MainServlet" method="post">
		<input type="hidden" name="operation" value="viewSchedule">
		<table>
			<tr>
				<td>Enter Source:</td>
				<td><Input type="text" name="source"></td>
			</tr>
			<tr>
				<td>Enter Destination:</td>
				<td><Input type="text" name="destination"></td>
			</tr>
		</table>
		<button type="submit">Search Schedule</button>
	</form>
</body>
</html>