/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.service;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pridesyserp.gr.dao.GR9714Dao;

/**
 *
 * @author Md. Meher Dewan
 */

@Service
public class GR9714Service {

	@Autowired
	GR9714Dao dao;

	public List<Map<String, Object>> getSewingProduction(Map<String, Object> params) {
		List<Map<String, Object>> list = dao.getSewingProduction(params);
		return list;

	}
}
