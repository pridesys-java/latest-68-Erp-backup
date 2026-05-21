/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1282Dao;
import com.pridesyserp.ac.model.Moneypay;
import com.pridesyserp.ac.model.MoneypayDist;
import com.pridesyserp.ac.model.Moneypaydtl;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */

@Service
public class AC1282Service {

    @Autowired
    AuthService auth;

    @Autowired
    private AC1282Dao dao;

    @Transactional
    public Moneypay saveMoneypay(Moneypay data) {

        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            data.PAYMENT_FORM = "TLB";
        }

        data.SS_CREATOR = auth.getUserNo();
        data.SS_OG_NO = auth.getCompanyNo();
        data.COMPANY_NO = auth.getCompanyNo();
        data.SS_MODIFIER = auth.getUserNo();
        long millis = System.currentTimeMillis();
        java.sql.Date date = new java.sql.Date(millis);
        data.NewDate = date;// new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault()).format(new java.util.Date());
        if (data.SQL_STATE != KEY.SQL_DELETE) {
            data = dao.saveMoneypay(data);
        }

        if (data.DTL_LIST != null) {
            data.DTL_LIST = this.saveMoneypaydtl(data.DTL_LIST, data.MONEYPAY_NO);
        }
        
         if (data.DTL_LIST_DIST != null) {
            data.DTL_LIST_DIST = this.saveMMoneypayDist(data.DTL_LIST_DIST, data.MONEYPAY_NO);
        }

        return data;
    }

    public List<Moneypaydtl> saveMoneypaydtl(List<Moneypaydtl> dataList, Long moneyPayNo) {
        List<Moneypaydtl> resultdata = new ArrayList<>();
        for (Moneypaydtl data : dataList) {
            data.MONEYPAY_NO = moneyPayNo;
            data.SS_CREATOR = auth.getUserNo();
            data.SS_OG_NO = auth.getCompanyNo();
            data.COMPANY_NO = auth.getCompanyNo();
            data.SS_MODIFIER = auth.getUserNo();
            Moneypaydtl datasave = dao.saveMoneypaydtl(data);

            if (datasave.SQL_STATE != KEY.SQL_DELETE) {
                resultdata.add(datasave);
            }

        }
        return resultdata;
    }
    
    public List<MoneypayDist> saveMMoneypayDist(List<MoneypayDist> dataList, Long moneyPayNo) {
        List<MoneypayDist> resultdata = new ArrayList<>();
        for (MoneypayDist data : dataList) {
            data.MONEYPAY_NO = moneyPayNo;
            data.SS_CREATOR = auth.getUserNo();
            data.SS_OG_NO = auth.getCompanyNo();
            data.COMPANY_NO = auth.getCompanyNo();
            data.SS_MODIFIER = auth.getUserNo();
            MoneypayDist datasave = dao.saveMoneypayDist(data);

            if (datasave.SQL_STATE != KEY.SQL_DELETE) {
                resultdata.add(datasave);
            }

        }
        return resultdata;
    }

    @Transactional
    public String deleteMoneyReq(Long moneyReqNo) {
        dao.moneyPayDelete(moneyReqNo);

        return null;
    }
    
      @Transactional
    public Map savePostVoucher(Moneypay master) {        
        Map result = dao.saveProcessVoucher(master);
        return result;

    }

}
