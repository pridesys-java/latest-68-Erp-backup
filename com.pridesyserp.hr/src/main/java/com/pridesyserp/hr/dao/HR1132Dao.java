/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;


import java.util.Map;

/**
 *
 *  HR_1132  Mobile Allowance Process
 */
public interface HR1132Dao extends BaseDao {

 Map processMobileAllow(Map<String, Object> data);
 Map saveTempAttnMatch(Map<String, Object> data);
}
