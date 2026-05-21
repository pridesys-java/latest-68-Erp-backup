package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.AppUtil;
import com.pridesyserp.core.utils.FileUtility;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.controller.HrLoanReqController;
import com.pridesyserp.hr.dao.HrLoanReqDao;
import com.pridesyserp.hr.jpa.entity.HrLoanadvreq;
import com.pridesyserp.hr.jpa.repo.HrLoanadvreqRepo;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author rajuan
 */
@Service
public class HrLoanReqService {

    @Autowired
    HrLoanadvreqRepo masterRepo;

    @Autowired
    ModelService modelService;

    @Autowired
    HrLoanReqDao dao;

    @Transactional
    public HrLoanadvreq saveLoanRequsition(HrLoanadvreq master) {

        modelService.bindAccessInfoWithNoWhenInsert(master);

        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
            master.LOANADVREQ_ID = dao.getLoadADVReqID(master);
        }

        if (master.COMPANY_NO == null) {
            master.COMPANY_NO = 1L;
        }

        master = modelService.save(masterRepo, master);

        return master;
    }

    @Transactional
    public boolean deleteMaster(Long id) {

        masterRepo.deleteById(id); //LOANADVREQ_NO
        return true;
    }

    public List funcFilterEmp() {
        return dao.funcFilterEmp();
    }

    public List funcFilterElement() {
        return dao.funcFilterElement();
    }

    public List funcFilterLoanid(Map<String, Object> params) {
        return dao.funcFilterLoanid(params);
    }

    public List funcFilterApprovedBy() {
        return dao.funcFilterApprovedBy();
    }

    public List funcFilterApproved() {
        return dao.funcFilterApproved();
    }

    public List funcBasicLoanAdvanceReq(Map<String, Object> params) {
        return dao.funcBasicLoanAdvanceReq(params);
    }

    public List funcGetEmployees(Map<String, Object> params) {
        return dao.funcGetEmployees(params);
    }

    public List funcLoanAdvanceElement(Map<String, Object> params) {
        return dao.funcLoanAdvanceElement(params);
    }

    public List funcLoanAdvanceReq(Map<String, Object> params) {
        return dao.funcLoanAdvanceReq(params);
    }

    public List funcLoanAdvance(Map<String, Object> params) {
        return dao.funcLoanAdvance(params);
    }

    public List funcLoanAdvanceOther(Map<String, Object> params) {
        return dao.funcLoanAdvanceOther(params);
    }

    public List funcLoanAdvanceReqApproval(Map<String, Object> params) {
        return dao.funcLoanAdvanceReqApproval(params);
    }

    public List funcGetTemplates(Map<String, Object> params) {
        return dao.funcGetTemplates(params);
    }

    public List funcGetLoanAdvElement(Map<String, Object> params) {
        return dao.funcGetLoanAdvElement(params);
    }

    public List funcGetLoanCategoryList(Map<String, Object> params) {
        return dao.funcGetLoanCategoryList(params);
    }

    public List funcCallReport(Long type) {
        return dao.funcCallReport(type);
    }

    @Transactional
    public Map<String, Object> sendSMSToWitnessAndGrantor(Map<String, Object> params) throws NoSuchAlgorithmException, KeyStoreException, KeyManagementException {

//        Long empNos[] = {data.WITNESS1_EMP_NO, data.WITNESS2_EMP_NO, data.GRANTOR_EMP_NO};
        //save otp in db
        final int OTP_CODE = AppUtil.generateRandom(100000, 999999);
        Long empNo = ParserUtils.getLong(params, "EMP_NO");

        Map<String, Object> data = dao.findEmployeeDataByEmpNo(empNo);

        data.put("MOBILE_NO", ParserUtils.getString(data, "PHONE_MOBILE", " "));
        data.put("EMAIL", " ");
        data.put("USER_NO", null);
        data.put("OTP", OTP_CODE);
        data.put("TOKEN", UUID.randomUUID().toString() + "-PS");

        Map<String, Object> otpInfo = dao.saveOtpInfo(data);

        // send otp sms to mobile
        String receiver = ParserUtils.getString(data, "PHONE_MOBILE");

        if (receiver != null) {

            if (receiver.length() == 11) {
                receiver = "88" + receiver;
            }
            String smsText = "Loan application. OTP : " + OTP_CODE;

            System.out.println("smsText: " + smsText);
            System.out.println("receiver: " + receiver);

            AppUtil.sendSMS(smsText, receiver);

        } else {
            otpInfo.clear();
            otpInfo.put("msg", "Mobile No not found for user :" + empNo.toString());
            return otpInfo;
        }
        return otpInfo;

    }

    @Transactional
    public String verifyOTP(Map<String, Object> data) throws NoSuchAlgorithmException, KeyStoreException, KeyManagementException {

        return dao.verifyOTP(data);

    }

    @Transactional
    public String sendOtp(Map<String, Object> data) throws NoSuchAlgorithmException, KeyStoreException, KeyManagementException {

        return dao.sendOtp(data);

    }

    @Transactional
    public Long reSendOtp(Map<String, Object> data) throws NoSuchAlgorithmException, KeyStoreException, KeyManagementException {

        return dao.reSendOtp(data);

    }

    public List funcGetGrantorList(Map<String, Object> params) {
        return dao.funcGetGrantorList(params);
    }

    public Map saveFile(String refTypeId, String refId, String refType, String doctypeNo, MultipartFile file) throws IOException {

        Map<String, Object> params = new HashMap<>();

        params.put("DOCUMENT_REF_TYPE_ID", refTypeId);
        params.put("DOCUMENT_REF_ID", refId);
        params.put("DOCTYPE_NO", doctypeNo);
        params.putIfAbsent("DOCTYPE_NO", null);
        params.put("TITLE", file.getOriginalFilename());
        params.put("SIZE", FileUtility.getStringSizeLengthFile(file.getSize()));
        params.put("G_PIC", file.getBytes());
        params.put("SS_CREATOR", 1);
        params.put("SS_OG_NO", 1);
        params.put("COMPANY_NO", 1);
        return dao.saveFile(params, refType);
    }

    public Map getFile(String fileId, String refType) {
        return dao.getFile(fileId, refType);
    }

    public HttpServletResponse downloadFile(byte[] data, String name, HttpServletResponse response) {

        response.setHeader("Content-Disposition", "inline; filename=" + name.toLowerCase());
        try {
            response.getOutputStream().write(data);
            response.getOutputStream().flush();
            response.getOutputStream().close();
        } catch (IOException ex) {
            Logger.getLogger(HrLoanReqController.class.getName()).log(Level.SEVERE, null, ex);
        }
        return response;
    }

    public HttpServletResponse getImage(byte[] data, String name, HttpServletResponse response) {
        response.setContentType("image/png");
        response.setHeader("Content-Disposition", "inline; filename=" + name);
        try {
            data = FileUtility.tiffToPng(data);
            response.getOutputStream().write(data);
            response.getOutputStream().flush();
            response.getOutputStream().close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return response;
    }

    public List getFiles(String refTypeId, String refId, String refType) {
        return dao.getFiles(refTypeId, refId, refType);
    }

    public boolean deleteFile(String fileId) {
        try {
            dao.deleteFile(fileId);
            return true;
        } catch (Exception ex) {

        }
        return false;
    }

    public List funcGetDocSetupList(Map<String, Object> params) {
        return dao.funcGetDocSetupList(params);
    }

    public List funcGetDocStatusList(Map<String, Object> params) {
        return dao.funcGetDocStatusList(params);
    }

    @Transactional
    public String subUnsubLoanReq(Map<String, Object> data) {
        return dao.subUnsubLoanReq(data);
    }

    @Transactional
    public String appRpturlDynamic(Map<String, Object> data) {

        return dao.appRpturlDynamic(data);
    }

}
