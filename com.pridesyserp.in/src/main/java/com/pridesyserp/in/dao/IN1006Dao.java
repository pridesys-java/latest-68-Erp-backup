/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface IN1006Dao extends BaseDao {

//	Map procPostInsertMaster(InTrn master, Map<String, Object> request);
	
//	Map procPostInsertDtl(InTrndtl master,Map<String, Object> request);

    Map procGetStockQty(InTrndtl master);
    
    //    InTrn saveTrn(InTrn data);

    InItemsrl saveItemsrl(InItemsrl data);

    InTrndtl getUnitPrice(InTrndtl data);

	Long checkItemStockBalace(InTrn master, InTrndtl trnDtl);

}
