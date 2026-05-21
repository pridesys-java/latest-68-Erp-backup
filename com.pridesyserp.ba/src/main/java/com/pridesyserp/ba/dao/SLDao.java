/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ba.dao;

import java.util.List;

/**
 *
 * @author AZIZ
 */
public interface SLDao extends BaseDao{
    List getTopCustomer(String startDate, String endDate, Long companyNo, String rank);
    List getTopProduct(String startDate, String endDate, Long companyNo, String rank);
    List getTopSalesPersonByOrder(String startDate, String endDate, Long companyNo, String rank);
    List getTopSalesPersonByDc(String startDate, String endDate, Long companyNo);
    List getDeliveryAmountByOrder(String startDate, String endDate, Long companyNo);
}
