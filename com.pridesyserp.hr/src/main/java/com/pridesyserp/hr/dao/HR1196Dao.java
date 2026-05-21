/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrAttendance;
import com.pridesyserp.hr.jpa.entity.HrPrlApp;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface HR1196Dao extends BaseDao {

  String getPrlAppNo(HrPrlApp master);
 
}
