/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrBillAllowDedDtl;
import com.pridesyserp.hr.jpa.entity.HrBillAllowDedMst;
import com.pridesyserp.hr.jpa.entity.HrPension;

/**
 *
 * @author Asif Ahmed on April 21, 2022
 */
public interface HR1204Dao extends BaseDao {

public boolean deleteByData(HrBillAllowDedMst data);
public boolean deleteByDtlData(HrBillAllowDedDtl data);

}
