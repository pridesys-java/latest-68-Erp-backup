package com.pridesyserp.hr.controller;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrLoanadvreq;
import com.pridesyserp.hr.service.HrLoanReqService;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author rajuan
 */
// for php dev.
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping(value = {"/hr-loan-req"})
public class HrLoanReqController extends BaseController {

    @Autowired
    HrLoanReqService service;

    @RequestMapping(value = "/save-loan-req", method = RequestMethod.POST)
    public AppResponse saveLoanRequsition(@RequestBody HrLoanadvreq data) {

        return AppResponse.build(HttpStatus.OK).body(service.saveLoanRequsition(data));
    }

    @RequestMapping(value = "/send-otp-to-mobile", method = RequestMethod.POST)
    public AppResponse sendOtpToMobile(@RequestParam Map<String, Object> params) throws NoSuchAlgorithmException, KeyStoreException, KeyManagementException {
        return AppResponse.build(HttpStatus.OK).body(service.sendSMSToWitnessAndGrantor(params));
    }

    @RequestMapping(value = "/send-otp", method = RequestMethod.POST)
    public AppResponse sendOtp(@RequestBody Map<String, Object> params) throws NoSuchAlgorithmException, KeyStoreException, KeyManagementException {
        return AppResponse.build(HttpStatus.OK).body(service.sendOtp(params));
    }

    @RequestMapping(value = "/re-send-otp", method = RequestMethod.POST)
    public AppResponse reSendOtp(@RequestBody Map<String, Object> params) throws NoSuchAlgorithmException, KeyStoreException, KeyManagementException {
        return AppResponse.build(HttpStatus.OK).body(service.reSendOtp(params));
    }

    @RequestMapping(value = "/verify-otp", method = RequestMethod.POST)
    public AppResponse verifyOTP(@RequestBody Map<String, Object> params) throws NoSuchAlgorithmException, KeyStoreException, KeyManagementException {
        return AppResponse.build(HttpStatus.OK).body(service.verifyOTP(params));
    }

    @RequestMapping(value = "/remove-loan-req", method = RequestMethod.GET)
    public AppResponse deleteRequsition(@RequestParam("LOANADVREQ_NO") Long id) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteMaster(id));
    }

    // function calling
    @RequestMapping(value = "/func-filter-emp", method = RequestMethod.GET)
    public AppResponse funcFilterEmp() {
        return AppResponse.build(HttpStatus.OK).body(service.funcFilterEmp());
    }

    @RequestMapping(value = "/func-filter-element", method = RequestMethod.GET)
    public AppResponse funcFilterElement() {
        return AppResponse.build(HttpStatus.OK).body(service.funcFilterElement());
    }

    @RequestMapping(value = "/func-filter-loanid", method = RequestMethod.GET)
    public AppResponse funcFilterLoanid(@RequestParam Map<String, Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.funcFilterLoanid(params));
    }

    @RequestMapping(value = "/func-filter-approved-by", method = RequestMethod.GET)
    public AppResponse funcFilterApprovedBy() {
        return AppResponse.build(HttpStatus.OK).body(service.funcFilterApprovedBy());
    }

    @RequestMapping(value = "/func-filter-approved", method = RequestMethod.GET)
    public AppResponse funcFilterApproved() {
        return AppResponse.build(HttpStatus.OK).body(service.funcFilterApproved());
    }

    @RequestMapping(value = "/func-basic-loan-advance-req", method = RequestMethod.GET)
    public AppResponse funcBasicLoanAdvanceReq(@RequestParam Map<String, Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.funcBasicLoanAdvanceReq(params));
    }

    @RequestMapping(value = "/func-get-employees", method = RequestMethod.GET)
    public AppResponse funcGetEmployees(@RequestParam Map<String, Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetEmployees(params));
    }

    @RequestMapping(value = "/func-loan-advance-element", method = RequestMethod.GET)
    public AppResponse funcLoanAdvanceElement(@RequestParam Map<String, Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.funcLoanAdvanceElement(params));
    }

    @RequestMapping(value = "/func-loan-advance-req", method = RequestMethod.GET)
    public AppResponse funcLoanAdvanceReq(@RequestParam Map<String, Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.funcLoanAdvanceReq(params));
    }

    @RequestMapping(value = "/func-loan-advance", method = RequestMethod.GET)
    public AppResponse funcLoanAdvance(@RequestParam Map<String, Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.funcLoanAdvance(params));
    }

    @RequestMapping(value = "/func-loan-advance-other", method = RequestMethod.GET)
    public AppResponse funcLoanAdvanceOther(@RequestParam Map<String, Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.funcLoanAdvanceOther(params));
    }

    @RequestMapping(value = "/func-loan-advance-req-approval", method = RequestMethod.GET)
    public AppResponse funcLoanAdvanceReqApproval(@RequestParam Map<String, Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.funcLoanAdvanceReqApproval(params));
    }

    @RequestMapping(value = "/func-get-templates", method = RequestMethod.GET)
    public AppResponse funcGetTemplates(@RequestParam Map<String, Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetTemplates(params));
    }

    @RequestMapping(value = "/func-loan-adv-element", method = RequestMethod.GET)
    public AppResponse funcGetLoanAdvElement(@RequestBody Map<String, Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetLoanAdvElement(params));
    }

    @RequestMapping(value = "/func-loan-cat-list", method = RequestMethod.GET)
    public AppResponse funcGetLoanCategoryList(@RequestBody Map<String, Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetLoanCategoryList(params));
    }

    @RequestMapping(value = "/func-call-report", method = RequestMethod.GET)
    public AppResponse funcCallReport(@RequestParam("R_TYPE") Long type) {
        return AppResponse.build(HttpStatus.OK).body(service.funcCallReport(type));
    }

    @RequestMapping(value = "/func-get-grantor-list", method = RequestMethod.GET)
    public AppResponse funcGetGrantorList(@RequestBody Map<String, Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetGrantorList(params));
    }

    @RequestMapping(value = "/func-get-document-setup", method = RequestMethod.GET)
    public AppResponse funcGetDocSetupList(@RequestParam Map<String, Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetDocSetupList(params));
    }

    @RequestMapping(value = "/func-get-document-status", method = RequestMethod.GET)
    public AppResponse funcGetDocStatusList(@RequestParam Map<String, Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetDocStatusList(params));
    }

    @RequestMapping(value = "/upload", method = RequestMethod.POST)
    public AppResponse uploadFile(@RequestParam(value = KEY.DOCUMENT_REF_TYPE_ID) String refTypeId,
            @RequestParam(value = KEY.DOCUMENT_REF_ID) String refId,
            @RequestParam(value = KEY.DOCUMENT_TYPE) String refType,
            @RequestParam(value = KEY.DOCTYPE_NO) String doctypeNo,
            @RequestParam("file") MultipartFile file) {

        Map saveFile = new HashMap<>();
        try {
            saveFile = service.saveFile(refTypeId, refId, refType, doctypeNo, file);
        } catch (IOException ex) {
            Logger.getLogger(HrLoanReqController.class.getName()).log(Level.SEVERE, null, ex);
        }
        return AppResponse.build(HttpStatus.OK).body(saveFile);
    }

    @RequestMapping(value = "/get-file", method = RequestMethod.GET)
    public HttpServletResponse getFile(@RequestParam(value = KEY.FILE_ID) String fileId,
            @RequestParam(value = KEY.DOCUMENT_TYPE) String refType,
            HttpServletResponse response) {

        Map result = service.getFile(fileId, refType);

        String title = (String) result.get("TITLE");
        byte[] bytesArray = (byte[]) result.get("G_PIC");

        return refType.equals("doc") ? service.downloadFile(bytesArray, title, response) : service.getImage(bytesArray, title, response);
    }

    @RequestMapping(value = "/get-files", method = RequestMethod.GET)
    public AppResponse getDocuments(@RequestParam(value = KEY.DOCUMENT_REF_TYPE_ID) String refTypeId,
            @RequestParam(value = KEY.DOCUMENT_REF_ID) String refId,
            @RequestParam(value = KEY.DOCUMENT_TYPE) String refType) {
        return AppResponse.build(HttpStatus.OK).body(service.getFiles(refTypeId, refId, refType));
    }

    @RequestMapping(value = "/delete-file", method = RequestMethod.POST)
    public AppResponse deleteFile(@RequestParam(value = KEY.FILE_ID) String fileId) {

        return AppResponse.build(HttpStatus.OK).body(service.deleteFile(fileId));
    }

    @RequestMapping(value = "/sub-unsub-loanreq", method = RequestMethod.POST)
    public AppResponse subUnsubLoanReq(@RequestBody Map<String, Object> data) {

        return AppResponse.build(HttpStatus.OK).body(service.subUnsubLoanReq(data));
    }

    @RequestMapping(value = "/app-rpturl-dynamic", method = RequestMethod.GET)
    public AppResponse appRpturlDynamic(@RequestParam Map<String, Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.appRpturlDynamic(params));
    }
}
