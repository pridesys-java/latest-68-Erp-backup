/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.jpa.entity.SlInItemGroupUser;
import com.pridesyserp.sl.jpa.repo.SlInItemGroupUserRepo;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

/**
 *
 * @author Md. Meher Dewan created on 10th July 2025
 */

@Service
@RequiredArgsConstructor
public class SL1080Service {

	private final ModelService modelService;
	private final SlInItemGroupUserRepo itemGroupUserRepo;

	@Autowired
	SpRepo spRepo;

	@Transactional
	public AppResponse saveItemGroupUser(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(itemGroupUserRepo, request, SlInItemGroupUser.class);

		return AppResponse.build(HttpStatus.OK).body(response);
	}
}
