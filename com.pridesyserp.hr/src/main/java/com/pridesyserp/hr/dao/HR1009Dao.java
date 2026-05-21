/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.HrConfigDto;

public interface HR1009Dao extends BaseDao {
	void hr1009ShiftEnddateUpd(Long sHIFT_NO);

	HrConfigDto saveConig(HrConfigDto configDto);
}
