/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sa.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sa.jpa.entity.SaRole;
import com.pridesyserp.sa.jpa.entity.SaUserLoginpriv;
import com.pridesyserp.sa.jpa.repo.SaRoleRepo;
import com.pridesyserp.sa.jpa.repo.SaRoledtlRepo;
import com.pridesyserp.sa.jpa.repo.SaUserLoginprivRepo;

import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pridesyserp.sa.dao.SA1008Dao;
import com.pridesyserp.sa.dto.Sa1008Dto;
import java.util.List;

/**
 *
 * @author LENOVO
 */
@Service
public class SA1008Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;

	@Autowired
	SA1008Dao dao;

	@Autowired
	SaUserLoginprivRepo saUserLoginprivRepo;

	@Transactional
	public List<Sa1008Dto> userPrivilege(List<Sa1008Dto> data) {
		for (Sa1008Dto master : data) {

			Map result = dao.userPrivilege(master);
			master.P_OUT_CODE = result.get("P_OUT_CODE").toString();
			master.P_OUT_MESSAGE = result.get("P_OUT_MESSAGE").toString();

		}
		return data;
	}

	@Transactional
	public List<Sa1008Dto> grantPrivilege(List<Sa1008Dto> data) {
		for (Sa1008Dto master : data) {

			Map result = dao.grantPrivilege(master);
			master.P_OUT_CODE = result.get("P_OUT_CODE").toString();
			master.P_OUT_MESSAGE = result.get("P_OUT_MESSAGE").toString();

		}
		return data;
	}

	@Transactional
	public List<Sa1008Dto> changePassword(List<Sa1008Dto> data) {

		for (Sa1008Dto master : data) {

			Map result = dao.changePassword(master);
			master.P_OUT_CODE = result.get("P_OUT_CODE").toString();
			master.P_OUT_MESSAGE = result.get("P_OUT_MESSAGE").toString();

		}
		return data;
	}

	@Transactional
	public List<SaUserLoginpriv> loginPrivilege(List<SaUserLoginpriv> dataList) {
		for (SaUserLoginpriv master : dataList) {

			modelService.bindAccessInfoWithNoWhenInsert(master);
			if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
				saUserLoginprivRepo.deleteById(master.pickNo());
			} else {
				master = modelService.save(saUserLoginprivRepo, master);
			}

		}

		return dataList;

	}

}
