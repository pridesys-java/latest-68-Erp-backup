/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import java.util.Map;

/**
 *
 * HR_1003 Rules Setup 
 */
public interface HR1003Dao extends BaseDao {

   Map processRuleSetup(String tableName, String jobTitleListNo, Long jobTitleNo);

}


