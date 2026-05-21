package com.pridesyserp.sl.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.jpa.entity.SlCustomerPrice;
import com.pridesyserp.sl.jpa.repo.SlCustomerPriceRepo;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

/**
 *
 * @author Md. Meher Dewan
 */

@Service
@RequiredArgsConstructor
public class SL1106Service {

	private final ModelService modelService;
	private final SlCustomerPriceRepo customerPriceRepo;

	public List<Map<String, Object>> saveCustomerPrice(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(customerPriceRepo, request, SlCustomerPrice.class);
		return response;
	}

}
