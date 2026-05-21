/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.HR1013Dto;
import com.pridesyserp.hr.jpa.entity.HrFstran;
import java.util.Map;

/**
 * HR_1013 Leave Application
 */

public interface HR1046Dao extends BaseDao {

	HR1013Dto saveLeaveTran(HR1013Dto leaveTran);

	HR1013Dto saveFstran(HR1013Dto fsTran);

	void postInsertFstran(HrFstran fsTran);

	public Map periodBalance(HR1013Dto data);

	void hr1046PostInsert(HrFstran master);

	Map hr1046FsTranPreInser(Map<String, Object> request);
}
