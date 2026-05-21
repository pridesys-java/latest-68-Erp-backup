/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import java.util.Map;

import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;

public interface IN1291Dao extends BaseDao {
	Map<String, Object> procGetStockQty(Map<String, Object> master);

	InTrn inTrnPreInsert(Map<String, Object> request, InTrn master);

	InTrn inTrnPreUpdate(Map<String, Object> request, InTrn master);

	InTrndtl inTrndtlPreInsert(InTrn master, Map<String, Object> data, InTrndtl dtl);

	InTrndtl inTrndtlPreUpdate(InTrn master, Map<String, Object> data, InTrndtl dtl);

	InTrndtl inTrndtlPreDelete(InTrn master, Map<String, Object> data, InTrndtl dtl);
}
