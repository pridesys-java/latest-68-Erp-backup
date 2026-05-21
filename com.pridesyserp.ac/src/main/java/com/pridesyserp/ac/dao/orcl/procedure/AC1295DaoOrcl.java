package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1295Dao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;

import java.sql.Date;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Md. Meher Dewan
 */

@Repository
public class AC1295DaoOrcl implements AC1295Dao {

	SpRepo spRepo;
	AuthService authService;

	@Autowired
	public AC1295DaoOrcl(SpRepo spRepo, AuthService authService) {
		super();
		this.spRepo = spRepo;
		this.authService = authService;
	}

	@Override
	public String generateEftScheduleId(Date eftScheduleDate) {
		Map<String, Object> map = new HashMap<String, Object>();

		map.put("P_PK_NO", null);
		map.put("P_SUBMENU_ID", "AC_1295");
		map.put("P_SYSDATE", eftScheduleDate);
		map.put("P_PREFIX_CHAR", null);
		map.put("G_COMPANY_NO", authService.getCompanyNo());
		map.put("G_USER_NO", authService.getUserNo());

		String result = spRepo.callFunctionString("FG_AC_COMM_GEN_ID", map);
		return result;
	}

}
