package com.pridesyserp.hr.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrOtAdjustment;
import com.pridesyserp.hr.jpa.repo.HrOtAdjustmentRepo;

@Service
public class HR1087Service {

	@Autowired
	HrOtAdjustmentRepo hrOtAdjustmentRepo;

	@Autowired
	ModelService modelService;

	public List<HrOtAdjustment> saveOtAdjustment(List<HrOtAdjustment> hrOtAdjustmentList) {
		for (HrOtAdjustment hrOtAdjustment : hrOtAdjustmentList) {
			if (hrOtAdjustment.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(hrOtAdjustment);
				modelService.save(hrOtAdjustmentRepo, hrOtAdjustment);
			} else if (hrOtAdjustment.SQL_STATE == Model.SQL_STATE_UPDATE) {
				modelService.save(hrOtAdjustmentRepo, hrOtAdjustment);
			}

			if (hrOtAdjustment.SQL_STATE == Model.SQL_STATE_DELETE) {
				hrOtAdjustmentRepo.delete(hrOtAdjustment);
			}
		}

		return hrOtAdjustmentList;

	}
}
