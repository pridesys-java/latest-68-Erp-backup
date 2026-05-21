/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.jpa.entity.AcBudgettransfer;
import com.pridesyserp.ac.jpa.repo.AcBudgetTransferRepo;
import com.pridesyserp.core.service.ModelService;
import lombok.RequiredArgsConstructor;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Md. Meher Dewan
 */

@Service
@RequiredArgsConstructor
public class AC1058ServiceImpl implements AC1058Service {

	private final ModelService modelService;
	private final AcBudgetTransferRepo masterRepo;

	@Override
	@Transactional
	public List<AcBudgettransfer> saveBudgettransfer(List<AcBudgettransfer> listData) {
		List<AcBudgettransfer> resutl = modelService.saveDtls(masterRepo, listData);
		return resutl;
	}

	@Override
	public boolean deleteBudgettransfer(Long id) {
		masterRepo.deleteById(id);
		return true;
	}

}
