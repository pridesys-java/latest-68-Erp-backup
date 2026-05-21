package com.pridesyserp.kn.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.kn.jpa.entity.KnProjection;
import com.pridesyserp.kn.jpa.repo.KnProjectionRepo;
import com.pridesyserp.kn.jpa.repo.KnProjectiondtlRepo;
//#IMPORT_SECTION#

@Service
public class Kn1027Service {

	@Autowired
	ModelService modelService;

	@Autowired
	KnProjectionRepo grProjectionRepo;

	@Autowired
	KnProjectiondtlRepo grProjectiondtlRepo;

	@Transactional
	public KnProjection grProjectionSingle(KnProjection data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grProjectionRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(grProjectionRepo, data);
		}
		if (data.GR_PROJECTIONDTL != null) {
			data.GR_PROJECTIONDTL = modelService.saveDtls(grProjectiondtlRepo, data, data.GR_PROJECTIONDTL);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grProjectionRepo.deleteById(data.pickNo());
		}
		return data;
	}

	// #API_SECTION#

}
