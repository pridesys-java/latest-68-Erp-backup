/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrPolempMaster;
import java.sql.Date;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface HR1163Dao extends BaseDao {

  Map processSaveEmp(HrPolempMaster data);
  Map processAutoRoster(Long polEmpMasterNo, Date stDate, Date endDate, Long alertOption);

  
}
