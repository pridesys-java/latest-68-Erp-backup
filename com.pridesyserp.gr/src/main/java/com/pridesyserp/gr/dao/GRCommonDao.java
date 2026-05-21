/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.dao;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Shahad Al Alam
 */
public interface GRCommonDao extends BaseDao {
    public List<Map<String, Object>> getOurRefByBuyer(Map<String, Object> params);

}
