package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.in.dao.IN1314Dao;
import com.pridesyserp.in.jpa.entity.InTrnQc;
import lombok.RequiredArgsConstructor;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan
 */

@Repository
@RequiredArgsConstructor
public class IN1314DaoOrcl implements IN1314Dao {

	private final SpRepo spRepo;

	@Override
	public String getIdfor1314(InTrnQc master) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_TRN_DATE", master.TRN_DATE);
		
		String id = spRepo.callFunctionString ("FG_IN1314_TRN_ID", param);
		return id;
	}

}
