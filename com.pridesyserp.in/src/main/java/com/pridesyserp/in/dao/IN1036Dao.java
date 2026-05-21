/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import com.pridesyserp.in.jpa.entity.InPurconacc;
import com.pridesyserp.in.jpa.entity.InPurcontract;
import com.pridesyserp.in.jpa.entity.InPurcontractdtl;

import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface IN1036Dao extends BaseDao {
	Map saveSuppOffUpdatet(InPurcontract master);

	Map saveProcessApprove(InPurcontract master);

	Map savePostVoucher(InPurcontract master);

	Map getSupOffItem(InPurcontract master);

	void procPurContactAcc(InPurconacc master);

	void purcontractdtlPostInsert(InPurcontractdtl map);
}
