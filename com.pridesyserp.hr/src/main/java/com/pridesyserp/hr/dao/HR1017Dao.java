/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import com.pridesyserp.core.model.User;
import com.pridesyserp.hr.dto.HR1017Dto;

/**
 *
 * Salary Process
 */
public interface HR1017Dao extends BaseDao {
    HR1017Dto saveSalaryProcess(HR1017Dto salaryProcess, User user);
    HR1017Dto removeSalary(HR1017Dto salaryData);
    
}
