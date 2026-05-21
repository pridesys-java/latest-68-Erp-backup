/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1100Dao;
import com.pridesyserp.hr.jpa.entity.HrOtemp;
import com.pridesyserp.hr.jpa.entity.HrOtreq;
import com.pridesyserp.hr.jpa.entity.HrOtreqdtl;
import com.pridesyserp.hr.jpa.entity.HrZone;
import com.pridesyserp.hr.jpa.repo.HrOtempRepo;
import com.pridesyserp.hr.jpa.repo.HrOtreqRepo;
import com.pridesyserp.hr.jpa.repo.HrOtreqdtlRepo;
import com.pridesyserp.hr.jpa.repo.HrZoneRepo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1100 Over Time requisition
 */
@Service
public class HR1100Service {

	@Autowired
	AuthService auth;
	@Autowired
	HrOtreqRepo masterRepo;

	@Autowired
	HrOtreqdtlRepo dtlRepo;
	@Autowired
	HrOtempRepo dtlRepoHrOtemp;

	@Autowired
	HrZoneRepo zoneRepo;

	@Autowired
	ModelService modelService;

	@Autowired
	HR1100Dao dao;

	// 1
	@Transactional
	public HrOtreq saveOtReq(HrOtreq master) {

		master.REQ_STAT = "W";
		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {

			master.STATUS_NO = 0L;
		}
		modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
		master.NEXT_STATUS_NO = dao.getNextStatusNo(master);

		master.REQ_ID = dao.getOtReqId(master);
		master = modelService.save(masterRepo, master);

		if (master.DTL_LIST != null) {
			master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);

			for (HrOtreqdtl dtl : master.DTL_LIST) {
				if (dtl.DTL_LIST != null) {

					for (HrOtemp dtl01 : dtl.DTL_LIST) {
						if (dtl01.SQL_STATE == Model.SQL_STATE_DELETE) {
							dtlRepoHrOtemp.deleteById(dtl01.pickNo());
						} else {
							modelService.saveDtls(dtlRepoHrOtemp, dtl01, dtl.DTL_LIST);
						}

					}

				}

			}

		}

		return master;
	}

	@Transactional
	public boolean deleteOtReq(Long reqNo) {
		dtlRepoHrOtemp.delete(reqNo);
		dtlRepo.delete(reqNo);
		masterRepo.deleteById(reqNo);
		return true;
		// REQ_NO
		// REQDTL_NO
	}

	@Transactional
	public boolean deleteOtReqDtl(Long reqDtlNo) {
		dtlRepoHrOtemp.deleteDtl(reqDtlNo);
		dtlRepo.deleteById(reqDtlNo);

		return true;

		// REQDTL_NO
	}

	@Transactional
	public HrOtreqdtl saveOtReqDTL(HrOtreqdtl master) {

		modelService.bindAccessInfoWithNoWhenInsert(master);
		master = modelService.save(dtlRepo, master);

		if (master.DTL_LIST != null) {
			master.DTL_LIST = modelService.saveDtls(dtlRepoHrOtemp, master, master.DTL_LIST);
		}

		return master;
	}

	@Transactional
	public List<HrOtemp> saveOtEmp(List<HrOtemp> masterList) {

		return modelService.saveDtls(dtlRepoHrOtemp, masterList);
	}
//2

	@Transactional
	public List<HrZone> saveZone(List<HrZone> masterList) {

		return modelService.saveDtlsWithId(zoneRepo, masterList);
	}

	@Transactional
	public List<HrOtreq> processOtEmp(List<HrOtreq> masterList) {

		for (HrOtreq hrotReq : masterList) {
//           
			hrotReq = dao.processOtEmp(hrotReq);

		}

		return masterList;

	}

	// 02
	@Transactional
	public List<HrOtemp> saveAddAllEmployee(List<HrOtemp> masterList) {

		for (HrOtemp hrOtemp : masterList) {

			hrOtemp = dao.saveAddAllEmployee(hrOtemp);

		}

		return masterList;

	}

	// 01
	@Transactional
	public List<HrOtemp> saveAddAllEmp(List<HrOtemp> masterList) {

		for (HrOtemp hrOtemp : masterList) {
//           
			hrOtemp = dao.saveAddAllEmp(hrOtemp);

		}

		return masterList;

	}

}
