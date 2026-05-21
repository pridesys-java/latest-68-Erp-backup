/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.gr.dao.orcl;

import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Repository;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.gr.dao.GR1358Dao;
import com.pridesyserp.gr.jpa.entity.GrBooking;
import lombok.RequiredArgsConstructor;

/**
 * @author Md. Meher Dewan on 23th April 2026
 */

@Repository
@RequiredArgsConstructor
public class GR1358DaoOrcl implements GR1358Dao {

	private final SpRepo spRepo;

	@Override
	public Map gr1358BookingPreInsert(GrBooking data) {
		Map<String, Object> param = new HashMap();
		param.put("P_REF_BOOKING_NO", data.REF_BOOKING_NO);
		param.put("P_DEL_COMPANY_NO", data.DEL_COMPANY_NO);
		param.put("P_AGREED_DEL_DATE", data.AGREED_DEL_DATE);
		param.put("P_BOOK_DATE", data.BOOK_DATE);

		Map result = spRepo.callProcedure("PG_GR1358_BOOKING_PRE_INSERT", param);
		return result;
	}

}
