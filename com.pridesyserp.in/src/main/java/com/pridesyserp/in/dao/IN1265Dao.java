package com.pridesyserp.in.dao;

import com.pridesyserp.in.jpa.entity.InTrnIsu;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import java.util.Map;

/**
 * @author Md. Meher Dewan on 17th Feb 2025
 */

public interface IN1265Dao extends BaseDao {
	Map issueDtlPostInsert(InTrnIsu master, InTrndtl dtl);

	Map rcvDtlPostInsert(InTrnIsu master, InTrndtl dtl);
	String generateIn1265TrnId(InTrnIsu master);
}
