/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface IN1088Dao extends BaseDao {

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

    Map procPostInsertTrnDtl(InTrndtl master);

    Map procPostInsertItemSrl(InItemsrl master);

    Map procPostUpdateItemSrl(InItemsrl master);

    Map procPostUpdateTrnDtl(InTrndtl master);
    
    boolean delete(Long id);
    boolean deleteSrl(Long id);

}
