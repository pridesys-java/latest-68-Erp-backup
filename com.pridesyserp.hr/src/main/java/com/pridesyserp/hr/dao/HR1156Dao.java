/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrAttendance;
import java.sql.Date;
import java.util.List;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface HR1156Dao extends BaseDao {

	Map processGetCurrectionData(HrAttendance data);

	Map processDelete(String attndNoList, String reason);

	HrAttendance processGeAdjustTime(HrAttendance data);

	Map processCurrectionData(HrAttendance data);

	Map processCurrectionEmp(HrAttendance data);

	Map processAbsentCurrection(Long adjustedHr, String adjustedWith, String adjustedType, Long sessionNo,
			Date schdDate);

	List<Map<String, Object>> checkAttendanceLock(List<HrAttendance> masterList);

	Map<String, Object> checkValidation(List<HrAttendance> masterList);
}
