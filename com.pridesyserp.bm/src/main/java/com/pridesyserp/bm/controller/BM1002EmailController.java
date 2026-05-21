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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
//#IMPORT_SECTION#

/**
 *
 * @author Asif Ahmed on 18-Dec-2022
 */
@RestController(value = "BM1002EmailController")
@RequestMapping(value = {"/bm/email"})
public class BM1002EmailController extends BaseController {

    @Autowired
    BM1002Service service;

    @RequestMapping(value = "/save-attachment", method = RequestMethod.POST)
    public AppResponse saveEmailAttachment(@RequestParam(value = "FILE_EXT") String FILE_EXT,
            @RequestParam(value = "FILE_NAME") String FILE_NAME,
            @RequestParam(value = "MIME_TYPE") String MIME_TYPE,
            @RequestParam(value = "FILE_DESC") String FILE_DESC,
            @RequestParam(value = "FILE_SIZE") Long FILE_SIZE,
            @RequestParam(value = "MSG_NO") Long MSG_NO,
            @RequestParam(value = "file") MultipartFile file) {
        return AppResponse.build(HttpStatus.OK).body(service.saveEmailAttachment(FILE_EXT, FILE_NAME, FILE_DESC, MIME_TYPE, FILE_SIZE, MSG_NO, file));
    }

    //#API_SECTION#
}
