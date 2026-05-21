/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.gr.dao.orcl;

import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Repository;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.gr.dao.GR1333Dao;
import com.pridesyserp.gr.jpa.entity.GrTnatemplate;
import lombok.RequiredArgsConstructor;

/**
 * @author Md. Meher Dewan on 12th May 2026
 */

@Repository
@RequiredArgsConstructor
public class GR1333DaoOrcl implements GR1333Dao {

	private final SpRepo spRepo;

	@Override
	public void gr1333TnaTemplatePreInsert(GrTnatemplate data) {
		Map<String, Object> param = new HashMap();
		param.put("P_TNATEMPLATE_ID", data.TNATEMPLATE_ID);

		spRepo.callProcedure("PG_GR1333_TNATEMPLATE_PRE_INSERT", param);
	}

	@Override
	public String getTnaTemplateId() {
		Map<String, Object> param = new HashMap<>();

		String result = spRepo.callFunctionString("FG_GR1333_TEMPLATE_ID", param);
		return result;
	}

}
