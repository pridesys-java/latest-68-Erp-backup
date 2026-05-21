/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.service;

import com.pridesyserp.ac.jpa.entity.AcLccosttemplate;
import com.pridesyserp.ac.jpa.repo.AcLccosttemplateRepo;
import com.pridesyserp.ac.jpa.repo.AcLccosttemplatedtlRepo;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

import org.springframework.stereotype.Service;

/**
 *
 * @author pridesys
 */

@Service
public class AC1304ServiceImpl implements AC1304Service {

	private final ModelService modelService;
	private final AcLccosttemplateRepo masterRepo;
	private final AcLccosttemplatedtlRepo dtlRepo;

	public AC1304ServiceImpl(AuthService authService, SpRepo repo, ModelService modelService,
			AcLccosttemplateRepo masterRepo, AcLccosttemplatedtlRepo dtlRepo) {
		this.modelService = modelService;
		this.masterRepo = masterRepo;
		this.dtlRepo = dtlRepo;
	}

	@Override
	public AcLccosttemplate saveLccosttemplate(AcLccosttemplate data) {
		modelService.bindAccessInfoWithNoWhenInsert(data);

		if (data.ISO_CODE != null) {
			int dateAsInt = Integer.parseInt(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd")));
			data.LCCOSTTEMPLATE_ID = data.ISO_CODE + "_" + dateAsInt + data.LCCOSTTEMPLATE_NO;
		} else {
			data.LCCOSTTEMPLATE_ID = data.LCCOSTTEMPLATE_NO.toString();
		}

		data = modelService.save(masterRepo, data);

		if (data.DTL_LIST != null) {
			data.DTL_LIST = modelService.saveDtls(dtlRepo, data, data.DTL_LIST);
		}
		return data;
	}

	@Override
	public boolean removeLccosttemplateSingle(Long lccosttemplateNo) {
		masterRepo.deleteById(lccosttemplateNo);
		return true;
	}

	@Override
	public boolean removeLccosttemplatedtlSingle(Long lccosttemplatedtlNo) {
		dtlRepo.deleteById(lccosttemplatedtlNo);
		return true;
	}

}
