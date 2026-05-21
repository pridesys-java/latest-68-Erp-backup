package com.pridesyserp.fa.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.fa.jpa.entity.FaInPack;
import com.pridesyserp.fa.jpa.entity.FaInUom;
import com.pridesyserp.fa.jpa.repo.FaPackRepo;
import com.pridesyserp.fa.jpa.repo.FaPackdescRepo;
import com.pridesyserp.fa.jpa.repo.FaUomRepo;
import lombok.RequiredArgsConstructor;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class Fa1308Service {

	private final ModelService modelService;
	private final FaUomRepo acUomRepo;
	private final FaPackRepo acPackRepo;
	private final FaPackdescRepo acPackdescRepo;

	@Transactional
	public List<FaInUom> saveInUomList(List<FaInUom> data) {
		return modelService.saveDtls(acUomRepo, data);
	}

	@Transactional
	public FaInPack saveInPackSingle(FaInPack data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(acPackRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(acPackRepo, data);
		}
		if (data.IN_PACKDESC != null) {
			data.IN_PACKDESC = modelService.saveDtls(acPackdescRepo, data, data.IN_PACKDESC);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			acPackRepo.deleteById(data.pickNo());
		}
		return data;
	}
}
