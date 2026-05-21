/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1163Dao;
import com.pridesyserp.hr.jpa.entity.HrPolProcessHis;
import com.pridesyserp.hr.jpa.entity.HrPolemp;
import com.pridesyserp.hr.jpa.entity.HrPolempMaster;
import com.pridesyserp.hr.jpa.repo.HrPolProcessHisRepo;
import com.pridesyserp.hr.jpa.repo.HrPolempDurationpolRepo;
import com.pridesyserp.hr.jpa.repo.HrPolempMasterRepo;
import com.pridesyserp.hr.jpa.repo.HrPolempRepo;

import lombok.RequiredArgsConstructor;

import java.sql.Date;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
@RequiredArgsConstructor
public class HR1163Service {

	private final HrPolempMasterRepo masterRepo;

	private final HrPolempDurationpolRepo dtlRepo;

	private final HrPolempRepo dtlPolEmpRepo;

	private final ModelService modelService;

	private final HR1163Dao dao;

	private final HrPolProcessHisRepo hrPolProcessHisRepo;

	@Transactional
	public HrPolempMaster savePolempMaster(HrPolempMaster master) {

		if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			master = modelService.save(masterRepo, master);
		}
		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);
		}
		if (master.DTL_LIST != null) {
			master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);
		}

		if (master.DTL_LIST_POL_EMP != null) {
			master.DTL_LIST_POL_EMP = modelService.saveDtls(dtlPolEmpRepo, master, master.DTL_LIST_POL_EMP);
//            for (HrPolemp dtl : master.DTL_LIST_POL_EMP) {
//
//                if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
//                    dtlPolEmpRepo.deleteById(dtl.pickNo());
//                } else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
//                    dtlPolEmpRepo.updateDescr(dtl.POLEMP_NO, dtl.DESCR);
//                }
//
//            }
		}
		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return master;
	}

	@Transactional
	public boolean delete(Long mstNo) {
		dtlRepo.delete(mstNo);
		dtlPolEmpRepo.delete(mstNo);
		masterRepo.deleteById(mstNo);
		// MASTER_POL_NO
		return true;
	}
//
//    @Transactional
//    public Map processGetEmp(HrPolempMaster data) {
//        Map result = dao.processGetEmp(data);
//        return result;
//    }

	@Transactional
	public Map processAutoRoster(Long polEmpMasterNo, Date stDate, Date endDate, Long alertOption) {
		Map result = dao.processAutoRoster(polEmpMasterNo, stDate, endDate, alertOption);
		String x = (String) result.get("P_OUT_MSG");
		System.out.println(x);
		return result;
	}

	public List<HrPolempMaster> processSaveEmp(List<HrPolempMaster> masterList) {

		for (HrPolempMaster data : masterList) {

			Map result = dao.processSaveEmp(data);

			data.OUT_MSG = ParserUtils.getString(result, "P_OUT_MSG");

		}
		return masterList;
	}

	public AppResponse removeAutoRosterHistory(List<HrPolProcessHis> dataList) {

		if (dataList.size() > 0) {
			AppResponse.build(HttpStatus.OK).body("Request data null found");
		}

		for (HrPolProcessHis data : dataList) {
			if (data.SQL_STATE != Model.SQL_STATE_DELETE) {
				AppResponse.build(HttpStatus.OK).body("Must Sql_State=3 only");
			}

			try {
				hrPolProcessHisRepo.deleteById(data.pickNo());
			} catch (Exception e) {
				return AppResponse.build(HttpStatus.OK).body("Cann't delete " + data.pickNo() + " " + e.getMessage());
			}

		}

		return AppResponse.build(HttpStatus.OK).body("Deleted");
	}

}
