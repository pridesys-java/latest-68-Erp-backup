/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ba.dao;

import java.util.List;
import java.util.Map;

/**
 *
 *   @author AZIZ
 */
public interface HRDao extends BaseDao {
    Map getAttendanceStatus(String periodDate, Long companyNo);
    List getMonthlyAttendance(String periodDate, Long companyNo);
    List getLeaveAttendence (String periodDate, Long companyNo);
    
}
