/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import java.util.List;
import java.util.Map;

import com.pridesyserp.in.jpa.entity.InCs;

public interface IN1204Dao extends BaseDao {

	List<Map<String, Object>> getIn1204CsdtlList(Map<String, Object> param);

	String getCsId(InCs cs);
}
