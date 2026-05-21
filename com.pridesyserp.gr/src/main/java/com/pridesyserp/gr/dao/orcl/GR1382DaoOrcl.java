/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.gr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.gr.dao.GR1315Dao;
import com.pridesyserp.gr.dao.GR1382Dao;
import com.pridesyserp.gr.jpa.entity.GrPi;
import com.pridesyserp.gr.jpa.entity.GrSupinquiryitem;
import com.pridesyserp.gr.jpa.entity.GrSupinquiryorder;

import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan on 1st April 2026
 */

@Repository
@RequiredArgsConstructor
public class GR1382DaoOrcl implements GR1382Dao {

	private final SpRepo spRepo;

	@Override
	public void suppInqueryAccDelete(GrSupinquiryitem itemDtl) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_SUPINQUIRYITEM_NO", itemDtl.SUPINQUIRYITEM_NO);
		param.put("P_ORDERACC_NO", itemDtl.ORDERACC_NO);

		spRepo.callProcedure("PS_GR1382_SUPINQUIRYACCDTL_DELETE", param);
	}
	
	@Override
	public void suppInqueryOrderPreDelete(GrSupinquiryorder orderDtl) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_SUPINQUIRYORDER_NO", orderDtl.SUPINQUIRYORDER_NO);

		spRepo.callProcedure("PS_GR1382_SUPINQUIRYORDER_PRE_DELETE", param);
	}
}
