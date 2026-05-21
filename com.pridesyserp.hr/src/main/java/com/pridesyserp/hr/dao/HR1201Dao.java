/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrElementException;
import com.pridesyserp.hr.jpa.entity.HrPension;

/**
 *
 * @author Asif Ahmed on April 18, 2022
 */
public interface HR1201Dao extends BaseDao {

    String getPrlAppNo(HrPension master);

}
