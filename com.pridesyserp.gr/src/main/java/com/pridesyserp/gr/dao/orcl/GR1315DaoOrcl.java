/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.gr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.gr.dao.GR1315Dao;
import com.pridesyserp.gr.jpa.entity.GrPi;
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
public class GR1315DaoOrcl implements GR1315Dao {

	@Autowired
	SpRepo spRepo;

	@Override
	public String getEntryNo(GrPi data) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_ENTRY_DATE", data.ENTRY_DATE);

		String entryNo = spRepo.callFunctionString("FG_GR_COMM_PI_ENTRY_NO", param);
		return entryNo;
	}

}
