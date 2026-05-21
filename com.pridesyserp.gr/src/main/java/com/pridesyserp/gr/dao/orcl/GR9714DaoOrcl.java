/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.gr.dao.GR9714Dao;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Md. Meher Dewan
 */

@Repository
public class GR9714DaoOrcl implements GR9714Dao {

	@Autowired
	SpRepo spRepo;

	@Override
	public List<Map<String, Object>> getSewingProduction(Map<String, Object> params) {
		List<Map<String, Object>> list = spRepo.callFunctionForList("FG_GR9714_SEWING_PRODUCTION", params);
		return list;
	}

}