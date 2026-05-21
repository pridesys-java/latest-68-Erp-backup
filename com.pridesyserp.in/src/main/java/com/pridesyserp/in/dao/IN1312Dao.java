package com.pridesyserp.in.dao;


import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import java.util.Map;

/**
 *
 * @author rajuanul
 */
public interface IN1312Dao extends BaseDao {

    Map procDataDelete(InTrndtl dtlTrn);

    InTrndtl getUnitPrice(InTrndtl data);

    Map processLocSrlDat0Delete(InLocation master);

    void procfabSrl3DataDelete(InItemsrl master);

    void procfabSrl2DataDelete(InItemsrl master);

    void procfabSrl2DataDelete_11(InItemsrl master);

    void procFabSrl3DataDelete(InItemsrl master);

    public Map procItemSrlRangeStock(InTrndtl data);

    Map procgetTrnNoValidation(InTrn master);

    InTrndtl procGetStockQty(InTrndtl master);

    Map procFabSrl3DataDeleteChk(InItemsrl master);

    Map procfabSrl2DataDelete2(InItemsrl master);

    Map processDefaultLocQtySave(Map<String, Object> data);

}
