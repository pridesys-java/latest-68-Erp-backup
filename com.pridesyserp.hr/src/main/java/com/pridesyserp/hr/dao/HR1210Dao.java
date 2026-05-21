/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrEmpTaxreturn;
import java.util.Map;

/**
 *
 * @author Asif Ahmed on April 9th, 2022
 */
public interface HR1210Dao extends BaseDao {

    Map procPostInsert(HrEmpTaxreturn data);

}
