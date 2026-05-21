package com.pridesyserp.gr.dao;

import java.util.List;
import java.util.Map;

/**
 *
 * @author masum
 */
public interface GrReportCommonDao extends BaseDao {

    public Map<String, Object> getSampleRequisitionDetails(String id);

    public List<Map<String, Object>> getSizeInfo(String id);

    public List<Map<String, Object>> getTrimInfo(String id);

    public List<Map<String, Object>> getBuyers();
    
    public List<Map<String, Object>> getLinesByCompany( Map<String, Object> params);
    
    

}
