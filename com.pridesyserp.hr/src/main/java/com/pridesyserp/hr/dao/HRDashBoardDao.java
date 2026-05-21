/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.HRDashBoard;
import java.util.List;

/**
 *
 * @author LENOVO
 */
public interface HRDashBoardDao extends BaseDao {

   List funcGetTotalEmp(HRDashBoard data);
    List funcGetAbsent(HRDashBoard data);
    List funcGetProfessionalIncrement (HRDashBoard data);
    List funcGetWeeklyOTHour(HRDashBoard data);
    List funcGetManPowerStrength (HRDashBoard data);

  
}
