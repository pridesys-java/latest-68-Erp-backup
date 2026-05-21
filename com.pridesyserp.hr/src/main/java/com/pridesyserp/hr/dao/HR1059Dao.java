/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.HR1059Dto;
import com.pridesyserp.hr.jpa.entity.HrAttendance;
import java.util.List;

/**
 *
 * Manual Attendance Register ( HR_1059)
 */
public interface HR1059Dao extends BaseDao {

    HR1059Dto saveAttndenceRp(HR1059Dto attnDto);

    HrAttendance saveAttendanceCorrection(HrAttendance master);

    List getOtStatus(HrAttendance hrattendance);
}
