/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao;

import java.util.List;
import java.util.Map;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrIncrement;

public interface HR1305Dao extends BaseDao {

	AppResponse saveIncrement(List<HrIncrement> dataList);

	AppResponse calcMassIncrement(List<HrIncrement> data);

	AppResponse incrementMassValCheck(List<Map<String, Object>> data);

}
