
package com.pridesyserp.in.dao;

import com.pridesyserp.in.jpa.entity.InTrndtl;
import java.util.Map;

/**
 *
 * @author rajuan
 */
public interface IN1026Dao extends BaseDao{
    
    Map procDataDelete(InTrndtl dtlTrn);
    InTrndtl prSourceStockQtyChk(InTrndtl master);
    
}
