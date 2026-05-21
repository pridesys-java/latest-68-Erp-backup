package com.pridesyserp.in.dao;

import com.pridesyserp.in.jpa.entity.InPurreqdtl;
import com.pridesyserp.in.jpa.entity.InReq;
import java.util.Map;

/**
 *
 * @author rajuanul
 */
public interface IN1285Dao extends BaseDao {

    Map procGetTaskList(InReq master);

    Map procrReqStatusUpdate(InReq master);

    Map getItemQtyList(InPurreqdtl master);

}
