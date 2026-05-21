package com.pridesyserp.fa.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.fa.jpa.entity.FaInItemCategory;
import com.pridesyserp.fa.jpa.repo.FaInItemCategoryRepo;

import lombok.RequiredArgsConstructor;

import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class Fa1307Service {

	private final ModelService modelService;
	private final FaInItemCategoryRepo faInItemCategoryRepo;

	@Transactional
	public FaInItemCategory saveInItemCategory(FaInItemCategory data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(faInItemCategoryRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(faInItemCategoryRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			faInItemCategoryRepo.deleteById(data.pickNo());
		}
		return data;
	}

}
