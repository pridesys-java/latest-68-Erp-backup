/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.HR1139Dto;
import java.util.Map;

/**
 *
 * @author LENOVO
 */

public interface HR1139Dao extends BaseDao {

 String incrementDelete(Long incrementNo);
 Map processPreDelete(HR1139Dto data);
 Map processPostDelete(HR1139Dto data);
 
 HR1139Dto processApplyDeffIncrement(HR1139Dto data);
}

