package com.pridesyserp.fa.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.fa.jpa.entity.FaInItemsrl;
import com.pridesyserp.fa.jpa.entity.FaInTrn;
import com.pridesyserp.fa.jpa.entity.FaInTrndtl;
import com.pridesyserp.fa.jpa.repo.FaInItemsrlRepo;
import com.pridesyserp.fa.jpa.repo.FaInLocationRepo;
import com.pridesyserp.fa.jpa.repo.FaInTrnRepo;
import com.pridesyserp.fa.jpa.repo.FaInTrndtlRepo;
import lombok.RequiredArgsConstructor;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class Fa1009Service {

	private final ModelService modelService;
	private final FaInTrnRepo masterRepo;
	private final FaInTrndtlRepo dtlRepo;
	private final FaInLocationRepo locationRepo;
	private final FaInItemsrlRepo itemsrlRepo;

	@Transactional
	public FaInTrn inTrnSingle(FaInTrn data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(masterRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);

			data.TRN_ID = "TRNFCI" + data.TRN_NO;

			data = modelService.save(masterRepo, data);
		}
		if (data.IN_TRNDTL != null) {

			List<FaInTrndtl> newFaInTrndtlList = new ArrayList<FaInTrndtl>();

			for (FaInTrndtl faInTrndtl : data.IN_TRNDTL) {

				if (faInTrndtl.SQL_STATE == Model.SQL_STATE_INSERT) {
					modelService.bindAccessInfoWithNoWhenInsert(faInTrndtl);
					faInTrndtl = modelService.save(dtlRepo, faInTrndtl);
				} else if (faInTrndtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
					faInTrndtl = modelService.save(dtlRepo, faInTrndtl);
				}
				if (faInTrndtl.DTL_LIST_LOCATION != null) {
					faInTrndtl.DTL_LIST_LOCATION = modelService.saveDtls(locationRepo, faInTrndtl,
							faInTrndtl.DTL_LIST_LOCATION);
				}
				if (faInTrndtl.DTL_LIST_ITEM_SRL != null) {
					faInTrndtl.DTL_LIST_ITEM_SRL = modelService.saveDtls(itemsrlRepo, faInTrndtl,
							faInTrndtl.DTL_LIST_ITEM_SRL);
				}

				if (faInTrndtl.SQL_STATE == Model.SQL_STATE_DELETE) {
					dtlRepo.delete(faInTrndtl);
				}

				newFaInTrndtlList.add(faInTrndtl);
			}

			data.IN_TRNDTL = newFaInTrndtlList;

		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public List<FaInItemsrl> inItemsrlList(List<FaInItemsrl> data) {
		return modelService.saveDtls(itemsrlRepo, data);
	}

}
