package com.pridesyserp.gr.dao;

import java.util.List;
import java.util.Map;

/**
 *
 * @author masum
 */
public interface GR1710Dao extends BaseDao {

    public List<Map<String, Object>> getProductionPlanRegister(Map<String, Object> params);
    public List<Map<String, Object>> getPoDetails(Map<String, Object> params);

}
