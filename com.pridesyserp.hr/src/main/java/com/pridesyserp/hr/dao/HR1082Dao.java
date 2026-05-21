/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.HrConfigDto;
import java.util.Map;
import org.springframework.stereotype.Repository;

/**
 *
 * HR_1082 Configuration
 */
@Repository
public interface HR1082Dao extends BaseDao {

 HrConfigDto saveConig(HrConfigDto configDto);
 HrConfigDto updateEmpType(HrConfigDto configDto);
 
 Map processShiftEndDate(Long shiftNo);
}

