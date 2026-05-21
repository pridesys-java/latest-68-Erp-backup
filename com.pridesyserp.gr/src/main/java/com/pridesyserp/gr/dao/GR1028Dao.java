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
public interface GR1028Dao extends BaseDao {

    BillPaymentDto saveBillPayment(BillPaymentDto billPayment);

    BillPaymentDtlDto saveBillPaymentDtl(BillPaymentDtlDto billPaymentDtl);

    BillPaymentdistDto saveBillPaymentdist(BillPaymentdistDto billPaymeniDist);

    Boolean removeBill(Long billPayNo);

    Map savePostVoucher(BillPaymentDto master);
    
    Map saveVoucher(BillPaymentDto master) ;

}
