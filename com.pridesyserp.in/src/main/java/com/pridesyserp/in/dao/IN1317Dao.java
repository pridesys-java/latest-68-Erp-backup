package com.pridesyserp.in.dao;


import com.pridesyserp.core.model.AppResponse;

/**
 *
 * @author masum
 */
public interface IN1317Dao extends BaseDao {

    AppResponse removeDtl(long TRNDTLADJ_NO);
    AppResponse removeMaster(long TRNADJ_NO);

}
