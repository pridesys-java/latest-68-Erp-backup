package com.pridesyserp.hr.service;
 
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ReportService;  
import com.pridesyserp.hr.dao.BanglaTemplateDao;
import com.pridesyserp.hr.report.utils.HtmlGenerator;
import com.pridesyserp.hr.report.utils.PDFGenerater;
import com.pridesyserp.hr.report.utils.SourceHashMap;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;
import com.itextpdf.text.DocumentException; 
import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author sarker
 */
@Service
public class BanglaTemplateService {

    Logger logger = LoggerFactory.getLogger(BanglaTemplateService.class);

    @Autowired
    AuthService authService;

    @Autowired
    private BanglaTemplateDao banglaEditorDao;
 
    @Autowired
    private CommonService commonService;
    
    @Autowired
    private ReportService reportService;
    
    @Transactional
    public AppResponse hrEditorSource(Map<String, Object> params) {
        logger.debug("REQUEST RECEIVED FOR : HR_1116");

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            List<Map<String, Object>> rows = banglaEditorDao.hrEditorSource(params);
            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, rows);
                result.put(KEY.META_DATA, commonService.getMenu("HR_1116"));
            } catch (Exception ex) {
                logger.info("JSON_EXCEPTION " + ex.getMessage());
            }
            return AppResponse.build(HttpStatus.CREATED).body(result).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {
            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }

    }

    @Transactional
    public AppResponse getHREditorSourceInfo(@RequestBody Map<String, Object> params) {
        logger.debug("REQUEST RECEIVED FOR : HR_1116");

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            List<Map<String, Object>> rows = banglaEditorDao.hrEditorSourceInfo(params);
            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, rows);
                result.put(KEY.META_DATA, commonService.getMenu("HR_1116"));
            } catch (Exception ex) {
                throw new Exception("JSON_EXCEPTION", ex);
            }
            return AppResponse.build(HttpStatus.OK).body(result).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {
            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }

    @Transactional
    public AppResponse getTemplateList() {
        logger.debug("REQUEST RECEIVED FOR : HR_1116");

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("USER_NO", authService.getUser().getUSER_NO());

            List<Map<String, Object>> rows = banglaEditorDao.hrEditorTemplateList(params);
            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, rows);
                result.put(KEY.META_DATA, commonService.getMenu("HR_1116"));
            } catch (Exception ex) {
                throw new Exception("JSON_EXCEPTION", ex);
            }
            return AppResponse.build(HttpStatus.OK).body(result).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {

            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
 
    public AppResponse checkPermission(@RequestBody Map<String, Object> params) {
        logger.debug("PERMISSION CHECKED FOR : HR_1116");

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            params.put("COMPANY_NO", authService.getCompanyNo());
            params.put("USER_NO", authService.getUserNo());

            Map<String, Object> rowCount = banglaEditorDao.getHRTemplatePermission(params);
            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, rowCount);
            } catch (Exception ex) {
                throw new Exception("JSON_EXCEPTION", ex);
            }
            return AppResponse.build(HttpStatus.OK).body(result).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {

            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
 
    public AppResponse getTemplateByNo(@RequestBody Map<String, Object> params) {
        logger.debug("REQUEST RECEIVED FOR : HR_1116");

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            List<Map<String, Object>> rows = banglaEditorDao.hrEditorTemplateByNo(params);
            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, rows);
                result.put(KEY.META_DATA, commonService.getMenu("HR_1116"));
            } catch (Exception ex) {
                throw new Exception("JSON_EXCEPTION", ex);
            }
            return AppResponse.build(HttpStatus.OK).body(result).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {

            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
 
    public AppResponse addTemplate(@RequestParam(KEY.TEMPLATE_NAME) String templateName,
            @RequestParam(KEY.SOURCE_NO) String sourceNo,
            @RequestParam(KEY.DESCR) String descr,
            @RequestParam(KEY.SHARE_TYPE) String shareType,
            @RequestParam(KEY.SELECTED_USERS) String selectedUsers,
            @RequestParam(KEY.TEMPLATE_BODY) String templateBody,
            @RequestParam(KEY.USER_NO) String userNo,
            @RequestParam(KEY.COMPANY_NO) String companyNo) {
        logger.debug("REQUEST RECEIVED FOR : HR_1116");

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            Map<String, Object> rowCount = banglaEditorDao.hrEditorInsertTemplate(templateName, sourceNo,
                    descr, shareType, selectedUsers, templateBody, userNo, companyNo);
            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, rowCount);
                result.put(KEY.META_DATA, commonService.getMenu("HR_1116"));
            } catch (Exception ex) {
                throw new Exception("JSON_EXCEPTION", ex);
            }
            return AppResponse.build(HttpStatus.OK).body(result).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {

            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
 
    public AppResponse updateTemplate(@RequestParam(KEY.TEMPLATE_NO) String templateNo,
            @RequestParam(KEY.DESCR) String descr,
            @RequestParam(KEY.SHARE_TYPE) String shareType,
            @RequestParam(KEY.SELECTED_USERS) String selectedUsers,
            @RequestParam(KEY.TEMPLATE_BODY) String templateBody,
            @RequestParam(KEY.USER_NO) String userNo,
            @RequestParam(KEY.COMPANY_NO) String companyNo) {
        logger.debug("REQUEST RECEIVED FOR : HR_1116");

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            Map<String, Object> rowCount = banglaEditorDao.hrEditorUpdateTemplate(templateNo, descr,
                    shareType, selectedUsers, templateBody, userNo, companyNo);
            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, rowCount);
                result.put(KEY.META_DATA, commonService.getMenu("HR_1116"));
            } catch (Exception ex) {
                throw new Exception("JSON_EXCEPTION", ex);
            }
            return AppResponse.build(HttpStatus.OK).body(result).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {

            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
 
    public AppResponse deactivateReportTemplate(@RequestBody Map<String, Object> params) {
        logger.debug("REQUEST RECEIVED FOR : HR_1116");

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            banglaEditorDao.deactivateEditorTemplate(params);

            return AppResponse.build(HttpStatus.OK).body("").message("EDITOR TEMPLATE DELETED SUCCESSFULLY");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {

            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
 
    public AppResponse getFakeUserInfo(@RequestBody Map<String, Object> params) {
        logger.debug("REQUEST RECEIVED FOR : HR_1116/fakeUserInfo");

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            List<Map<String, Object>> rows = banglaEditorDao.hrEditorFakeUserInfo(params);
            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, rows);
                result.put(KEY.META_DATA, commonService.getMenu("HR_1116"));
            } catch (Exception ex) {
                throw new Exception("JSON_EXCEPTION", ex);
            }
            return AppResponse.build(HttpStatus.OK).body(result).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {

            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
 
    public void getPDFFIle(
            @RequestParam(name = KEY.COMPANY_NO, defaultValue = "") String companyNo,
            @RequestParam(name = KEY.EMP_NO, defaultValue = "") String emoNo,
            @RequestParam(name = KEY.TEMPLATE_NO, defaultValue = "") String templateNo,
            @RequestParam(name = KEY.PAGE_TYPE, defaultValue = "A4") String pageType,
            @RequestParam(name = KEY.WITHOUT_HEADER, defaultValue = "false") Boolean withoutHeader,
            @RequestParam(name = KEY.WITHOUT_FOOTER, defaultValue = "false") Boolean withoutFooter,
            @RequestParam(name = KEY.WITHOUT_EMPID, defaultValue = "false") Boolean withoutEmpId,
            @RequestParam(name = KEY.WITHOUT_TAG, defaultValue = "false") Boolean withoutTag,
            @RequestParam(name = KEY.WITHOUT_DATE, defaultValue = "false") Boolean withoutDate,
            @RequestParam(name = KEY.BLANK_HEADER, defaultValue = "false") Boolean blankHeader,
            @RequestParam(name = KEY.HEADER_MARGIN, defaultValue = "2") float headerMargin,
            @RequestParam(name = KEY.BLANK_FOOTER, defaultValue = "false") Boolean blankFooter,
            @RequestParam(name = KEY.FOOTER_MARGIN, defaultValue = "2") float footerMargin,
            @RequestParam(name = KEY.USER_NO, defaultValue = "") String userNo,
            @RequestParam(name = KEY.BANGLA_FOOTER, defaultValue = "false") Boolean banglaFooter,
            HttpServletResponse response) throws DocumentException, IOException {
        logger.debug("REQUEST RECEIVED FOR : HR_1116/generate-report");

        long startTime = Calendar.getInstance().getTimeInMillis();

        PDFGenerater pdfGenerator = null;
        try {

            Map<String, Object> companyInfo = reportService.getCompanyInfo(companyNo);
            JSONObject templateProps = banglaEditorDao.getTemplateProps(templateNo);
            Map<String, Object> userProp = commonService.getUserId(userNo);
            String sourceNo = templateProps.get("SOURCE_NO").toString();
            String sourceName = banglaEditorDao.getSourcInfo(sourceNo).getString("SOURCE_NAME");
            JSONArray reportParms = banglaEditorDao.getTemplateParams(sourceName, emoNo);
            JSONArray sorceTypes = banglaEditorDao.hrEditorSourceInfoType(sourceNo, userNo);
            SourceHashMap myMap = new SourceHashMap();
            HashMap<String, String> myObjs = myMap.getSourceHashMap(sorceTypes);
            HtmlGenerator htmlGenerator = new HtmlGenerator(templateProps);
            List<String> htmls = htmlGenerator.generateHtml(reportParms, myObjs);

            String templateName = templateProps.has("TEMPLATE_NAME") ? templateProps.get("TEMPLATE_NAME").toString()
                    : "REPORT";
            String company_name = companyInfo.get(KEY.COMPANY_NAME).toString();
            String company_addr1 = companyInfo.get(KEY.COMPANY_ADDR1).toString();
            String company_addr2 = companyInfo.get(KEY.COMPANY_ADDR2).toString();
            String report_footer_1 = companyInfo.get(KEY.REP_FOOTER1).toString();
            String report_footer_2 = companyInfo.get(KEY.REP_FOOTER2).toString();
            String rep_footer_dev = companyInfo.get(KEY.REP_FOOTER_DEV).toString();
            String logo_url = companyInfo.get(KEY.COMPANY_LOGO).toString();

            String nls_erp_footer1 = companyInfo.get(KEY.NLS_REP_FOOTER1).toString();
            String nls_erp_footer2 = companyInfo.get(KEY.NLS_REP_FOOTER2).toString();

            String userId = userProp.get("INT_EMP_ID").toString();

            // pdfGenerator = new PDFGenerater(htmls, company_name, company_addr1,
            // company_addr2, report_footer_1, report_footer_2, rep_footer_dev, pageType,
            // logo_url, userId, withoutHeader, withoutFooter, withoutEmpId, withoutTag,
            // withoutDate, blankHeader, headerMargin, blankFooter, footerMargin);
            pdfGenerator = new PDFGenerater(htmls, company_name, company_addr1, company_addr2, report_footer_1,
                    report_footer_2, rep_footer_dev, pageType, logo_url, userId, withoutHeader, withoutFooter,
                    withoutEmpId, withoutTag, withoutDate, blankHeader, headerMargin, blankFooter, footerMargin,
                    nls_erp_footer1, nls_erp_footer2, banglaFooter);

            response.setStatus(HttpStatus.OK.value());
            response.setHeader("Content-Disposition",
                    "attachment; filename=" + templateName + ".pdf");
            response.getOutputStream().write(pdfGenerator.generatePDF(htmls.get(0)));

        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());

            response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
            response.setHeader("Content-Disposition", "application/json");
            response.getOutputStream().write(ex.getMessage().getBytes(StandardCharsets.UTF_8));

        } finally {

            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
 
    public void getPdfFiles(
            @RequestParam(name = KEY.COMPANY_NO, defaultValue = "") String companyNo,
            @RequestParam(name = KEY.EMP_NO, defaultValue = "") String empNo,
            @RequestParam(name = KEY.TEMPLATE_NO, defaultValue = "") String templateNo,
            @RequestParam(name = KEY.PAGE_TYPE, defaultValue = "A4") String pageType,
            @RequestParam(name = KEY.USER_NO, defaultValue = "") String userNo,
            @RequestParam(name = KEY.BUSINESS_UNIT_NO, defaultValue = "") String businessUnitNo,
            @RequestParam(name = KEY.GRADE_NO, defaultValue = "") String gradeNo,
            @RequestParam(name = KEY.SHIFT_NO, defaultValue = "") String shiftNo,
            @RequestParam(name = KEY.EMP_TYPE_NO, defaultValue = "") String employeeTypeNo,
            @RequestParam(name = KEY.HR_TYPE_NO, defaultValue = "") String hrTypeNo,
            @RequestParam(name = KEY.JOB_TYPE_NO, defaultValue = "") String jobTypeNo,
            @RequestParam(name = KEY.LINE_NO, defaultValue = "") String lineNo,
            @RequestParam(name = KEY.JOB_TITLE_NO, defaultValue = "") String jobTitleNo,
            @RequestParam(name = KEY.JOB_LOCATION_NO, defaultValue = "") String jobLocationNo,
            @RequestParam(name = KEY.JOIN_START_DATE, defaultValue = "") String joinStartDate,
            @RequestParam(name = KEY.JOIN_END_DATE, defaultValue = "") String joinEndDate,
            @RequestParam(name = KEY.TRN_START_DATE, defaultValue = "") String trnStartDate,
            @RequestParam(name = KEY.TRN_END_DATE, defaultValue = "") String trnEndDate,
            @RequestParam(name = KEY.DURATION_OPERATOR, defaultValue = "") String durationOperator,
            @RequestParam(name = KEY.DURATION_YEAR, defaultValue = "") String durationYear,
            @RequestParam(name = KEY.DURATION_MONTH, defaultValue = "") String durationMonth,
            @RequestParam(name = KEY.DURATION_DAY, defaultValue = "") String durationDay,
            @RequestParam(name = KEY.WITHOUT_HEADER, defaultValue = "false") Boolean withoutHeader,
            @RequestParam(name = KEY.WITHOUT_FOOTER, defaultValue = "false") Boolean withoutFooter,
            @RequestParam(name = KEY.WITHOUT_EMPID, defaultValue = "false") Boolean withoutEmpId,
            @RequestParam(name = KEY.WITHOUT_TAG, defaultValue = "false") Boolean withoutTag,
            @RequestParam(name = KEY.WITHOUT_DATE, defaultValue = "false") Boolean withoutDate,
            @RequestParam(name = KEY.BLANK_HEADER, defaultValue = "false") Boolean blankHeader,
            @RequestParam(name = KEY.HEADER_MARGIN, defaultValue = "2") float headerMargin,
            @RequestParam(name = KEY.BLANK_FOOTER, defaultValue = "false") Boolean blankFooter,
            @RequestParam(name = KEY.FOOTER_MARGIN, defaultValue = "2") float footerMargin,
            @RequestParam(name = KEY.DURATION_DATE, defaultValue = "") String durationDate,
            @RequestParam(name = KEY.BANGLA_FOOTER, defaultValue = "false") Boolean banglaFooter,
            HttpServletResponse response) throws DocumentException, IOException {

        logger.debug("REQUEST RECEIVED FOR : HR_1116/html2pdf");

        long startTime = Calendar.getInstance().getTimeInMillis();

        PDFGenerater pdfGenerator = null;
        try {

            Map<String, Object> companyInfo = reportService.getCompanyInfo(companyNo);
            JSONObject templateProps = banglaEditorDao.getTemplateProps(templateNo);
            Map<String, Object> userProp = commonService.getUserId(userNo);
            String sourceNo = templateProps.get("SOURCE_NO").toString();
            String sourceName = banglaEditorDao.getSourcInfo(sourceNo).getString("SOURCE_NAME");
            JSONArray reportParms = banglaEditorDao.getTemplateParams(companyNo, sourceName, empNo,
                    businessUnitNo, gradeNo, shiftNo, employeeTypeNo, hrTypeNo, jobTypeNo, lineNo, jobTitleNo,
                    jobLocationNo, joinStartDate, joinEndDate, trnStartDate, trnEndDate, durationOperator, durationYear,
                    durationMonth, durationDay, durationDate);
            JSONArray sorceTypes = banglaEditorDao.hrEditorSourceInfoType(sourceNo, userNo);
            SourceHashMap myMap = new SourceHashMap();
            HashMap<String, String> myObjs = myMap.getSourceHashMap(sorceTypes);
            HtmlGenerator htmlGenerator = new HtmlGenerator(templateProps);
            List<String> generatedHtml = htmlGenerator.generateHtml(reportParms, myObjs);

            String templateName = templateProps.has("TEMPLATE_NAME") ? templateProps.get("TEMPLATE_NAME").toString()
                    : "REPORT";
            String company_name = companyInfo.get(KEY.COMPANY_NAME).toString();
            String company_addr1 = companyInfo.get(KEY.COMPANY_ADDR1).toString();
            String company_addr2 = companyInfo.get(KEY.COMPANY_ADDR2).toString();
            String report_footer_1 = companyInfo.get(KEY.REP_FOOTER1).toString();
            String report_footer_2 = companyInfo.get(KEY.REP_FOOTER2).toString();
            String rep_footer_dev = companyInfo.get(KEY.REP_FOOTER_DEV).toString();
            String logo_url = companyInfo.get(KEY.COMPANY_LOGO).toString();

            String nls_erp_footer1 = companyInfo.get(KEY.NLS_REP_FOOTER1).toString();
            String nls_erp_footer2 = companyInfo.get(KEY.NLS_REP_FOOTER2).toString();
            String userId = userProp.get("INT_EMP_ID").toString();

            // pdfGenerator = new PDFGenerater(generatedHtml, company_name, company_addr1,
            // company_addr2, report_footer_1, report_footer_2, rep_footer_dev, pageType,
            // logo_url, userId, withoutHeader, withoutFooter, withoutEmpId, withoutTag,
            // withoutDate, blankHeader, headerMargin, blankFooter, footerMargin);
            pdfGenerator = new PDFGenerater(generatedHtml, company_name, company_addr1, company_addr2,
                    report_footer_1, report_footer_2, rep_footer_dev, pageType, logo_url, userId, withoutHeader,
                    withoutFooter, withoutEmpId, withoutTag, withoutDate, blankHeader, headerMargin, blankFooter,
                    footerMargin,
                    nls_erp_footer1, nls_erp_footer2, banglaFooter);

            response.setStatus(HttpStatus.OK.value());
            response.setHeader("Content-Disposition",
                    "attachment; filename=" + templateName + ".pdf");
            List<String> htmls = htmlGenerator.generateHtml(reportParms, myObjs);
            response.getOutputStream().write(pdfGenerator.generatePDF(htmls.get(0)));

        } catch (Exception ex) {

            response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
            response.setHeader("Content-Disposition", "application/json");
            response.getOutputStream().write(ex.getMessage().getBytes(StandardCharsets.UTF_8));

        } finally {

            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
 
    public AppResponse getBusinessUnit() {
        logger.debug("REQUEST RECEIVED FOR : bu ");

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            List<Map<String, Object>> row = banglaEditorDao.getBusinessUnits();
            return AppResponse.build(HttpStatus.OK).body(row).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {

            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
 
    public AppResponse getGrades() {
        logger.debug("REQUEST RECEIVED FOR : hr/HR_1117/grades ");

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            List<Map<String, Object>> row = banglaEditorDao.getGrades();
            return AppResponse.build(HttpStatus.OK).body(row).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {

            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
 
    public AppResponse getShifts() {
        logger.debug("REQUEST RECEIVED FOR : hr/HR_1117/grades ");

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            List<Map<String, Object>> row = banglaEditorDao.getShifts();
            return AppResponse.build(HttpStatus.OK).body(row).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {

            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
 
    public AppResponse getEmployeeType() {
        logger.debug("REQUEST RECEIVED FOR : hr/HR_1117/emp-type ");

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            List<Map<String, Object>> row = banglaEditorDao.getEmployeeTypes();
            return AppResponse.build(HttpStatus.OK).body(row).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {

            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
 
    public AppResponse getHrType() {
        logger.debug("REQUEST RECEIVED FOR : hr/HR_1117/hr-type ");

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            List<Map<String, Object>> row = banglaEditorDao.getHrTypes();
            return AppResponse.build(HttpStatus.OK).body(row).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {

            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
 
    public AppResponse getJobType() {
        logger.debug("REQUEST RECEIVED FOR : hr/HR_1117/job-type ");

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            List<Map<String, Object>> row = banglaEditorDao.getJobType();
            return AppResponse.build(HttpStatus.OK).body(row).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {

            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
 
    public AppResponse getLines() {
        logger.debug("REQUEST RECEIVED FOR : hr/HR_1117/lines ");

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            List<Map<String, Object>> row = banglaEditorDao.getLines();
            return AppResponse.build(HttpStatus.OK).body(row).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {

            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
 
    public AppResponse getJobTytle() {
        logger.debug("REQUEST RECEIVED FOR : hr/HR_1117/job-title ");

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            List<Map<String, Object>> row = banglaEditorDao.getJobTytles();
            return AppResponse.build(HttpStatus.OK).body(row).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {

            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
 
    public AppResponse getJobLocation() {
        logger.debug("REQUEST RECEIVED FOR : hr/HR_1117/job-location ");

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            List<Map<String, Object>> row = banglaEditorDao.getJobTytles();
            return AppResponse.build(HttpStatus.OK).body(row).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {

            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
 
    public AppResponse getEmployees(@RequestBody Map<String, Object> params) {
        logger.debug("REQUEST RECEIVED FOR : hr/HR_1117/job-location ");

        long startTime = Calendar.getInstance().getTimeInMillis();
        params.put("ACTIVE_FLAG", 1);

        try {

            List<Map<String, Object>> row = banglaEditorDao.getEmployees(params);
            return AppResponse.build(HttpStatus.OK).body(row).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {

            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
 
    public AppResponse getEmployeeListParams(@RequestBody Map<String, Object> params) {

        params.put("COMPANY_NO", authService.getCompanyNo());

        logger.debug("REQUEST RECEIVED FOR : hr/HR_1117/employee-list-params ");

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            Map<String, Object> result = new HashMap<>();

            List<Map<String, Object>> businessUnits = banglaEditorDao.getBusinessUnits();
            result.put("BUSINESS_UNITS", businessUnits);

            List<Map<String, Object>> grades = banglaEditorDao.getGrades();
            result.put("GRADES", grades);

            List<Map<String, Object>> shifts = banglaEditorDao.getShifts();
            result.put("SHIFTS", shifts);

            List<Map<String, Object>> empTypes = banglaEditorDao.getEmployeeTypes();
            result.put("EMP_TYPES", empTypes);

            List<Map<String, Object>> hrTypes = banglaEditorDao.getHrTypes();
            result.put("HR_TYPES", hrTypes);

            List<Map<String, Object>> jobTypes = banglaEditorDao.getJobType();
            result.put("JOB_TYPES", jobTypes);

            List<Map<String, Object>> lines = banglaEditorDao.getLines();
            result.put("LINES", lines);

            List<Map<String, Object>> jobTitles = banglaEditorDao.getJobTytles();
            result.put("JOB_TITLES", jobTitles);

            List<Map<String, Object>> jobLocations = banglaEditorDao.getJoblocations();
            result.put("JOB_LOCATIONS", jobLocations);

            List<Map<String, Object>> employees = banglaEditorDao.getEmployees(params);
            result.put("EMPLOYEES", employees);

            Map<String, Object> response = new HashMap<>();
            response.put(KEY.DATA, result);
            response.put(KEY.META_DATA, commonService.getMenu("HR_1117"));

            return AppResponse.build(HttpStatus.OK).body(response).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {

            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
 
    public AppResponse getSourcInfoPrivilege(@RequestBody Map<String, Object> params) {
        logger.debug("REQUEST RECEIVED FOR : HR_1126");

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            List<Map<String, Object>> rows = banglaEditorDao.getSourcInfoPrivilege(params);
            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, rows);
                result.put(KEY.META_DATA, commonService.getMenu("HR_1126"));
            } catch (Exception ex) {
                throw new Exception("JSON_EXCEPTION", ex);
            }
            return AppResponse.build(HttpStatus.OK).body(result).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {

            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
 
    public AppResponse getSourcInfoPrivilegeAdd(@RequestBody Map<String, Object> params) {
        logger.debug("REQUEST RECEIVED FOR : HR_1126");

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            Map<String, Object> rows = banglaEditorDao.getSourcInfoPrivilegeAdd(params);
            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, rows);
                result.put(KEY.META_DATA, commonService.getMenu("HR_1126"));
            } catch (Exception ex) {
                throw new Exception("JSON_EXCEPTION", ex);
            }
            return AppResponse.build(HttpStatus.OK).body(result).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {

            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
 
    public AppResponse getSourcInfoPrivilegeUpdate(@RequestBody Map<String, Object> params) {
        logger.debug("REQUEST RECEIVED FOR : HR_1126");

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            Map<String, Object> rows = banglaEditorDao.getSourcInfoPrivilegeUpdate(params);
            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, rows);
                result.put(KEY.META_DATA, commonService.getMenu("HR_1126"));
            } catch (Exception ex) {
                throw new Exception("JSON_EXCEPTION", ex);
            }
            return AppResponse.build(HttpStatus.OK).body(result).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {

            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }

}
