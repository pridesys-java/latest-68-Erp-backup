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
public interface IN1111Dao extends BaseDao {

	Map procDataDelete(InTrndtl dtlTrn);

	Map procPreDataDelete(InTrndtl dtlTrn);

	Map procItemSrlRangeStock(InTrndtl data);

	Map procgetTrnNoValidation(InTrn master);

	Map procGetStockQty(InTrndtl master);

	void inTrnPreInsert(Map<String, Object> request);

	void inTrnPreDelete(InTrn master);

	void inTrndtlPreInsert(InTrn master, Map<String, Object> data);

	void inTrndtlPreUpdate(InTrn master, Map<String, Object> dtlData);

	void inTrndtlPreDelete(InTrn master, Map<String, Object> dtlData);

	void inItemSrlPreDelete(Map<String, Object> dtlData, Map<String, Object> srlData);

	void inLocationPreDelete(Map<String, Object> dtlData, Map<String, Object> locData);

}
