/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.gr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.gr.dao.GR1123Dao;
import com.pridesyserp.gr.jpa.entity.GrBuyerstyle;
import lombok.RequiredArgsConstructor;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan on 30th April 2026
 */

@Repository
@RequiredArgsConstructor
public class GR1123DaoOrcl implements GR1123Dao {

	@Autowired
	SpRepo spRepo;

	@Override
	public Map gr1123BuyerstylePreInsert(GrBuyerstyle dtl) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_BUYER_NO", dtl.BUYER_NO);
		param.put("P_BUYERSTYLE_ID", dtl.BUYERSTYLE_ID);

		Map result = spRepo.callProcedure("PG_GR1123_BUYERSTYLE_PRE_INSERT", param);
		return result;
	}

}
