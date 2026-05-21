/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrOtemp;
import com.pridesyserp.hr.jpa.entity.HrOtreq;

/**
 *
 * HR_1100 Over Time requisition
 */
public interface HR1100Dao extends BaseDao {

	HrOtreq processOtEmp(HrOtreq hrotReq);

	HrOtemp saveAddAllEmployee(HrOtemp hrOtemp);

	HrOtemp saveAddAllEmp(HrOtemp hrOtemp);

	Long getNextStatusNo(HrOtreq master);

	String getOtReqId(HrOtreq master);

}