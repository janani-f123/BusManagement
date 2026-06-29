package com.wipro.bus.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.wipro.bus.bean.ScheduleBean;
import com.wipro.bus.util.DBUtil;

public class ScheduleDAO {

    public String createSchedule(ScheduleBean scheduleBean) {
        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = DBUtil.getDBConnection();

            String query = "INSERT INTO SCHEDULE_TBL VALUES(?,?,?,?,?)";
            ps = con.prepareStatement(query);
            ps.setString(1, scheduleBean.getScheduleID());
            ps.setString(2, scheduleBean.getSource());
            ps.setString(3, scheduleBean.getDestination());
            ps.setString(4, scheduleBean.getStartTime());
            ps.setString(5, scheduleBean.getArrivalTime());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                return "SUCCESS";
            } else {
                return "FAIL";
            }

        } catch (Exception e) {
            e.printStackTrace();
            return "FAIL";
        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public String generateID(String source, String destination) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        String scheduleId = "";
        int seq = 0;

        try {
            con = DBUtil.getDBConnection();

            String query = "SELECT SCHEDULE_SEQ.NEXTVAL FROM DUAL";
            ps = con.prepareStatement(query);
            rs = ps.executeQuery();

            if (rs.next()) {
                seq = rs.getInt(1);
            }
            scheduleId = source.substring(0, 2).toUpperCase() + destination.substring(0, 2).toUpperCase() + Integer.toString(seq);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return scheduleId;
    }

    public ArrayList<ScheduleBean> viewSchedule(String source, String destination) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        ArrayList<ScheduleBean> scheduleList = new ArrayList<>();

        try {
            con = DBUtil.getDBConnection();

            String query = "SELECT * FROM SCHEDULE_TBL WHERE SOURCE=? AND DESTINATION=?";
            ps = con.prepareStatement(query);
            ps.setString(1, source);
            ps.setString(2, destination);

            rs = ps.executeQuery();

            while (rs.next()) {
                ScheduleBean scheduleBean = new ScheduleBean();
                scheduleBean.setScheduleID(rs.getString("SCHEDULEID"));
                scheduleBean.setSource(rs.getString("SOURCE"));
                scheduleBean.setDestination(rs.getString("DESTINATION"));
                scheduleBean.setStartTime(rs.getString("STARTTIME"));
                scheduleBean.setArrivalTime(rs.getString("ARRIVALTIME"));

                scheduleList.add(scheduleBean);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return scheduleList;
    }
}