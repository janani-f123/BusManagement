package com.wipro.bus.service;

import java.util.ArrayList;

import com.wipro.bus.bean.ScheduleBean;
import com.wipro.bus.dao.ScheduleDAO;
import com.wipro.bus.util.InvalidInputException;

public class Administrator {
	ScheduleDAO scheduleDAO = new ScheduleDAO();
	public String addSchedule(ScheduleBean scheduleBean) throws InvalidInputException{
		if(scheduleBean==null) {
			throw new InvalidInputException("Schedule Bean Object cannot be null");
		}
		if(scheduleBean.getSource() == null || scheduleBean.getDestination() == null ||scheduleBean.getSource().isEmpty()||scheduleBean.getDestination().isEmpty()) {
			throw new InvalidInputException("Source and Destination cannot be empty");
		}
		if(scheduleBean.getSource().length()<2||scheduleBean.getDestination().length()<2) {
			throw new InvalidInputException("Source and Destination cannot have less than two letters");
		}
		if(scheduleBean.getSource().equalsIgnoreCase(scheduleBean.getDestination())) {
			return "Source and Destination Same";
		}
		String scheduleId = scheduleDAO.generateID(scheduleBean.getSource(),scheduleBean.getDestination());
		scheduleBean.setScheduleID(scheduleId);
		String created = scheduleDAO.createSchedule(scheduleBean);
		if(created.equals("SUCCESS")) {
			return "SUCCESS";
		}
		else {
			return "FAIL";
		}
	}
	public ArrayList<ScheduleBean> viewSchedule(String source, String destination){
		ArrayList<ScheduleBean> scheduleList = scheduleDAO.viewSchedule(source, destination);
		return scheduleList;
	}
}
