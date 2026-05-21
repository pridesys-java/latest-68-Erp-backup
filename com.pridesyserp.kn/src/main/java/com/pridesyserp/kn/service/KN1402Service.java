package com.pridesyserp.kn.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.kn.jpa.entity.KnDemand;
import com.pridesyserp.kn.jpa.repo.KnDemandQainfoRepo;
import com.pridesyserp.kn.jpa.entity.KnDemandQainfoTemp;
import com.pridesyserp.kn.jpa.entity.KnDemandfabdtl;
import com.pridesyserp.kn.jpa.entity.KnDemandorder;
import com.pridesyserp.kn.jpa.repo.KnDemandQainfoTempRepo;
import com.pridesyserp.kn.jpa.repo.KnDemandRepo;
import com.pridesyserp.kn.jpa.repo.KnDemandfabdtlRepo;
import com.pridesyserp.kn.jpa.repo.KnDemanditemRepo;
import com.pridesyserp.kn.jpa.repo.KnDemandorderRepo;
import com.pridesyserp.kn.jpa.repo.KnDemandQainfoTempDtlRepo;

@Service
public class KN1402Service {

	@Autowired
	ModelService modelService;

	@Autowired
	KnDemandRepo knDemandRepo;

	@Autowired
	KnDemanditemRepo knDemanditemRepo;

	@Autowired
	KnDemandQainfoRepo KnDemandQainfoRepo;

	@Autowired
	KnDemandQainfoTempRepo KnDemandQainfoTempRepo;

	@Autowired
	KnDemandQainfoTempDtlRepo KnDemandQainfoTempDtlRepo;

	@Autowired
	KnDemandfabdtlRepo knDemandfabdtlRepo;

	@Autowired
	KnDemandorderRepo knDemandorderRepo;

	@Transactional
	public KnDemand knDemandSingle(KnDemand data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(knDemandRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(knDemandRepo, data);
		}
		if (data.KN_DEMANDITEM != null) {
			data.KN_DEMANDITEM = modelService.saveDtls(knDemanditemRepo, data, data.KN_DEMANDITEM);
		}
		if (data.KN_DEMAND_QAINFO != null) {
			data.KN_DEMAND_QAINFO = modelService.saveDtls(KnDemandQainfoRepo, data, data.KN_DEMAND_QAINFO);
		}

		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			knDemandRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public KnDemandQainfoTemp Save(KnDemandQainfoTemp data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(KnDemandQainfoTempRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(KnDemandQainfoTempRepo, data);
		}

		if (data.KnDemandQainfoTempDtl != null) {
			data.KnDemandQainfoTempDtl = modelService.saveDtls(KnDemandQainfoTempDtlRepo, data,
					data.KnDemandQainfoTempDtl);
		}

		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			KnDemandQainfoTempRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public List<KnDemandorder> knDemandorderList(List<KnDemandorder> data) {
		return modelService.saveDtls(knDemandorderRepo, data);
	}

	@Transactional
	public List<KnDemandfabdtl> knDemandfabdtllList(List<KnDemandfabdtl> data) {
		return modelService.saveDtls(knDemandfabdtlRepo, data);
	}

}
