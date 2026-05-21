/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.mk.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.mk.dao.Mk1001Dao;
import com.pridesyserp.mk.jpa.entity.MkOrgFollowupSch;

import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan on 18 November 2025
 */

@RequiredArgsConstructor
@Repository
public class Mk1001DaoOrcl implements Mk1001Dao {

	private final SpRepo spRepo;

	@Override
	public void followupSchPreInsert(Map<String, Object> request, MkOrgFollowupSch master) {
		Map<String, Object> param = new HashMap();
		param.put("P_TYPE_NO", request.get("TYPE_NO"));
		param.put("P_ORG_NO", master.ORG_NO);
		param.put("P_PROJ_NO", master.PROJ_NO);
		param.put("P_ORG_FOLLOWUP_SCH_NO", master.ORG_FOLLOWUP_SCH_NO);
		param.put("P_ORG_FOLLOWUP_ACTIONS_NO", master.ORG_FOLLOWUP_ACTIONS_NO);
		param.put("P_ACTION_DETAIL_MSG", master.ACTION_DETAIL_MSG);
		param.put("P_ACTION_EMP_NO", master.ACTION_EMP_NO);
		param.put("P_ACTION_DATE", master.ACTION_DATE);
		param.put("P_GOAL_ACHIEVE", master.GOAL_ACHIEVE);
		param.put("P_FOLLOWUP_EMP_NO", master.FOLLOWUP_EMP_NO);

		spRepo.callProcedure("PG_MK1001_FOLLOWUP_SCH_PRE_INSERT", param);
	}

	@Override
	public void followupSchPreUpdate(Map<String, Object> request, MkOrgFollowupSch master) {
		Map<String, Object> param = new HashMap();
		param.put("P_TYPE_NO", request.get("TYPE_NO"));
		param.put("P_ORG_NO", master.ORG_NO);
		param.put("P_PROJ_NO", master.PROJ_NO);
		param.put("P_ORG_FOLLOWUP_SCH_NO", master.ORG_FOLLOWUP_SCH_NO);
		param.put("P_ORG_FOLLOWUP_ACTIONS_NO", master.ORG_FOLLOWUP_ACTIONS_NO);
		param.put("P_ACTION_DETAIL_MSG", master.ACTION_DETAIL_MSG);
		param.put("P_ACTION_EMP_NO", master.ACTION_EMP_NO);
		param.put("P_FOLLOWUP_EMP_NO", master.FOLLOWUP_EMP_NO);

		spRepo.callProcedure("PG_MK1001_FOLLOWUP_SCH_PRE_UPDATE", param);
	}

}
