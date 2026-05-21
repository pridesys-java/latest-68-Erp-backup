/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ba.dao;

import java.util.List;

/**
 *
 * @author LENOVO
 */
public interface PRDao extends BaseDao{
    List getMonthlyWeavingProduction(String startDate, String endDate, Long companyNo);
}
