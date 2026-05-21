package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import com.pridesyserp.gr.jpa.entity.SlSalescontract;
import com.pridesyserp.gr.jpa.repo.GrSlSalescontractRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GR1124Service {

	private final ModelService modelService;
	private final GrSlSalescontractRepo repo;

	@Transactional
	public SlSalescontract slSalescontract(SlSalescontract data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(repo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(repo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			repo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public List<Map<String, Object>> saveSalescontractList(List<Map<String, Object>> dtlList) {
		List<Map<String, Object>> response = modelService.saveDtl(repo, dtlList, SlSalescontract.class);
		return response;
	}

}
