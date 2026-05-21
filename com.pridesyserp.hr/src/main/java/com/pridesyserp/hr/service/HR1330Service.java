/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.hr.dao.HR1330Dao;
import com.pridesyserp.hr.dto.HR1330Dto;
import lombok.RequiredArgsConstructor;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class HR1330Service {
	private final HR1330Dao dao;

	public List<HR1330Dto> saveSalary(List<HR1330Dto> dataList) {
		for (HR1330Dto salaryData : dataList) {
			dao.saveSalary(salaryData);
		}
		return dataList;
	}

}
