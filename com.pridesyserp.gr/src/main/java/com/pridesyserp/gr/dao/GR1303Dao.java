/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.dao;

import java.util.Map;

import com.pridesyserp.gr.jpa.entity.GrOrder;

/**
 * @author Md. Meher Dewan on 7th April 2026
 */

public interface GR1303Dao extends BaseDao {

	void gr1303OrderColorSizeUpdate(Map<String, Object> request);

	Map gr1303AutoOurRefGenerate(Map<String, Object> request, GrOrder master);

}
