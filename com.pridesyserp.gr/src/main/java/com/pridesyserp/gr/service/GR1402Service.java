package com.pridesyserp.gr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import com.pridesyserp.gr.jpa.entity.GrSmp;
import com.pridesyserp.gr.jpa.entity.GrSmpstyle;
import com.pridesyserp.gr.jpa.repo.GrSmpRepo;
import com.pridesyserp.gr.jpa.repo.GrSmpstyleRepo;
import com.pridesyserp.gr.jpa.repo.GrSmpsizeRepo;
import com.pridesyserp.gr.jpa.repo.GrSmptrimsRepo;
import com.pridesyserp.gr.jpa.entity.GrSmpsize;
import com.pridesyserp.gr.jpa.entity.GrSmptrims;

@Service
public class GR1402Service {

	@Autowired
	ModelService modelService;

	@Autowired
	GrSmpRepo grSmpRepo;

	@Autowired
	GrSmpstyleRepo grSmpstyleRepo;

	@Autowired
	GrSmpsizeRepo grSmpsizeRepo;

	@Autowired
	GrSmptrimsRepo grSmptrimsRepo;

	@Autowired
	KeyDao keyDao;

	@Transactional
	public GrSmp grSampleEntrySingle(GrSmp data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grSmpRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);

			String id = keyDao.getNewId("GR_SMP", "SMP_ID", String.valueOf(LocalDate.now()), null, null, null);
			data.SMP_ID = id;

			data = modelService.save(grSmpRepo, data);
		}
		if (data.GR_SMPSTYLE != null) {
			data.GR_SMPSTYLE = modelService.saveDtls(grSmpstyleRepo, data, data.GR_SMPSTYLE);

			for (GrSmpstyle grSmpstyle : data.GR_SMPSTYLE) {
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
	public List<GrSmpsize> grSmpsizeList(List<GrSmpsize> data) {
		return modelService.saveDtls(grSmpsizeRepo, data);
	}

	@Transactional
	public List<GrSmptrims> grSmptrimsList(List<GrSmptrims> data) {
		return modelService.saveDtls(grSmptrimsRepo, data);
	}

	// #API_SECTION#
}
