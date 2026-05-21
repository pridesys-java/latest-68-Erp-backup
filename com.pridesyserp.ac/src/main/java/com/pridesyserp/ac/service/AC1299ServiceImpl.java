/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.ac.jpa.entity.AcEftpayment;
import com.pridesyserp.ac.jpa.entity.AcEftpaymentdtl;
import com.pridesyserp.ac.jpa.repo.AcEftpaymentRepo;
import com.pridesyserp.ac.jpa.repo.AcEftpaymentdtlRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;

import lombok.RequiredArgsConstructor;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Md. Meher Dewan
 */

@Service
@RequiredArgsConstructor
public class AC1299ServiceImpl implements AC1299Service {

	private final ModelService modelService;
	private final AcEftpaymentRepo masterRepo;
	private final AcEftpaymentdtlRepo dtlRepo;
	private final CommonService commonService;

	@Override
	@Transactional
	public Map<String, Object> savePaymentAdvice(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, AcEftpayment.class);
		ObjectMapper objectMapper = new ObjectMapper();
		AcEftpayment master = objectMapper.convertValue(masterData, AcEftpayment.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(AcEftpayment.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), AcEftpayment.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), AcEftpaymentdtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	@Override
	public boolean deletePaymentAdvice(Long id) {
		masterRepo.deleteById(id);
		return true;
	}

	@Override
	public boolean deletePaymentAdviceDtl(Long dtlId) {
		dtlRepo.deleteById(dtlId);
		return true;
	}

}
