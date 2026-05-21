/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1153Dao;
import com.pridesyserp.hr.jpa.entity.HrAttnReq;
import com.pridesyserp.hr.jpa.entity.HrAttnReqMst;
import com.pridesyserp.hr.jpa.repo.HrAttnReqMstRepo;
import com.pridesyserp.hr.jpa.repo.HrAttnReqRepo;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author LENOVO
 */

@Service
public class HR1153Service {

	@Autowired
	AuthService auth;

	@Autowired
	HrAttnReqMstRepo masterRepo;

	@Autowired
	HrAttnReqRepo dtlRepo;

	@Autowired
	ModelService modelService;

	@Autowired
	HR1153Dao dao;

	@Autowired
	private KeyDao keyDao;

	@Autowired
	SpRepo spRepo;

	public HrAttnReqMst saveAttnReqMst(HrAttnReqMst master) {

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			Long compnayNo = auth.getCompanyNo();
			Long userNo = auth.getUserNo();

			Map param = new HashMap<>();
			param.put("P_REQ_MST_NO", master.ATTN_REQMST_NO);
			param.put("P_REQ_DATE", master.REQ_DATE);
			param.put("G_USER", userNo);
			param.put("G_COMAPNY_NO", compnayNo);

			String id = spRepo.callFunctionString("FG_HR1153_REQID_GEN", param);
			master.ATTN_REQMST_ID = id;

			master.SERVICE_TYPE_NO = 5032000007L;
			master.STATUS_NO = 0L;

			master = modelService.save(masterRepo, master);
		}

		if (master.DTL_LIST != null) {

			for (HrAttnReq dtl : master.DTL_LIST) {
				dtl.ATTN_REQMST_NO = master.ATTN_REQMST_NO;

				if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
					dtl.ATTN_REQ_ID = keyDao.getId(master.pickTableName(), "ATTN_REQ_ID", dtl.pickNo(), dtl.REQ_DATE,
							"REQ-", null);
					dtl.SERVICE_TYPE_NO = 5032000007L;
					dtl.STATUS_NO = 0L;
					modelService.bindAccessInfoWithNoWhenInsert(dtl);
					dtl = modelService.save(dtlRepo, dtl);
				}

				if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
					dtl = modelService.save(dtlRepo, dtl);
				}

				if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
					dtlRepo.deleteById(dtl.pickNo());
				}

			}

		}

		if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			master = modelService.save(masterRepo, master);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return master;
	}

	@Transactional
	public boolean delete(Long mstNo) {
		dtlRepo.delete(mstNo);
		masterRepo.deleteById(mstNo);
		// ATTN_REQMST_NO
		return true;
	}

	@Transactional
	public Map processPopulateAttnReq(HrAttnReq data) {
		Map result = dao.processPopulateAttnReq(data);
		return result;
	}

}
