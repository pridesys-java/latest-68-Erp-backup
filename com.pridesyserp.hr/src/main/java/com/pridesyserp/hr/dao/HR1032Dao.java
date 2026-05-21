/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.HR1139Dto;
import com.pridesyserp.hr.jpa.entity.HrIncrement;
import java.util.Map;

/**
 *
 * Increment HR_1032
 */
public interface HR1032Dao extends BaseDao {

    HrIncrement saveIncrement(HrIncrement master);

    Map processPostDelete(HR1139Dto data);

    Map proceDelete(HR1139Dto data);

   HR1139Dto  processApplyDefIncrement(HR1139Dto data,String date);

    HR1139Dto processApplyIncrement(HR1139Dto masterList);

    HR1139Dto processMassDelete(HR1139Dto data);

    HR1139Dto procDelete(HR1139Dto data);

    HR1139Dto getIncrementList(HR1139Dto data);

    HrIncrement saveremoveIncrement(HrIncrement master);

    String incrementDelete(Long incrementNo);

}
