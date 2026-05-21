/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.INCommonDao;

import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 07 September 2025
 */

@Service
@RequiredArgsConstructor
public class INCommonService {
	private final INCommonDao dao;

	@Transactional
	public List<Map<String, Object>> itemStockQty(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = new ArrayList<>();
		for (Map data : request) {
			data = dao.itemStockQty(data);
			response.add(data);
		}
		return response;
	}

}
