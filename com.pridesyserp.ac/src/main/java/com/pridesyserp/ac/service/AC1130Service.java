/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1130Dao;
import com.pridesyserp.ac.model.Moneyreq;
import com.pridesyserp.ac.model.Moneyreqdtl;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class AC1130Service {

    @Autowired
    AuthService auth;

    @Autowired
    private AC1130Dao dao;

    @Transactional
    public Moneyreq saveMoneyReq(Moneyreq data) {

        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            data.STAT = "W";
            data.STATUS_NO = 0L;
            data.NEXT_STATUS_NO = 1L;
          long millis = System.currentTimeMillis();
         java.sql.Date date = new java.sql.Date(millis);
          data.NewDate = date;// new SimpleDateFormat("dd-MM
            String companyAlias=dao.getcompanyAlias();
            data.MONEYREQ_ID=dao.getPkId(companyAlias, data.NewDate);
            
        }

        data.SS_CREATOR = auth.getUserNo();
        data.SS_OG_NO = auth.getCompanyNo();
        data.COMPANY_NO = auth.getCompanyNo();
        data.SS_MODIFIER = auth.getUserNo();

        if (data.SQL_STATE != KEY.SQL_DELETE) {
            data = dao.saveMoneyreq(data);
        }

        if (data.DTL_LIST != null) {
            data.DTL_LIST = this.saveMoneyreqDtl(data.DTL_LIST, data.MONEYREQ_NO);
        }

        return data;
    }

    public List<Moneyreqdtl> saveMoneyreqDtl(List<Moneyreqdtl> dataList, Long moneyReqNo) {
        List<Moneyreqdtl> resultdata = new ArrayList<>();
        for (Moneyreqdtl data : dataList) {
            data.MONEYREQ_NO = moneyReqNo;
            data.SS_CREATOR = auth.getUserNo();
            data.SS_OG_NO = auth.getCompanyNo();
            data.COMPANY_NO = auth.getCompanyNo();
            data.SS_MODIFIER = auth.getUserNo();
            Moneyreqdtl datasave = dao.saveMoneyreqdtl(data);

            if (datasave.SQL_STATE != KEY.SQL_DELETE) {
                resultdata.add(datasave);
            }

        }
        return resultdata;
    }

    @Transactional
    public String deleteMoneyReq(Long moneyReqNo) {
        dao.moneyReqDelete(moneyReqNo);

        return null;
    }

}
