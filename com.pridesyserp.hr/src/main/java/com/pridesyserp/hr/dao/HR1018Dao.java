/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.HR1018Dto;

/**
 *
 * HR_1018_PAY_SALARY
 */
public interface HR1018Dao extends BaseDao {

    void saveSalary(HR1018Dto salaryData);

 

}
