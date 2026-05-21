package com.pridesyserp.bm.controller;

import com.pridesyserp.bm.jpa.entity.BmEmail;
import com.pridesyserp.bm.service.BM1002Service;
import com.pridesyserp.core.model.AppResponse;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
//import com.pridesyserp.bm.jpa.entity.ApSubmenuobj;
//import com.pridesyserp.bm.jpa.entity.ApSubmenuscript;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
//#IMPORT_SECTION#

/**
 *
 * @author Asif Ahmed on 18-Dec-2022
 */
@RestController(value = "BM1002Controller")
@RequestMapping(value = {"/bm/bm1002"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class BM1002Controller extends BaseController {

    @Autowired
    BM1002Service service;

    @RequestMapping("/proc-save-email")
    public AppResponse procSaveEmail(@RequestBody BmEmail bmEmail) {
        return AppResponse.build(HttpStatus.OK).body(service.procSaveEmail(bmEmail));
    }

    @RequestMapping("/proc-update-email")
    public AppResponse procUpdateEmail(@RequestBody BmEmail bmEmail) {
        return AppResponse.build(HttpStatus.OK).body(service.procUpdateEmail(bmEmail));
    }

    @RequestMapping("/get-attachment-url")
    public AppResponse getAttachmentUrl(@RequestParam(value = "file-name") String fileName,
            HttpServletRequest request) {
        return AppResponse.build(HttpStatus.OK).body(service.getAttachmentUrl(fileName, request));
    }

    @RequestMapping("/delete-attachment")
    public AppResponse deleteAttachment(@RequestParam(value = "file-name") String fileName,
            HttpServletRequest request) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteAttachment(fileName));
    }

//    @RequestMapping(value = "/save-email-attachment", method = RequestMethod.POST)
//    public AppResponse saveEmailAttachment(@RequestParam(value = "FILE_EXT") String FILE_EXT,
//            @RequestParam(value = "FILE_NAME") String FILE_NAME,
//            @RequestParam(value = "MIME_TYPE") String MIME_TYPE,
//            @RequestParam(value = "MSG_NO") Long MSG_NO,
//            @RequestParam(value = "file") MultipartFile file) {
//        return AppResponse.build(HttpStatus.OK).body(service.saveEmailAttachment(FILE_EXT, FILE_NAME, MIME_TYPE, MSG_NO, file));
//    }



    //#API_SECTION#
}
