/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrElementException;

/**
 *
 * @author Asif Ahmed on April 07, 2022
 */
public interface HR1179Dao extends BaseDao {

  String getPrlAppNo(HrElementException master);
 
}
