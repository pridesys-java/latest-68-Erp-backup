package com.pridesyserp.hr.dao;

import java.util.List;
import java.util.Map;

/**
 *
 * @author masum
 */
public interface AttendanceDao {

    public Map<String, Object> getAttendanceStatus(Map<String, Object> params);

    public List<Map<String, Object>> getMonthlyAttendance(Map<String, Object> params);

    public List<Map<String, Object>> getLeaveAttendence(Map<String, Object> params);

}
