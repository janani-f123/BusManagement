package com.wipro.bus.servlets;

import java.io.IOException;
import java.util.ArrayList;

import com.wipro.bus.bean.ScheduleBean;
import com.wipro.bus.service.Administrator;
import com.wipro.bus.util.InvalidInputException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	Administrator administrator; 
	private static final long serialVersionUID = 1L;
	public String addSchedule(HttpServletRequest request) {
		ScheduleBean scheduleBean = new ScheduleBean();
		String source = request.getParameter("source");
		String destination = request.getParameter("destination");
		String startTime = request.getParameter("startTime");
		String arrivalTime = request.getParameter("arrivalTime");
		scheduleBean.setSource(source);
		scheduleBean.setDestination(destination);
		scheduleBean.setStartTime(startTime);
		scheduleBean.setArrivalTime(arrivalTime);
		try {
		administrator = new Administrator();
		String created = administrator.addSchedule(scheduleBean);
		return created;
		}catch(InvalidInputException e) {
			return e.getMessage();
		}
	}
	public ArrayList<ScheduleBean> viewSchedule(HttpServletRequest request){
		String source = request.getParameter("source");
		String destination = request.getParameter("destination");
		administrator = new Administrator();
		ArrayList<ScheduleBean> scheduleList = administrator.viewSchedule(source, destination);
		return scheduleList;
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    String operation = request.getParameter("operation");

	    if ("newSchedule".equals(operation)) {
	        String created = addSchedule(request);

	        if ("SUCCESS".equals(created)) {
	            response.sendRedirect("success.jsp");
	            return;
	        } else {
	            request.setAttribute("message", "Error in adding the record! Please try again!");
	            RequestDispatcher rd = request.getRequestDispatcher("errorInserting.jsp");
	            rd.forward(request, response);
	            return;
	        }
	    }

	    if ("viewSchedule".equals(operation)) {
	        ArrayList<ScheduleBean> scheduleList = viewSchedule(request);

	        if (scheduleList == null || scheduleList.isEmpty()) {
	            request.setAttribute("message", "No matching schedules exists! Please try again!");
	        } else {
	            request.setAttribute("scheduleList", scheduleList);
	        }

	        RequestDispatcher rd = request.getRequestDispatcher("displaySchedule.jsp");
	        rd.forward(request, response);
	    }
	}

}
