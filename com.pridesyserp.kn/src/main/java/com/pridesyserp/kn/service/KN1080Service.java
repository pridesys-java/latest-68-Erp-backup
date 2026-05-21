package com.pridesyserp.kn.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.kn.jpa.repo.KnTnaitemdtlRepo;
import com.pridesyserp.kn.jpa.repo.KnTnajobRepo;
import com.pridesyserp.kn.jpa.repo.KnTnajobdtlRepo;
import com.pridesyserp.kn.jpa.repo.KnTnajoborderRepo;
import com.pridesyserp.kn.jpa.repo.KnTnauserRepo;
import com.pridesyserp.kn.jpa.entity.GrTnajob;
import com.pridesyserp.kn.jpa.entity.GrTnajobdtl;
import com.pridesyserp.kn.jpa.entity.GrTnaitemdtl;
import com.pridesyserp.kn.jpa.entity.GrTnauser;

@Service
public class KN1080Service {

	@Autowired
	ModelService modelService;

	@Autowired
	KnTnajobRepo knTnajobRepo;

	@Autowired
	KnTnajobdtlRepo knTnajobdtlRepo;

	@Autowired
	KnTnajoborderRepo knTnajoborderRepo;

	@Autowired
	KnTnauserRepo knTnauserRepo;

	@Autowired
	KnTnaitemdtlRepo knTnaitemdtlRepo;

	@Transactional
	public GrTnajob grTnajobSingle(GrTnajob data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(knTnajobRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(knTnajobRepo, data);
		}
		if (data.GR_TNAJOBDTL != null) {
			data.GR_TNAJOBDTL = modelService.saveDtls(knTnajobdtlRepo, data, data.GR_TNAJOBDTL);
		}
		if (data.GR_TNAJOBORDER != null) {
			data.GR_TNAJOBORDER = modelService.saveDtls(knTnajoborderRepo, data, data.GR_TNAJOBORDER);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			knTnajobRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public GrTnajobdtl grTnajobdtlSingle(GrTnajobdtl data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(knTnajobdtlRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(knTnajobdtlRepo, data);
		}
		if (data.GR_TNAITEMDTL != null) {
			data.GR_TNAITEMDTL = modelService.saveDtls(knTnaitemdtlRepo, data, data.GR_TNAITEMDTL);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			knTnajobdtlRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public GrTnaitemdtl grTnaitemdtlSingle(GrTnaitemdtl data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(knTnaitemdtlRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(knTnaitemdtlRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			knTnaitemdtlRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public List<GrTnaitemdtl> grTnaitemdtlList(List<GrTnaitemdtl> data) {
		return modelService.saveDtls(knTnaitemdtlRepo, data);
	}

	@Transactional
	public List<GrTnauser> grTnaUserList(List<GrTnauser> data) {
		return modelService.saveDtls(knTnauserRepo, data);
	}

	// #API_SECTION#
}
