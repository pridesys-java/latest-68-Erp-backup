package com.pridesyserp.in.dao;

import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import java.util.Map;

/**
 *
 * @author rajuanul
 */
public interface IN1286Dao extends BaseDao{

    Map procDataDelete(InTrndtl dtlTrn);

    public Map procItemSrlRangeStock(InTrndtl data);

    Map procgetTrnNoValidation(InTrn master);

    InTrndtl procGetStockQty(InTrndtl master);

    Map procGetBatchInfo(InTrn master);

    Map procUpdateGatePassFlag(Map<String, Object> data);

    public void procReqSettlement(Map<String, Object> data);
}
