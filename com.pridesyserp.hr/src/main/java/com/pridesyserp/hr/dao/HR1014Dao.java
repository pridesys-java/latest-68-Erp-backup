/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao;

import java.util.List;
import java.util.Map;

import com.pridesyserp.hr.jpa.entity.HrLeavetran;

/**
 *
 * HR_1013 Leave Application
 */
public interface HR1014Dao extends BaseDao {

	Map<String, Object> updateLeaveStatus(List<HrLeavetran> hrLeaveTran);
}
