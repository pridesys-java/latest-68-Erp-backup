package com.pridesyserp.hr.dao;
 
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author sarker
 */
public interface BanglaTemplateDao {

    public List<Map<String, Object>> hrEditorSource(Map<String, Object> params);

    public List<Map<String, Object>> hrEditorSourceInfo(Map<String, Object> params);

    public JSONArray hrEditorSourceInfoType(String sourceNo, String sessionNo);

    public List<Map<String, Object>> hrEditorFakeUserInfo(Map<String, Object> params);

    public List<Map<String, Object>> hrEditorTemplateList(Map<String, Object> params);

    public List<Map<String, Object>> hrEditorTemplateByNo(Map<String, Object> params);

    public Map<String, Object> hrEditorInsertTemplate(String templateName, String sourceNo, String descr, String shareType, String selectedUsers, String templateBody, String userNo, String companyNo);

    public Map<String, Object> hrEditorUpdateTemplate(String templateNo, String descr, String shareType, String selectedUsers, String templateBody, String userNo, String companyNo);

    public void deactivateEditorTemplate(Map<String, Object> params);

    public JSONArray getTemplateParams(String sourceName, String empNo);

    public JSONArray getTemplateParams(
            String companyNo,
            String sourceName,
            String empNo,
            String businessUnitNo,
            String gradeNo,
            String shiftNo,
            String employeeTypeNo,
            String hrTypeNo,
            String jobTypeNo,
            String lineNo,
            String jobTitleNo,
            String jobLocationNo,
            String joinStartDate,
            String joinEndDate,
            String trnStartDate,
            String trnEndDate,
            String durationOperator,
            String durationYear,
            String durationMonth,
            String durationDay,
            String durationDate);

    public JSONObject getTemplateProps(String templateNo);

    public Map<String, Object> getHRTemplatePermission(Map<String, Object> params);

    public JSONObject getSourcInfo(String sourceNo);

    public List<Map<String, Object>> getSourcInfoPrivilege(Map<String, Object> params);

    public Map<String, Object> getSourcInfoPrivilegeAdd(Map<String, Object> params);

    public Map<String, Object> getSourcInfoPrivilegeUpdate(Map<String, Object> params);

    public List<Map<String, Object>> getBusinessUnits();

    public List<Map<String, Object>> getGrades();

    public List<Map<String, Object>> getShifts();

    public List<Map<String, Object>> getEmployeeTypes();

    public List<Map<String, Object>> getHrTypes();

    public List<Map<String, Object>> getJobType();

    public List<Map<String, Object>> getLines();

    public List<Map<String, Object>> getJobTytles();

    public List<Map<String, Object>> getJoblocations();

    public List<Map<String, Object>> getEmployees(Map<String, Object> params);

}
