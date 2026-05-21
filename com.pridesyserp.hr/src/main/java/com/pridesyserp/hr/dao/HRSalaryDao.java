/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.HRSalaryDto;
import java.util.Map;

/**
 *
 * Salary Process
 */
public interface HRSalaryDao extends BaseDao {
    public Map saveSalaryProcess(HRSalaryDto dataList);
    void removeSalary(HRSalaryDto salaryData);
    
}
