/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.gr.dao.orcl;

import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Repository;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.gr.dao.GR1306Dao;
import lombok.RequiredArgsConstructor;

/**
 * @author Md. Meher Dewan on 13th April 2026
 */

@Repository
@RequiredArgsConstructor
public class GR1306DaoOrcl implements GR1306Dao {

	private final SpRepo spRepo;

	@Override
	public void gr1306RcvRateUpdate(Map<String, Object> data) {
		Map<String, Object> param = new HashMap();
		param.put("P_BOOKINGFAB_NO", data.get("BOOKINGFAB_NO"));

		Map result = spRepo.callProcedure("PS_GR1306_RCV_RATE_UPDATE", param);

	}
}
