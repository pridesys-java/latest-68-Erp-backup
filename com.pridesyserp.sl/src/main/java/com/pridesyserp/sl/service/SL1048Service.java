package com.pridesyserp.sl.service;

import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.jpa.entity.SlInEmpwiseCustomer;
import com.pridesyserp.sl.jpa.repo.SlInEmpwiseCustomerRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SL1048Service {
	private final ModelService modelService;
	private final SlInEmpwiseCustomerRepo empwiseCustomerRepo;

	@Transactional
	public List<Map<String, Object>> saveSlInEmpwiseCustomer(List<Map<String, Object>> listData) {
		listData = modelService.saveDtl(empwiseCustomerRepo, listData, SlInEmpwiseCustomer.class);
		return listData;
	}

}
