package com.pridesyserp.fa.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.fa.jpa.entity.FaInItem;
import com.pridesyserp.fa.jpa.entity.FaInItemBuAcc;
import com.pridesyserp.fa.jpa.repo.FaItemBuAccRepo;
import com.pridesyserp.fa.jpa.repo.FaItemRepo;
import com.pridesyserp.fa.jpa.repo.FaStoreitemRepo;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class Fa1306Service {

	private final ModelService modelService;
	private final FaItemRepo acItemRepo;
	private final FaStoreitemRepo acStoreitemRepo;
	private final FaItemBuAccRepo inItemBuAccRepo;

	@Transactional
	public FaInItem saveFaItemSingle(FaInItem data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(acItemRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(acItemRepo, data);
		}
		if (data.IN_STOREITEM != null) {
			data.IN_STOREITEM = modelService.saveDtls(acStoreitemRepo, data, data.IN_STOREITEM);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			acItemRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public List<FaInItemBuAcc> saveFaItemBuAcc(List<FaInItemBuAcc> data) {
		return modelService.saveDtls(inItemBuAccRepo, data);
	}

}
