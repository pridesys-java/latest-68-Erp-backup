/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrIncrement;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface HR1099Dao extends BaseDao {

   Map processIncrementInsert(HrIncrement data);

  Map processPostInsert(HrIncrement data);

  Map processPreDelete(HrIncrement data);

  Map processPostDelete(HrIncrement data);
  
  Map processApplyDdefIncrement(HrIncrement data);
  
  Map processMassDelete(HrIncrement data);
}
