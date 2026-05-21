
package com.pridesyserp.hr.dao;

import java.util.Map;

/**
 *
 * @author rajuan
 */
public interface HR1190Dao extends BaseDao{

    public Map procHodAccept(Map<String, Object> data);

    public Map procHodReject(Map<String, Object> data);

}
