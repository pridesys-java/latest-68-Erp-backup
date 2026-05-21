/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrSpeallded;

import java.util.List;
import java.util.Map;

/**
 *
 * HR_1011 Special Allowance And Dedication 
 */
public interface HR1011Dao extends BaseDao {

	HrSpeallded getCopyOne(HrSpeallded splAdd);
//   void processCopy2(HrSpeallded splAdd);
   Map procGEtExcelSheetData(HrSpeallded data);

}
