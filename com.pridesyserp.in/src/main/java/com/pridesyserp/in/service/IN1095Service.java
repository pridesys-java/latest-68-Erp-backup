package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InBank;
import com.pridesyserp.in.jpa.entity.InBankdtl;
import com.pridesyserp.in.jpa.entity.InSupplierBank;
import com.pridesyserp.in.jpa.repo.InBankRepo;
import com.pridesyserp.in.jpa.repo.InBankdtlRepo;
import com.pridesyserp.in.jpa.repo.InSupplierBankRepo;
import lombok.RequiredArgsConstructor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 15th September 2025
 */

@Service
@RequiredArgsConstructor
public class IN1095Service {

	private final ModelService modelService;
	private final InBankRepo masterRepo;
	private final InBankdtlRepo dtlRepo;
	private final InSupplierBankRepo supplierBankRepo;
	private final CommonService commonService;

	@Transactional
	public Map<String, Object> saveInBank(Map<String, Object> request) {
		Map<String, Object> masterData = modelService.filterByEntity(request, InBank.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InBank master = objectMapper.convertValue(masterData, InBank.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InBank.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InBank.class, masterData);
		}

		if (request.get("IN_BANKDTL") != null) {
			List<Map<String, Object>> dtlList = saveDtls(master, (List<Map<String, Object>>) request.get("IN_BANKDTL"),
					InBankdtl.class);

			request.put("IN_BANKDTL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return request;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveDtls(InBank master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InBankdtl dtl = objectMapper.convertValue(dtlData, InBankdtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl.BANK_NO=master.BANK_NO;
				dtl = modelService.save(dtlRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				data.put("BANK_NO", dtl.BANK_NO);
				data.put("message", dtl.BANKDTL_NO + " inserted successfully!");

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				data.put("message", dtl.BANKDTL_NO + " updated successfully!");
				responseList.add(data);
			}

			if (data.get("IN_SUPPLIERBANK") != null) {
				List<Map<String, Object>> resultList = modelService.saveDtl(supplierBankRepo, master,
						(List<Map<String, Object>>) data.get("IN_SUPPLIERBANK"), InSupplierBank.class);

				data.put("IN_SUPPLIERBANK", resultList);
				responseList.add(data);
			}

			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.deleteById(dtl.pickNo());
				data.put("message", dtl.BANKDTL_NO + " deleted successfully!");
			}
		}

		return responseList;
	}

}
