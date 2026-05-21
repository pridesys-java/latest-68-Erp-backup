/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.gr.dao;

import com.pridesyserp.gr.jpa.entity.GrImport;
import java.util.List;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface GR1808Dao extends BaseDao {

    public List<Map<String, Object>> getShipmentClearing(Map<String, Object> params);

    public int updateShipmentClearing(Map<String, Object> params);

    public List<Map<String, Object>> shipmentDetails(Map<String, Object> params);

    public int removeLogistic(Map<String, Object> params);

    public List<Map<String, Object>> getCommentDetails(Map<String, Object> params);
}

