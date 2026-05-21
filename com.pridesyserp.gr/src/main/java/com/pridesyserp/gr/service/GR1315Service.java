package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.gr.dao.GR1315Dao;
import com.pridesyserp.gr.jpa.entity.GrPi;
import com.pridesyserp.gr.jpa.repo.GrPiRepo;
import com.pridesyserp.gr.jpa.repo.GrPibookingRepo;
import com.pridesyserp.gr.jpa.repo.GrPisuggestedlcRepo;
import com.pridesyserp.gr.jpa.repo.GrPisuggbudgetRepo;
import com.pridesyserp.gr.jpa.repo.GrPidtlRepo;
import com.pridesyserp.gr.jpa.repo.GrPipaymentchargeRepo;
import com.pridesyserp.gr.jpa.repo.GrPiHsCodeRepo;
import com.pridesyserp.gr.jpa.entity.GrPidtl;

@Service
public class GR1315Service {

	@Autowired
	ModelService modelService;

	@Autowired
	GrPiRepo grPiRepo;

	@Autowired
	GrPibookingRepo grPibookingRepo;

	@Autowired
	GrPisuggestedlcRepo grPisuggestedlcRepo;

	@Autowired
	GrPisuggbudgetRepo grPisuggbudgetRepo;

	@Autowired
	GrPidtlRepo grPidtlRepo;

	@Autowired
	GrPipaymentchargeRepo grPipaymentchargeRepo;

	@Autowired
	GrPiHsCodeRepo grPiHsCodeRepo;

	@Autowired
	GR1315Dao dao;

	@Transactional
	public GrPi grPiSingle(GrPi data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grPiRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			String entryNo = dao.getEntryNo(data);
			data.ENTRY_NO = entryNo;

			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(grPiRepo, data);
		}
		if (data.GR_PIBOOKING != null) {
			data.GR_PIBOOKING = modelService.saveDtls(grPibookingRepo, data, data.GR_PIBOOKING);
		}
		if (data.GR_PISUGGESTEDLC != null) {
			data.GR_PISUGGESTEDLC = modelService.saveDtls(grPisuggestedlcRepo, data, data.GR_PISUGGESTEDLC);
		}
		if (data.GR_PISUGGBUDGET != null) {
			data.GR_PISUGGBUDGET = modelService.saveDtls(grPisuggbudgetRepo, data, data.GR_PISUGGBUDGET);
		}
		if (data.GR_PIDTL != null) {
			data.GR_PIDTL = modelService.saveDtls(grPidtlRepo, data, data.GR_PIDTL);
		}
		if (data.GR_PIPAYMENTCHARGE != null) {
			data.GR_PIPAYMENTCHARGE = modelService.saveDtls(grPipaymentchargeRepo, data, data.GR_PIPAYMENTCHARGE);
		}
		if (data.GR_PI_HS_CODE != null) {
			data.GR_PI_HS_CODE = modelService.saveDtls(grPiHsCodeRepo, data, data.GR_PI_HS_CODE);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grPiRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public List<GrPidtl> grPidtlList(List<GrPidtl> data) {
		return modelService.saveDtls(grPidtlRepo, data);
	}

}
