/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;


import com.pridesyserp.ac.model.Chart;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface AC1034Dao extends BaseDao {
    List<Chart> saveChartOfAccount(List<Chart> chartList);

 
}
