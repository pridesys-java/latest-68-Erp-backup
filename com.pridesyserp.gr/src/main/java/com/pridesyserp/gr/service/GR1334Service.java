package com.pridesyserp.gr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.pridesyserp.gr.jpa.entity.GrTnajob;
import com.pridesyserp.gr.jpa.repo.GrTnajobRepo;
import com.pridesyserp.gr.jpa.repo.GrTnajobdtlRepo;
import com.pridesyserp.gr.jpa.repo.GrTnajoborderRepo;
import com.pridesyserp.gr.jpa.entity.GrTnajobdtl;
import com.pridesyserp.gr.jpa.repo.GrTnajobdtlRepo;
import com.pridesyserp.gr.jpa.repo.GrTnaitemdtlRepo;
import com.pridesyserp.gr.jpa.entity.GrTnaitemdtl;
import com.pridesyserp.gr.jpa.repo.GrTnaitemdtlRepo;
import com.pridesyserp.gr.jpa.entity.GrTnaitemdtl;
import com.pridesyserp.gr.jpa.repo.GrTnaitemdtlRepo;
import com.pridesyserp.gr.jpa.entity.GrTnauser;
import com.pridesyserp.gr.jpa.repo.GrTnauserRepo;
//#IMPORT_SECTION#

@Service
public class GR1334Service {

	@Autowired
	ModelService modelService;

	@Autowired
	GrTnajobRepo grTnajobRepo;

	@Autowired
	GrTnajobdtlRepo grTnajobdtlRepo;

	@Autowired
	GrTnajoborderRepo grTnajoborderRepo;

	@Autowired
	GrTnauserRepo grTnauserRepo;

	@Autowired
	SpRepo spRepo;
	
	@Autowired
	KeyDao keyDao;

	@Transactional
	public GrTnajob grTnajobSingle(GrTnajob data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grTnajobRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			String id = keyDao.getNewId("GR_TNAJOB", "TNAJOB_ID", null, null, null, null);
			data.TNAJOB_ID = id;

			data = modelService.save(grTnajobRepo, data);
		}
		if (data.GR_TNAJOBDTL != null) {
			data.GR_TNAJOBDTL = modelService.saveDtls(grTnajobdtlRepo, data, data.GR_TNAJOBDTL);
		}
		if (data.GR_TNAJOBORDER != null) {
			data.GR_TNAJOBORDER = modelService.saveDtls(grTnajoborderRepo, data, data.GR_TNAJOBORDER);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grTnajobRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Autowired
	GrTnaitemdtlRepo grTnaitemdtlRepo;

	@Transactional
	public GrTnajobdtl grTnajobdtlSingle(GrTnajobdtl data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grTnajobdtlRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(grTnajobdtlRepo, data);
		}
		if (data.GR_TNAITEMDTL != null) {
			data.GR_TNAITEMDTL = modelService.saveDtls(grTnaitemdtlRepo, data, data.GR_TNAITEMDTL);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grTnajobdtlRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public GrTnaitemdtl grTnaitemdtlSingle(GrTnaitemdtl data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grTnaitemdtlRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(grTnaitemdtlRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grTnaitemdtlRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public List<GrTnaitemdtl> grTnaitemdtlList(List<GrTnaitemdtl> data) {
		return modelService.saveDtls(grTnaitemdtlRepo, data);
	}

	@Transactional
	public List<GrTnauser> grTnaUserList(List<GrTnauser> data) {
		return modelService.saveDtls(grTnauserRepo, data);
	}

	// #API_SECTION#
}
