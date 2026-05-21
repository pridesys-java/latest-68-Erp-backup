/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.jpa.entity.AcInTrn;
import com.pridesyserp.ac.jpa.entity.AcInTrndtl;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface AC1125Dao extends BaseDao {

    Map procDataDelete(AcInTrndtl dtlTrn);

    public Map procItemSrlRangeStock(AcInTrndtl data);

    Map procgetTrnNoValidation(AcInTrn master);

    AcInTrndtl procGetStockQty(AcInTrndtl master);

    Map procGetBatchInfo(AcInTrn master);

    Map procUpdateGatePassFlag(Map<String, Object> data);

    public void procReqSettlement(Map<String, Object> data);

    public Map procDfaultLocQtySave(Long TRN_NO);

}
