package com.pridesyserp.in.dao;


import com.pridesyserp.in.jpa.entity.InTrndtl;
import java.util.List;
import java.util.Map;

/**
 *
 * @author rajuanul
 */
public interface IN1315Dao extends BaseDao {

    Map save(Map<String, Object> params);
    
    void saveDtl(Map<String, Object> params);

}
