/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao;

import java.util.Map;

import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;

public interface IN1104Dao extends BaseDao {

	Map<String, Object> in1104TrnPreInsert(InTrn master);

	Map<String, Object> in1104TrnPreUpdate(InTrn master);

	Map<String, Object> in1104TrndtlPreInsert(InTrn master, InTrndtl dtlTrn);

	Map<String, Object> in1104TrndtlPreUpdate(InTrn master, InTrndtl dtlTrn);

	void in1104TrndtlPreDelete(InTrn master, InTrndtl dtlTrn);

	void in1104ItemsrlPreInsert(InItemsrl srlDtl);

	void in1104ItemsrlPreUpdate(InTrn master, InTrndtl trnDtl, InItemsrl srlDtl);

	void in1104ItemsrlPreDelete(InTrn master, InTrndtl trnDtl, InItemsrl srlDtl);

}