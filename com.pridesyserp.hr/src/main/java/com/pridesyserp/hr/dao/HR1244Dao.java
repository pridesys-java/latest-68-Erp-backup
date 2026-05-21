/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrPrlApp;

/**
 *
 * @author Asif Ahmed on August 30, 2022
 */
public interface HR1244Dao extends BaseDao {

  String getPrlAppNo(HrPrlApp master);
 
}
