package com.pridesyserp.kn.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.pridesyserp.kn.jpa.entity.KnDemand;
import com.pridesyserp.kn.jpa.repo.KnDemandRepo;
import com.pridesyserp.kn.jpa.repo.KnDemandyarnitemRepo;

@Service
public class KN1406Service {

	@Autowired
	ModelService modelService;

	@Autowired
	KnDemandRepo knDemandRepo;

	@Autowired
	KnDemandyarnitemRepo knDemandyarnitemRepo;

	@Transactional
	public KnDemand grFabyarndemandSingle(KnDemand data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(knDemandRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(knDemandRepo, data);
		}
		if (data.GR_DEMANDYARNITEM != null) {
			data.GR_DEMANDYARNITEM = modelService.saveDtls(knDemandyarnitemRepo, data, data.GR_DEMANDYARNITEM);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			knDemandRepo.deleteById(data.pickNo());
		}
		return data;
	}


}
