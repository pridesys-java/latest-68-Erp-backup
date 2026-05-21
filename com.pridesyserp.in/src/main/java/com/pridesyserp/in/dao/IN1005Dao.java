/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.jpa.entity.InWorkorder;
import com.pridesyserp.in.jpa.entity.InWorkorderdtl;

import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface IN1005Dao extends BaseDao {

	Map procPostInsertWoDtl(Map<String, Object> request, InWorkorder master, InWorkorderdtl dtl,
			Map<String, Object> dtlMap);

	Map procPostUpdateWoDtl(Map<String, Object> request, InWorkorder master, InWorkorderdtl dtl);

	Map procGetVatTaxVal(InWorkorderdtl master);

	Map procPostInsert(Map<String, Object> data);

	Map procSubmit(Map<String, Object> data);

	public boolean checkIfChildExist(Map<String, Object> data);

	void PreDeleteWoMaster(Long woNo);

	void preDeleteWoDtl(InWorkorder master, InWorkorderdtl dtl);

	Map workorderdtlPreInsert(Map<String, Object> request, Map<String, Object> data);

	Map workorderdtlPreUpdate(Map<String, Object> request, Map<String, Object> data);
}
