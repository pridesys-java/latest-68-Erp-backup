/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface IN1028Dao extends BaseDao {

    Map procDataDelete(InTrndtl dtlTrn);

    public Map procItemSrlRangeStock(InTrndtl data);

    Map procgetTrnNoValidation(InTrn master);

    Map<String, Object> procGetStockQty(Map<String, Object> master);

    Map procGetBatchInfo(InTrn master);

    Map procUpdateGatePassFlag(Map<String, Object> data);

    public void procReqSettlement(Map<String, Object> data);

    public Map procDfaultLocQtySave(Long TRN_NO);

	Map in1028TrndtlPreInsert(InTrn master, InTrndtl dtl, Map<String, Object> data);

	Map in1028TrndtlPreUpdate(InTrn master, InTrndtl dtl, Map<String, Object> dtlData);

	void in1028TrndtlPreDelete(InTrn master, InTrndtl dtl);

}
