package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.gr.jpa.entity.GrCommPo;
import com.pridesyserp.gr.jpa.repo.GrCommPoRepo;
import com.pridesyserp.gr.jpa.entity.GrCommPodtl;
import com.pridesyserp.gr.jpa.repo.GrCommPodtlRepo;
import com.pridesyserp.gr.jpa.repo.GrCommPosizedtlRepo;
import com.pridesyserp.gr.jpa.repo.GrSlNegotiationMlcRepo;
import com.pridesyserp.gr.jpa.repo.GrSlNegotiationlcMlcRepo;
import com.pridesyserp.gr.jpa.repo.GrSlPayAdvicedtlMlcRepo;
import com.pridesyserp.gr.jpa.repo.GrSlPaymentDiscountMlcRepo;
import com.pridesyserp.gr.jpa.repo.GrSlRealizationMlcRepo;
import com.pridesyserp.gr.jpa.entity.GrCommPosizedtl;
import com.pridesyserp.gr.jpa.entity.SlNegotiationMlc;
import com.pridesyserp.gr.jpa.entity.SlNegotiationlcMlc;
import com.pridesyserp.gr.jpa.entity.SlPayAdvicedtlMlc;

@Service
public class GR1045Service {

	@Autowired
	ModelService modelService;

	@Autowired
	GrSlNegotiationMlcRepo masterRepo;

	@Autowired
	GrSlNegotiationlcMlcRepo firstChildRepo;

	@Autowired
	GrSlPaymentDiscountMlcRepo grandChildRepo1;

	@Autowired
	GrSlPayAdvicedtlMlcRepo grandChildRepo2;

	@Autowired
	GrSlRealizationMlcRepo secondChildRepo;

	@Transactional
	public SlNegotiationMlc saveSlNegotiationMlc(SlNegotiationMlc master) {

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			master = modelService.save(masterRepo, master);
		}

		if (master.slNegotiationlcMlc != null) {
			master.slNegotiationlcMlc = modelService.saveDtls(firstChildRepo, master, master.slNegotiationlcMlc);

			for (int i = 0; i < master.slNegotiationlcMlc.size(); i++) {
				SlNegotiationlcMlc slNegotiationlcMlcObject = master.slNegotiationlcMlc.get(i);

				if (slNegotiationlcMlcObject.slPaymentDiscountMlc != null) {
					modelService.saveDtls(grandChildRepo1, slNegotiationlcMlcObject,
							slNegotiationlcMlcObject.slPaymentDiscountMlc);
				}
				if (slNegotiationlcMlcObject.slPayAdvicedtlMlc != null) {
					modelService.saveDtls(grandChildRepo2, slNegotiationlcMlcObject,
							slNegotiationlcMlcObject.slPayAdvicedtlMlc);
				}

			}

		}

		if (master.slRealizationMlc != null) {
			master.slRealizationMlc = modelService.saveDtls(secondChildRepo, master, master.slRealizationMlc);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return master;
	}

}
