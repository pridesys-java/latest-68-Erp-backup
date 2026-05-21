/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.dao;

import com.pridesyserp.sl.dto.SL1014Dto;
import com.pridesyserp.sl.dto.SlCollectionDto;
import com.pridesyserp.sl.dto.SlInvoicedtlDto;
import com.pridesyserp.sl.jpa.entity.SlCollection;
import com.pridesyserp.sl.jpa.entity.SlInvoice;
import com.pridesyserp.sl.jpa.entity.SlInvoicedtl;

import java.util.Map;


/**
 *
 * @author LENOVO
 */
public interface SL1014Dao extends BaseDao {

    SL1014Dto saveSlInvoice(SL1014Dto slInvoice);

    SlInvoicedtlDto saveSlInvoicedtl(SlInvoicedtlDto invDtl);

    SlCollectionDto saveCollection(SlCollectionDto slCollection);

    Map deleteVoucher(SlInvoice data);

    Map saveGlPost(SlInvoice slInvoice);
    
    Map savePost(SlInvoice slInvoice);
    
    String glChkVoucher(SlInvoice data);

    Map invoicePreInsert(SlInvoice master);
    
    Map invoicePostInsert(SlInvoice master);

    Map invoicePreUpdate(SlInvoice master);

    Map invoicePreDelete(SlInvoice master);

    Map invoicedtlPreInsert(SlInvoice master, SlInvoicedtl dtl);

    Map invoicedtlPreUpdate(SlInvoice master, SlInvoicedtl dtl);

    Map invoicedtlPreDelete(SlInvoice master, SlInvoicedtl dtl);

    Map slCollectionPreInsert(Map<String, Object> param);

    Map slCollectionPreUpdate(Map<String, Object> param);

    Map slCollectionPostInsert(Map<String, Object> param);

    Map slCollectionPostUpdate(Map<String, Object> param);

    Map slCollectionPreDelete(Map<String, Object> param);


}
