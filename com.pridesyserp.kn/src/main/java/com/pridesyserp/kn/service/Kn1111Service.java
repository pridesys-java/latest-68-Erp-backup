package com.pridesyserp.kn.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.kn.jpa.entity.KnSmp;
import com.pridesyserp.kn.jpa.entity.KnSmpstyle;
import com.pridesyserp.kn.jpa.entity.KnSmpsize;
import com.pridesyserp.kn.jpa.entity.KnSmptrims;
import com.pridesyserp.kn.jpa.repo.KnSmpRepo;
import com.pridesyserp.kn.jpa.repo.KnSmpstyleRepo;
import com.pridesyserp.kn.jpa.repo.KnSmpsizeRepo;
import com.pridesyserp.kn.jpa.repo.KnSmptrimsRepo;
//#IMPORT_SECTION#

@Service
public class Kn1111Service {

	@Autowired
	ModelService modelService;

	@Autowired
	KnSmpRepo grSmpRepo;

	@Autowired
	KnSmpstyleRepo grSmpstyleRepo;

	@Autowired
	KnSmpsizeRepo grSmpsizeRepo;

	@Autowired
	KnSmptrimsRepo grSmptrimsRepo;

	@Transactional
	public KnSmp grSampleEntrySingle(KnSmp data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grSmpRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(grSmpRepo, data);
		}
		if (data.GR_SMPSTYLE != null) {
			data.GR_SMPSTYLE = modelService.saveDtls(grSmpstyleRepo, data, data.GR_SMPSTYLE);

			for (KnSmpstyle grSmpstyle : data.GR_SMPSTYLE) {
				if (grSmpstyle.GR_SMPSIZE != null) {
					grSmpstyle.GR_SMPSIZE = modelService.saveDtls(grSmpsizeRepo, grSmpstyle, grSmpstyle.GR_SMPSIZE);
				}

				if (grSmpstyle.GR_SMPTRIMS != null) {
					grSmpstyle.GR_SMPTRIMS = modelService.saveDtls(grSmptrimsRepo, grSmpstyle, grSmpstyle.GR_SMPTRIMS);
				}
			}
		}

		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grSmpRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public List<KnSmpsize> grSmpsizeList(List<KnSmpsize> data) {
		return modelService.saveDtls(grSmpsizeRepo, data);
	}

	@Transactional
	public List<KnSmptrims> grSmptrimsList(List<KnSmptrims> data) {
		return modelService.saveDtls(grSmptrimsRepo, data);
	}

	// #API_SECTION#
}
