/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrBillAllowDedPol;
import com.pridesyserp.hr.jpa.entity.HrElementPolDtl;
import com.pridesyserp.hr.jpa.entity.HrElementPolMst;
import com.pridesyserp.hr.jpa.entity.HrShiftHourlyPol;
import com.pridesyserp.hr.jpa.repo.HrElementPolDtlRepo;
import com.pridesyserp.hr.jpa.repo.HrElementPolMstRepo;
import com.pridesyserp.hr.jpa.repo.HrShiftHourlyPolRepo;

import lombok.RequiredArgsConstructor;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
@RequiredArgsConstructor
public class HR1145Service {

	private final AuthService auth;

	private final HrShiftHourlyPolRepo masterRepo;

	private final HrElementPolMstRepo hrElementPolMstRepo;

	private final HrElementPolDtlRepo hrElementPolDtlRepo;

	private final HrShiftHourlyPolRepo hrShiftHourlyPolRepo;

	private final ModelService modelService;

	@Transactional
	public List<HrShiftHourlyPol> saveShiftHourlyPool(List<HrShiftHourlyPol> masterList) {

		return modelService.saveDtlsWithId(masterRepo, masterList);
	}

	@Transactional
	public HrElementPolMst saveShiftElementPool(HrElementPolMst master) {

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {

			modelService.bindAccessInfoWithNoWhenInsert(master);
			master.ELEMENT_POL_MST_ID = master.pickNo().toString();

			master = modelService.save(hrElementPolMstRepo, master);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {

			master = modelService.save(hrElementPolMstRepo, master);

		}

		if (master.DTL_LIST != null) {

			for (HrElementPolDtl dtl : master.DTL_LIST) {

				if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {

					modelService.bindAccessInfoWithNoWhenInsert(dtl);

					dtl.ELEMENT_POL_MST_NO = master.pickNo();
					dtl.ELEMENT_POL_DTL_ID = dtl.pickNo().toString();

					dtl = modelService.save(hrElementPolDtlRepo, dtl);

				} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {

					dtl = modelService.save(hrElementPolDtlRepo, dtl);

				}

				if (dtl.HR_SHIFT_HOURLY_POL != null) {
					dtl.HR_SHIFT_HOURLY_POL = modelService.saveDtls(hrShiftHourlyPolRepo, dtl, dtl.HR_SHIFT_HOURLY_POL);
				}

				if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {

					hrElementPolDtlRepo.deleteById(dtl.ELEMENT_POL_DTL_NO);

				}

			}
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {

			hrElementPolMstRepo.deleteById(master.pickNo());

		}

		return master;
	}

	public String deleteShiftElementPool(Long eLEMENT_POL_MST_NO) {
		hrElementPolMstRepo.deleteById(eLEMENT_POL_MST_NO);

		return "deleted data";
	}

}
