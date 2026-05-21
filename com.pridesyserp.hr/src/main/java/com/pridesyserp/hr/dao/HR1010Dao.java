/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrLeavepol;
import java.util.List;
import java.util.Map;

/**
 *
 * HR_1010 Policies
 */
public interface HR1010Dao extends BaseDao {

    List<HrLeavepol> processApplyRule(List<HrLeavepol> dataList);
    void processApply(HrLeavepol hrLeavepol);
    Map saveTempAttnMatch(Map<String, Object> data);

}
