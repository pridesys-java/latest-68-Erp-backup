/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.dao;

import com.pridesyserp.sl.jpa.entity.SlPi;

import java.util.List;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface SL1011Dao extends BaseDao {

	List<Map> saveApproveFlag(List<SlPi> master);

	List<Map> saveCreateAmendent(List<SlPi> master);

	Map<String, Object> convertToActualPi(List<Map<String, Object>> request);

	String getPiId(SlPi master);

	void slpiPostInsert(SlPi master);

	Map sl1011PiPreInsert(Map<String, Object> request);

	Map sl1011PiPreUpdate(Map<String, Object> request);

	Map sl1011PiPreDelete(Map<String, Object> request);

	Map sl1011PiDtlPreInsert(Map<String, Object> data);

	Map sl1011PiDtlPreUpdate(Map<String, Object> data);

	Map sl1011PiDtlPreDelete(Map<String, Object> data);
}
