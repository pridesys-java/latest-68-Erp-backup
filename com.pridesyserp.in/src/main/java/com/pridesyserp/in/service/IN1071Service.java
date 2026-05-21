/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InConfig;
import com.pridesyserp.in.jpa.entity.InInvoiceDocument;
import com.pridesyserp.in.jpa.entity.InItemdtlsupplier;
import com.pridesyserp.in.jpa.entity.InSlDoctype;
import com.pridesyserp.in.jpa.entity.InStype;
import com.pridesyserp.in.jpa.repo.InInvoiceDocumentRepo;
import com.pridesyserp.in.jpa.repo.InItemdtlsupplierRepo;
import com.pridesyserp.in.jpa.repo.InSlDoctypeRepo;
import com.pridesyserp.in.jpa.repo.InStypeRepo;
import lombok.RequiredArgsConstructor;

/**
 * @author Md. Meher Dewan on 07 September 2025
 */

@Service
@RequiredArgsConstructor
public class IN1071Service {

	private final CommonService commonService;
	private final ModelService modelService;
	private final InStypeRepo stypeRepo;
	private final InItemdtlsupplierRepo itemdtlsupplierRepo;
	private final InInvoiceDocumentRepo invoiceDocumentRepo;
	private final InSlDoctypeRepo doctypeRepo;

	@Transactional
	public AppResponse saveMasterSetupPurchase(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, InConfig.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InConfig master = objectMapper.convertValue(masterData, InConfig.class);

		if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InConfig.class, masterData);
			message = "Data Updated";
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}

	@Transactional
	public AppResponse saveSupplierType(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, InStype.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InStype master = objectMapper.convertValue(masterData, InStype.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(stypeRepo, master);

			request.put(commonService.getPkName(InStype.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			message = "Data Inserted";
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InStype.class, masterData);
			message = "Data Updated";
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			stypeRepo.deleteById(master.pickNo());
			message = "Data Deleted";
			request = null;
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}

	public AppResponse saveItemdtlSupplier(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(itemdtlsupplierRepo, data, InItemdtlsupplier.class);
		return AppResponse.build(HttpStatus.OK).body(response);
	}

	public AppResponse saveInvoiceDocument(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(invoiceDocumentRepo, data, InInvoiceDocument.class);
		return AppResponse.build(HttpStatus.OK).body(response);
	}

	public AppResponse saveSlDoctype(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(doctypeRepo, data, InSlDoctype.class);
		return AppResponse.build(HttpStatus.OK).body(response);
	}

}
