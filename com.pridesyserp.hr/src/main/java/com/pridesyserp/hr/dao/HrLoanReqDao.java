package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrLoanadvreq;
import java.util.List;
import java.util.Map;

/**
 *
 * @author rajuan
 */
public interface HrLoanReqDao extends BaseDao {

    public List funcFilterEmp();

    public List funcFilterElement();

    public List funcFilterLoanid(Map<String, Object> params);

    public List funcFilterApprovedBy();

    public List funcFilterApproved();

    public List funcBasicLoanAdvanceReq(Map<String, Object> params);

    public List funcGetEmployees(Map<String, Object> params);

    public List funcLoanAdvanceElement(Map<String, Object> params);

    public List funcLoanAdvanceReq(Map<String, Object> params);

    public List funcLoanAdvance(Map<String, Object> params);

    public List funcLoanAdvanceOther(Map<String, Object> params);

    public List funcLoanAdvanceReqApproval(Map<String, Object> params);

    public List funcGetTemplates(Map<String, Object> params);

    public List funcGetLoanAdvElement(Map<String, Object> params);

    public Map<String, Object> findEmployeeDataByEmpNo(Long emp);

    public Map<String, Object> saveOtpInfo(Map<String, Object> data);

    public String verifyOTP(Map<String, Object> data);

    public String sendOtp(Map<String, Object> data);

    public Long reSendOtp(Map<String, Object> data);

    public String getLoadADVReqID(HrLoanadvreq master);

    public List funcGetLoanCategoryList(Map<String, Object> params);

    public List funcCallReport(Long type);

    public List funcGetGrantorList(Map<String, Object> params);

    public Map saveFile(Map<String, Object> params, String refType);

    public Map getFile(String fileId, String refType);

    public List getFiles(String refTypeId, String refId, String refType);

    public void deleteFile(String fileId);

    public List funcGetDocSetupList(Map<String, Object> params);

    public List funcGetDocStatusList(Map<String, Object> params);

    public String subUnsubLoanReq(Map<String, Object> data);

    public String appRpturlDynamic(Map<String, Object> data);

}
