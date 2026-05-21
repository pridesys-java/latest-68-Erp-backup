/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import com.pridesyserp.in.jpa.entity.InTrndtl;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface IN1225Dao extends BaseDao {

    Map procDataDelete(InTrndtl dtlTrn);

    public Map procItemSrlRangeStock(InTrndtl data);

    InTrndtl procGetStockQty(InTrndtl master);
    
    Map procTranser(InTrndtl data);

}
