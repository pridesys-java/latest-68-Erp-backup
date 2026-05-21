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
public interface IN1052Dao extends BaseDao {

    Map procDataDelete(InTrndtl dtlTrn);

    void postInsert(InTrndtl dtlTrn);

    Map procGetStockQty(InTrndtl data);
}
