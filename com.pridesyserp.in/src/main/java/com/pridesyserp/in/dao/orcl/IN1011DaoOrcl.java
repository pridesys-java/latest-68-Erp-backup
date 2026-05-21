package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1011Dao;
import com.pridesyserp.in.jpa.entity.InTrn;
import lombok.RequiredArgsConstructor;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan
 */

@Repository
@RequiredArgsConstructor
public class IN1011DaoOrcl implements IN1011Dao {

	private final SpRepo spRepo;
	private final AuthService auth;

	@Override
	public String getTrnId(InTrn master) {
		Map<String, Object> param = new HashMap<>();

		param.put("P_TRNTYPE_NO", master.TRNTYPE_NO);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_TRN_ID", master.TRN_ID);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		String id = spRepo.callFunctionString("FG_IN1011_TRN_ID_GEN", param);

		return id;
	}

}
