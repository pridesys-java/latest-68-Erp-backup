/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.Hr1027MassDto;
import com.pridesyserp.hr.jpa.entity.HrLeavetran;
import java.sql.Date;
import java.util.List;
import java.util.Map;

/**
 *
 * HR_1027 Direct Apply and Approval
 */
public interface HR1027Dao extends BaseDao {

    Map periodBalance(Long leaveNo, Long empNo, Date PeriodDate, Date startPeriodDate,
            Date endPeriodDate, Long gCompanyNo);

    HrLeavetran processPeriodBalance(HrLeavetran data);

    void processbuttonOk(HrLeavetran data);

	Map saveMassEmpLeave(Hr1027MassDto dto);
}
