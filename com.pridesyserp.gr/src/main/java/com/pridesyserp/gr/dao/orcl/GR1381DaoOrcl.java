/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.gr.dao.orcl;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.gr.dao.GR1381Dao;
import com.pridesyserp.gr.jpa.entity.GrSupinquiryitem;
import com.pridesyserp.gr.jpa.entity.GrSupinquiryorder;

import lombok.RequiredArgsConstructor;

/**
 * @author Md. Meher Dewan on 1st April 2026
 */

@Repository
@RequiredArgsConstructor
public class GR1381DaoOrcl implements GR1381Dao {

	private final SpRepo spRepo;

	@Override
	public void suppInqueryAccDelete(GrSupinquiryitem itemDtl) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_SUPINQUIRYITEM_NO", itemDtl.SUPINQUIRYITEM_NO);
		param.put("P_ORDERFAB_NO", itemDtl.ORDERFAB_NO);

		spRepo.callProcedure("PS_GR1381_SUPINQUIRYFABDTL_DELETE", param);
	}

	@Override
	public void suppInqueryOrderPreDelete(GrSupinquiryorder orderDtl) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_SUPINQUIRYORDER_NO", orderDtl.SUPINQUIRYORDER_NO);

		spRepo.callProcedure("PS_GR1381_SUPINQUIRYORDER_PRE_DELETE", param);
	}

}
