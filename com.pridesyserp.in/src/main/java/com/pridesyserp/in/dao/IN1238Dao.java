/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import java.util.Map;

/**
 * @author Md. Meher Dewan on 15 September 2025
 */

public interface IN1238Dao extends BaseDao {

	String getIn1238Id(Map<String, Object> request);

	Map loadDtlPreInsert(Map<String, Object> request);

	Map loadDtlPreUpdate(Map<String, Object> request);
}
