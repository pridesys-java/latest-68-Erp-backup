/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao;

import java.util.List;
import java.util.Map;

public interface HR1173Dao extends BaseDao {

	Map saveHrEmpPayrollSetup(List<Map<String, Object>> param);

	Map savePayrollDtlUpdIns(List<Map<String, Object>> data);
}
