/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ba.dao;

import java.sql.Date;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Repository;


@Repository
public interface ACDao extends BaseDao {

   List getPayReceiveGraph(String periodDate,Long companyNO, Long sessionID);
   List getMonthlyPurchase (String startDate, String endDate, Long compnayNo);
   List getMonthlySales(String startDate, String endDate, Long compnayNo);
    
}