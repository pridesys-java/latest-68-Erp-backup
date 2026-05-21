/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.HR1122Dto;
import com.pridesyserp.hr.jpa.entity.HrLeavetran;
import java.sql.Date;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface HR1122Dao extends BaseDao {

  Map processManual(HrLeavetran data);
// Map processPeriodBalance(Long leaveNo, Long empNo, Date startPeriodDate,
//            Date endPeriodDate);
 String updateLeaveEmp(Long empNo, Date stdate);
 public Map processPeriodBalance(HR1122Dto data);
 Map processMassEntry(HrLeavetran data);
}
