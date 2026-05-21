package com.pridesyserp.gr.dao;

import java.util.List;
import java.util.Map;

/**
 *
 * @author masum
 */
public interface GR1404Dao extends BaseDao {

    public List<Map<String, Object>> getSampleRegister(Map<String, Object> params);

}
