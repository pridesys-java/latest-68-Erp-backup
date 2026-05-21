package com.pridesyserp.gr.dao;

import java.util.List;
import java.util.Map;

/**
 *
 * @author masum
 */
public interface GR2701Dao extends BaseDao {

    public List<Map<String, Object>> getProductionPlan(Map<String, Object> params);

}
