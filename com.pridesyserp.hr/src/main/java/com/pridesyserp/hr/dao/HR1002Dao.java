/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.HR_EmpImgDto;
import com.pridesyserp.hr.jpa.entity.HrEmp;
import java.util.Map;

/**
 *
 * HR_1002 Personnel Info.
 */

public interface HR1002Dao extends BaseDao {

    Map deleteEmpPermanent(Long empNo);

    HrEmp saveReporting(HrEmp data);

    HR_EmpImgDto saveEmpImage(HR_EmpImgDto emp);

    Map procIncUpdPolEmp(HrEmp data);

    HrEmp procGenerateCardNo(HrEmp data);

    HrEmp getCardNo(HrEmp data);
    
    Map updateBankAccNoExcel(Map<String, Object> data);
    
}
