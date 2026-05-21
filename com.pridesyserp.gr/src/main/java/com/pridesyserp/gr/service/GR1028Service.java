/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.service;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.gr.dao.GR1028Dao;
import com.pridesyserp.gr.dto.BillPaymentDtlDto;
import com.pridesyserp.gr.dto.BillPaymentDto;
import com.pridesyserp.gr.dto.BillPaymentdistDto;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class GR1028Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    KeyDao keyDao;

    @Autowired
    GR1028Dao dao;
    @Autowired
    SpRepo spRepo;

    @Transactional
    public BillPaymentDto saveBillPayment(BillPaymentDto data) {

        if (data.SQL_STATE == 1) {
            data.BILL_PAYNO = keyDao.getPk("IN_BILL_PAYMENT", "BILL_PAYNO", null);

            data.BILL_PAYID = keyDao.getId("IN_BILL_PAYMENT", "BILL_PAYID", null, data.PAY_DATE, "GR_1028", null);
        }

        //TO_CHAR (D.POST_DATE, 'DD/MM/RRRR') APPROVE_DATE     
        data.SS_CREATOR = auth.getUserNo();
        data.SS_OG_NO = auth.getCompanyNo();
        data.SS_MODIFIER = auth.getUserNo();
        data.COMPANY_NO = auth.getCompanyNo();
        data.SS_CREATED_ON = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault()).format(new java.util.Date());
        data.SS_MODIFIED_ON = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault()).format(new java.util.Date());
        DateFormat formatter = new SimpleDateFormat("dd/MM/yy");
        String keyDate = formatter.format(data.PAY_DATE);
        data.TRN_LIST = data.BILL_PAYID + " " + "(" + keyDate + ")";

        if (data.SQL_STATE != KEY.SQL_DELETE) {

            data = dao.saveBillPayment(data);
        }

        if (data.DTL_LIST != null) {

            data.DTL_LIST = this.SaveBillPaymentDtl(data.DTL_LIST, data.BILL_PAYNO);
        }

        if (data.DTL_LIST_DIST != null) {

            data.DTL_LIST_DIST = this.SaveBillPaymentdist(data.DTL_LIST_DIST, data.BILL_PAYNO);
        } 

        return data;
    }

    // @Transactional
    public List<BillPaymentDtlDto> SaveBillPaymentDtl(List<BillPaymentDtlDto> slInvoicedtl, Long billPayNo) {
        List<BillPaymentDtlDto> resultDtl = new ArrayList<>();
        for (BillPaymentDtlDto dtlList : slInvoicedtl) {
            dtlList.BILL_PAYNO = billPayNo;
            dtlList.SS_CREATOR = auth.getUserNo();
            dtlList.SS_OG_NO = auth.getCompanyNo();
            dtlList.SS_MODIFIER = auth.getUserNo();
            dtlList.COMPANY_NO = auth.getCompanyNo();
            dtlList.SS_CREATED_ON = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault()).format(new java.util.Date());
            dtlList.SS_MODIFIED_ON = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault()).format(new java.util.Date());
            BillPaymentDtlDto invldtl = dao.saveBillPaymentDtl(dtlList);
            if (invldtl.SQL_STATE != KEY.SQL_DELETE) {

                resultDtl.add(invldtl);
            }

        }
        return resultDtl;
    }

    //  @Transactional
    public List<BillPaymentdistDto> SaveBillPaymentdist(List<BillPaymentdistDto> slCollectio, Long billPayNo) {
        List<BillPaymentdistDto> resultDtl = new ArrayList<>();
        for (BillPaymentdistDto dtlList : slCollectio) {
            dtlList.BILL_PAYNO = billPayNo;
            dtlList.SS_CREATOR = auth.getUserNo();
            dtlList.SS_OG_NO = auth.getCompanyNo();
            dtlList.SS_MODIFIER = auth.getUserNo();
            dtlList.COMPANY_NO = auth.getCompanyNo();
            dtlList.SS_CREATED_ON = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault()).format(new java.util.Date());
            dtlList.SS_MODIFIED_ON = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault()).format(new java.util.Date());
            BillPaymentdistDto invldtl = dao.saveBillPaymentdist(dtlList);
            if (invldtl.SQL_STATE != KEY.SQL_DELETE) {

                resultDtl.add(invldtl);
            }

        }
        return resultDtl;
    }

    @Transactional
    public Map savePostVoucher(BillPaymentDto master) {        
        Map result = dao.savePostVoucher(master);
        return result;

    }

    @Transactional
    public boolean delete(Long billPayNo) {
        dao.removeBill(billPayNo);
        return true;
        //BILL_PAYNO
    }
}
