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
public interface IN1029Dao extends BaseDao {

	Map procDataDelete(InTrndtl dtlTrn);

	InTrndtl getUnitPrice(InTrndtl data);

	Map processLocSrlDat0Delete(InLocation master);

	void procfabSrl3DataDelete(InItemsrl master);

	void procfabSrl2DataDelete(InItemsrl master);

	void procfabSrl2DataDelete_11(InItemsrl master);

	void procFabSrl3DataDelete(InItemsrl master);

	public Map procItemSrlRangeStock(InTrndtl data);

	Map procgetTrnNoValidation(InTrn master);

	Map<String, Object> procGetStockQty(Map<String, Object> master);

	Map procFabSrl3DataDeleteChk(InItemsrl master);

	Map procfabSrl2DataDelete2(InItemsrl master);

	String getInTrnId(InTrn master);

	void in1029LocationPreDelete(InTrn master, InTrndtl dtlTrn, InLocation dtlLoc);

	void in1029LocationPreUpdate(InTrn master, InTrndtl dtlTrn, InLocation dtlLoc);

	Map in1029TurnPreInsert(InTrn master, Map<String, Object> request);

	Map in1029TurnPreUpdate(InTrn master, Map<String, Object> request);

	Map in1029TurndtlPreUpdate(InTrn master, InTrndtl dtlTrn, Map<String, Object> request);

	Map in1029TurndtlPreInsert(InTrn master, InTrndtl dtlTrn, Map<String, Object> request);

	void in1029InCommItemSrlPreDelete(InTrn master, Map<String, Object> data, InItemsrl dtlSrl, InTrndtl dtlTrn);

	void in1029InCommItemSrlPreUpdate(InTrn master, Map<String, Object> data, InItemsrl dtlSrl, InTrndtl dtlTrn);
}
