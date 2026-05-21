package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.gr.jpa.entity.GrCmCosting;
import com.pridesyserp.gr.jpa.repo.GrCmCostingRepo;
import com.pridesyserp.gr.jpa.entity.GrCmCosting;
import com.pridesyserp.gr.jpa.repo.GrCmCostingRepo;
//#IMPORT_SECTION#

@Service
public class GR1197Service {

	@Autowired
	ModelService modelService;

	@Autowired
	GrCmCostingRepo grCmCostingRepo;

	@Transactional
	public GrCmCosting grCmCostingSingle(GrCmCosting data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grCmCostingRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(grCmCostingRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grCmCostingRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public List<GrCmCosting> grCmCostingList(List<GrCmCosting> data) {
		return modelService.saveDtls(grCmCostingRepo, data);
	}

	// #API_SECTION#

}
