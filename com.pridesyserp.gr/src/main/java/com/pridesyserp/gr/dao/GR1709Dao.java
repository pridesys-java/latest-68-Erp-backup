/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.dao;

import com.pridesyserp.gr.dto.BillPaymentDto;
import com.pridesyserp.gr.dto.BillPaymentDtlDto;
import com.pridesyserp.gr.dto.BillPaymentdistDto;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface GR1709Dao extends BaseDao {

    public int one_colorMultiplePart(Map<String, Object> params);

    public int setPlanHaltGrantDtlMethod(Map<String, Object> params);

    public int setPlanHaltRevokeDtlMethod(Map<String, Object> params);

    public int learningCurveSmvInsert(Map<String, Object> params);

    public int learningCurveSmvUpdate(Map<String, Object> params);

    public int learningCurveSmvDelete(Map<String, Object> params);

//    BillPaymentDtlDto saveBillPaymentDtl(BillPaymentDtlDto billPaymentDtl);
//
//    BillPaymentdistDto saveBillPaymentdist(BillPaymentdistDto billPaymeniDist);
//
//    Boolean removeBill(Long billPayNo);
//
//    Map savePostVoucher(BillPaymentDto master);
//    
//    Map saveVoucher(BillPaymentDto master) ;

}
