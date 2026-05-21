/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.CostCenter;
import com.pridesyserp.ac.model.CostCompany;
import com.pridesyserp.ac.model.CostModule;
import java.util.List;
import java.util.Map;

/**
 *
 * @author LENOVO
 */

public interface AC1013Dao extends BaseDao {

    String CostCenterDelete(String costNo);

    CostCenter saveCostCenter(CostCenter data);

    CostCompany saveCostCompany(CostCompany data);

    CostModule saveCostModule(CostModule data);
   List getCostCenter(CostCenter data);
}
