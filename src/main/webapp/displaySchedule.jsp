<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@ page import="com.wipro.bus.bean.ScheduleBean"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Display Schedule</title>
</head>
<body>
	<%
	String message = (String) request.getAttribute("message");
	ArrayList<ScheduleBean> scheduleList = (ArrayList<ScheduleBean>) request.getAttribute("scheduleList");
	if (message != null) {
	%>
	<h3><%=message%></h3>
	<%
	} else if (scheduleList != null && !scheduleList.isEmpty()) {
	%>
	<table border="1">
		<thead>
			<tr>
				<th>Schedule ID</th>
				<th>Source</th>
				<th>Destination</th>
				<th>Start Time</th>
				<th>Arrival Time</th>
			</tr>
		</thead>
		<tbody>
			<%
			for (ScheduleBean scheduleBean : scheduleList) {
			%>
			<tr>
				<td><%=scheduleBean.getScheduleID()%></td>
				<td><%=scheduleBean.getSource()%></td>
				<td><%=scheduleBean.getDestination()%></td>
				<td><%=scheduleBean.getStartTime()%></td>
				<td><%=scheduleBean.getArrivalTime()%></td>
			</tr>
			<%
			}
			%>
		</tbody>
	</table>
	<%
	}
	%>
</body>
</html>