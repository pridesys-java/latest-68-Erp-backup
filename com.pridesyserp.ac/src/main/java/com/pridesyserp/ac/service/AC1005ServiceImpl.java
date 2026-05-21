/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1005Dao;
import com.pridesyserp.ac.model.GroupPeriod;
import com.pridesyserp.ac.model.Period;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
/**
 *
 * @author pridesys
 */

 @Service
public class AC1005ServiceImpl implements  AC1005Service {

    private AuthService authService;
    private AC1005Dao dao;

    @Autowired
    public AC1005ServiceImpl(AuthService authService, AC1005Dao dao) {
        this.dao = dao;
        this.authService = authService;
    }
   
    @Override
    @Transactional
     public Period savePeriod(Period period) {
         period.SS_CREATOR = authService.getUserNo();
         period.SS_OG_NO = authService.getCompanyNo();
         period.COMPANY_NO = authService.getCompanyNo();
         if (period.SQL_STATE != KEY.SQL_DELETE) {
             period = dao.savePeriod(period);
         }

         return period;
     }
    
    @Override
    @Transactional
    public GroupPeriod saveGroupPeriod(GroupPeriod groupPeriod) {
        groupPeriod.SS_CREATOR = authService.getUserNo();
        groupPeriod.SS_OG_NO = authService.getCompanyNo();
        groupPeriod.SS_MODIFIER = authService.getUserNo();
        groupPeriod.COMPANY_NO = authService.getCompanyNo();
        DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
        String startDate = formatter.format(groupPeriod.START_PERIOD_DATE);
        String EndDate = formatter.format(groupPeriod.END_PERIOD_DATE);
        groupPeriod.PERIOD_RANGE = startDate + "-" + EndDate;

        if (groupPeriod.SQL_STATE != KEY.SQL_DELETE) {
            groupPeriod = dao.saveGroupPeriod(groupPeriod);
        }

        return groupPeriod;
    }
}
