/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1288Dao;
import com.pridesyserp.ac.model.Moneyadjust;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class AC1288Service {
 @Autowired
    AuthService auth;

    @Autowired
    private AC1288Dao dao;

    @Transactional
    public List<Moneyadjust> Moneyadjust(List<Moneyadjust> dataList) {
        List<Moneyadjust> resultdata = new ArrayList<>();
        for (Moneyadjust data : dataList) {
            data.SS_CREATOR = auth.getUserNo();
            data.SS_OG_NO = auth.getCompanyNo();
            data.COMPANY_NO = auth.getCompanyNo();
            data.SS_MODIFIER = auth.getUserNo();
           long millis=System.currentTimeMillis();  
           java.sql.Date date=new java.sql.Date(millis);  
           data.NewDate =date;// new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault()).format(new java.util.Date());
            Moneyadjust datasave = dao.saveMoneyadjust(data);

            if (datasave.SQL_STATE != KEY.SQL_DELETE) {
                resultdata.add(datasave);
            }

        }
        return resultdata;
    }
}

