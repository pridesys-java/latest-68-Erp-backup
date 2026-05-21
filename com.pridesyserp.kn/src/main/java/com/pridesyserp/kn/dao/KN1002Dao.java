package com.pridesyserp.kn.dao;

import com.pridesyserp.core.model.AppResponse;
import java.util.Map;

/**
 *
 * @author masum
 */

public interface KN1002Dao {

    public AppResponse insert(Map<String, Object> params);
    public AppResponse update(Map<String, Object> params);
    public AppResponse delete(Map<String, Object> params);

}
