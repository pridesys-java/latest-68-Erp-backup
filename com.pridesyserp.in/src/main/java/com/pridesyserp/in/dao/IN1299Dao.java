package com.pridesyserp.in.dao;

import java.util.Map;

/**
 *
 * @author rajuan
 */
public interface IN1299Dao extends BaseDao {

    Map procMainSubmit(Map<String, Object> data);

    void procPostInsert(Map<String, Object> data);

    public boolean checkIfChildExist(Map<String, Object> data);

}
