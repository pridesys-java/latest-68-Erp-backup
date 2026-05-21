/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sa.jpa.entity.SaGrObjectNotes;
import com.pridesyserp.sa.jpa.repo.SaGrObjectNotesRepo;
import lombok.RequiredArgsConstructor;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SA1044Service {

	private final ModelService modelService;
	private final CommonService commonService;
	private final SaGrObjectNotesRepo masterRepo;

	@Transactional
	public AppResponse saveGrObjectNotes(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SaGrObjectNotes.class);
		ObjectMapper objectMapper = new ObjectMapper();
		SaGrObjectNotes master = objectMapper.convertValue(masterData, SaGrObjectNotes.class);
		
		if (master.OBJECT_REF_ID == null ) {
			return AppResponse.build(HttpStatus.BAD_REQUEST).body(null)
					.message("OBJECT_REF_ID should not be empty.");
		}
		if (master.COMMENTS_REF_ID == null) {
			return AppResponse.build(HttpStatus.BAD_REQUEST).body(null)
					.message("COMMENTS_REF_ID should not be empty.");
		}


		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SaGrObjectNotes.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SaGrObjectNotes.class, masterData);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return AppResponse.build(HttpStatus.OK).body(request).message("Success");
	}

}
