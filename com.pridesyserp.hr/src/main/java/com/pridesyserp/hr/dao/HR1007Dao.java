/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.HR1007Dto;
import com.pridesyserp.hr.jpa.entity.HrLoanadv;
import java.util.Map;

/**
 *
 * HR_1007 loan /Advance 
 */
public interface HR1007Dao extends BaseDao {

    Map createInstalment(HR1007Dto data);
    Map closeCalculation(HR1007Dto data);
    Map closeCalculationPrl(HR1007Dto data);

}
