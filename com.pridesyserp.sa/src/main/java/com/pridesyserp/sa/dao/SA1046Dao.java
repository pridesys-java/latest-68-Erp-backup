
package com.pridesyserp.sa.dao;

import com.pridesyserp.sa.jpa.entity.SaAppset;
import java.util.Map;

/**
 *
 * @author rajuan
 */
public interface SA1046Dao extends BaseDao{
    
    Map procCreateBu(SaAppset master);
    
}
