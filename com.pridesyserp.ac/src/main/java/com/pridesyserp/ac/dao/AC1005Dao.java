/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.GroupPeriod;
import com.pridesyserp.ac.model.Period;
import java.sql.Date;

import java.util.Map;
import org.springframework.stereotype.Repository;

@Repository
public interface AC1005Dao extends BaseDao {

    Period savePeriod(Period period);

    GroupPeriod saveGroupPeriod(GroupPeriod period);

    Map saveOpeningPeriods(Map<String, Object> params, Long userNo, Long companyNo);

    String removePeriod(String Period);

    void processPeriod(Long periodno, Date startDate, Date endDate, Long empNo, Long companyNo, Long opnPeriod, Long maxPeriod);

    Map getPeriodClose(Long periodNo);

    void periodClose(String periodno, Long maxPro);
}
