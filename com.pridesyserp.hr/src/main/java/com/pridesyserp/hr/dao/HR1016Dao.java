/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.HR1016Dto;
import com.pridesyserp.hr.jpa.entity.HrEmppayroll;
import java.util.List;
import java.util.Map;

/**
 *
 * HR_1016 Employee Wise Payroll
 */
public interface HR1016Dao extends BaseDao {

 public Map processPayrollSetup(HR1016Dto data);
  List<HrEmppayroll> getActualAmt(List<HrEmppayroll> masterList);
  List<HR1016Dto> processEmpPayrollUpdate(List<HR1016Dto> masterList);
  public Map SalaryBenefit(HR1016Dto data);
  public Map SalaryBenefitRemove(HR1016Dto data);
  public List<HR1016Dto> processEmpPayrollDtlUpdate(List<HR1016Dto> masterList);
 String updateBasicAmount(Double amt, Double cashAmt, Long cashRatio, Double chequeamt,
            Long chequeRatio, Long empPayrollNo);
}
