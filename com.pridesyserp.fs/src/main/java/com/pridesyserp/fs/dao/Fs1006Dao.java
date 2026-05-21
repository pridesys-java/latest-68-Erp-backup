package com.pridesyserp.fs.dao;

import java.util.Map;

import com.pridesyserp.fs.jpa.entity.InTrn;
import com.pridesyserp.fs.jpa.entity.InTrndtl;

/**
 * @creator Md. Meher Dewan
 */

public interface Fs1006Dao extends BaseDao {
	String getTrnId(InTrn master);

	void fs1006TrndtlPreUpdate(InTrn master, InTrndtl dtl, Map<String, Object> dtlData);

	void fs1006TrndtlPreDelete(InTrn master, InTrndtl dtl, Map<String, Object> dtlData);

	void fs1006TrndtlPostInsert(InTrn master, InTrndtl dtl);
}
