package com.pridesyserp.kn.service;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.kn.jpa.entity.GrQtn;
import com.pridesyserp.kn.jpa.repo.KnQtnDtlRepo;
import com.pridesyserp.kn.jpa.repo.KnQtnRepo;
import com.pridesyserp.kn.jpa.repo.KnQtnSizeRepo;
import com.pridesyserp.kn.jpa.repo.KnQtnfabRepo;
import com.pridesyserp.kn.jpa.repo.KnQtnofferRepo;

@Service
public class KN1023Service {

	@Autowired
	ModelService modelService;

	@Autowired
	KnQtnRepo knQtnRepo;

	@Autowired
	KnQtnfabRepo knQtnfabRepo;

	@Autowired
	KnQtnofferRepo knQtnofferRepo;

	@Autowired
	KnQtnDtlRepo knQtnDtlRepo;

	@Autowired
	KnQtnSizeRepo knQtnSizeRepo;

	@Transactional
	public GrQtn knQtnSingle(GrQtn data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(knQtnRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(knQtnRepo, data);
		}
		if (data.GR_QTNFAB != null) {
			data.GR_QTNFAB = modelService.saveDtls(knQtnfabRepo, data, data.GR_QTNFAB);
		}
		if (data.GR_QTNOFFER != null) {
			data.GR_QTNOFFER = modelService.saveDtls(knQtnofferRepo, data, data.GR_QTNOFFER);
		}
		if (data.GR_QTNQTYDTL != null) {
			data.GR_QTNQTYDTL = modelService.saveDtls(knQtnDtlRepo, data, data.GR_QTNQTYDTL);
		}
		if (data.GR_QTNSIZE != null) {
			data.GR_QTNSIZE = modelService.saveDtls(knQtnSizeRepo, data, data.GR_QTNSIZE);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			knQtnRepo.deleteById(data.pickNo());
		}
		return data;
	}
}
