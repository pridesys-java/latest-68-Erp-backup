/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.gr.dao.orcl;

import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Repository;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.gr.dao.GR1359Dao;
import com.pridesyserp.gr.jpa.entity.GrBookingitem;

import lombok.RequiredArgsConstructor;

/**
 * @author Md. Meher Dewan on 13th April 2026
 */

@Repository
@RequiredArgsConstructor
public class GR1359DaoOrcl implements GR1359Dao {

	private final SpRepo spRepo;

	@Override
	public void gr1359RcvRateUpdate(Map<String, Object> data) {
		Map<String, Object> param = new HashMap();
		param.put("P_BOOKINGACC_NO", data.get("BOOKINGACC_NO"));

		Map result = spRepo.callProcedure("PS_GR1359_RCV_RATE_UPDATE", param);

	}

	@Override
	public void gr1359BookingAccdtlDelete(GrBookingitem dtl) {
		Map<String, Object> param = new HashMap();
		param.put("P_BOOKINGITEM_NO", dtl.BOOKINGITEM_NO);
		param.put("P_ORDERACC_NO", dtl.ORDERACC_NO);

		spRepo.callProcedure("PS_GR1359_BOOKINGACCDTL_DELETE", param);
	}

}
