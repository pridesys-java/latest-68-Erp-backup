/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import java.util.Map;

import com.pridesyserp.in.jpa.entity.InGatepassRcv;
import com.pridesyserp.in.jpa.entity.InGatepassRcvdtl;

/**
 * @author Md. Meher Dewan on 7th August 2025
 */

public interface IN1252Dao extends BaseDao {

	String getInGatepassRcvId();

	Map inGatepassRcvPreUpdate(InGatepassRcv gatepassRcv);

	Map inGatepassRcvDtlPreInsert(InGatepassRcv master, InGatepassRcvdtl dtl);

	Map inGatepassRcvDtlPreUpdate(InGatepassRcv master, InGatepassRcvdtl dtl);

	Map inGatepassRcvDtlPreDelete(InGatepassRcv master, InGatepassRcvdtl dtl);
}
