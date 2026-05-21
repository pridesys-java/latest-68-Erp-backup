package com.pridesyserp.in.dao;



import com.pridesyserp.in.jpa.entity.InReq;
import java.util.Map;

/**
 *
 * @author rajuanul
 */
public interface IN1310Dao extends BaseDao {

    Map procApproved(InReq master);

    Map procrCreateForwardedReq(InReq master);
    
    String getPkId(String submenu, String keyVal);
    
    Map procSubmitReqDao(Map<String, Object> data);
    
    Map procPostInsert(Map<String, Object> data);
    
    public boolean checkIfChildExist(Map<String, Object> data);

}
