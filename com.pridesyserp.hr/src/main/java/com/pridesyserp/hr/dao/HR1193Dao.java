
package com.pridesyserp.hr.dao;

import java.util.Map;

/**
 *
 * @author rajuan
 */
public interface HR1193Dao extends BaseDao{

    public Map procApprove(Map<String, Object> data);

    public Map procSendToApproval(Map<String, Object> data);
    
}
