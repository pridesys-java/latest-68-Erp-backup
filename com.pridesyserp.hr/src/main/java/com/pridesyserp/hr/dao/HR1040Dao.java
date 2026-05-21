/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.Hr1040Dto;


/**
 *
 * HR_1040 Warning
 */

public interface HR1040Dao extends BaseDao {

 Hr1040Dto saveFaultManagement(Hr1040Dto faultManagement);
}
