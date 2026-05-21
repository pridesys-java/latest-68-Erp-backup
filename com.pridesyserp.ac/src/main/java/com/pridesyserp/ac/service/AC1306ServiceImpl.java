/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1306Dao;
import com.pridesyserp.ac.jpa.entity.AcMoneyadjustMstr;
import com.pridesyserp.ac.jpa.repo.AcMoneyadjustDistRepo;
import com.pridesyserp.ac.jpa.repo.AcMoneyadjustMstrRepo;
import com.pridesyserp.ac.jpa.repo.AcMoneyadjustRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 *
 * @author Kawshik Banerjee
 */

@RequiredArgsConstructor
@Service
public class AC1306ServiceImpl implements AC1306Service {

	private final ModelService modelService;
	private final AcMoneyadjustMstrRepo masterRepo;
	private final AcMoneyadjustRepo dtlRepo;
	private final AcMoneyadjustDistRepo dtlDistRepo;
	private final AC1306Dao ac1306Dao;

	@Override
	public AcMoneyadjustMstr saveAcMoneyadjustMstr(AcMoneyadjustMstr data) {

		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {

			modelService.bindAccessInfoWithNoWhenInsert(data);
			String generatedId = ac1306Dao.generateId(data);
			data.MONEYADJUST_MSTR_ID = generatedId;

			data = modelService.save(masterRepo, data);

		} else if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {

			data = modelService.save(masterRepo, data);

		}

		if (data.AcMoneyadjust != null) {
			data.AcMoneyadjust = modelService.saveDtls(dtlRepo, data, data.AcMoneyadjust);
		}

		if (data.AcMoneyadjustDist != null) {
			data.AcMoneyadjustDist = modelService.saveDtls(dtlDistRepo, data, data.AcMoneyadjustDist);
		}

		return data;
	}

	@Override
	public boolean deleteMoneyAdjustMstr(Long id) {
		masterRepo.deleteById(id);
		return true;
	}

}
