/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.HR1062Dto;
import com.pridesyserp.hr.jpa.entity.HrSchedulepol;
import java.util.Map;

/**
 *
 * HR_1062 Roster Status
 */
public interface HR1062Dao extends BaseDao {

    HrSchedulepol saveschedulePool(HrSchedulepol masterList);

    HrSchedulepol updateschedulePool(HrSchedulepol masterList);
    
     HR1062Dto saveTemData1(HR1062Dto comDto);
     
     void temDataDelete();
     
  Map saveTemData (String  empList);

}
