/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrEmp1208;
import com.pridesyserp.hr.jpa.entity.HrSpAward;
import java.util.List;
import java.util.Map;

/**
 *
 * @author masum
 */
public interface HR1208Dao extends BaseDao {

    List<Map<String, Object>> generatedSpecialAward(List<HrEmp1208> dataList);

    List<Map<String, Object>> deleteSpecialAward(List<HrSpAward> dataList);

    List<Map<String, Object>> updateSpecialAward(List<HrSpAward> dataList);

}
