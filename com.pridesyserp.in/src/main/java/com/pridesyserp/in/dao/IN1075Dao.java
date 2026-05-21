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
public interface IN1075Dao extends BaseDao {

    Map procGetStockQty(InTrndtl data);

    InTrndtl procGetStockQty1(InTrndtl data);

    Map procItemSrlRangeStock(InTrndtl data);

    Map procDataDelete(InTrndtl dtlTrn);
    
    Map procPostInsert(InTrndtl master);

}
