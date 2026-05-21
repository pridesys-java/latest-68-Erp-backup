/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.service.PsUpLoadService;
import com.pridesyserp.in.jpa.entity.InPuregp;
import com.pridesyserp.in.jpa.entity.InPuregptask;
import com.pridesyserp.in.service.IN1276Service;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author Asif Ahmed on 03-Nov-2022
 */
@RestController(value = "PsUploadController")
@RequestMapping(value = {"/ps/psupload"}, method = RequestMethod.POST)
public class PsUploadController extends BaseController {

    @Autowired
    PsUpLoadService psUpLoadService;

    @RequestMapping("/supplier-master-data-upload")
    public AppResponse readFileAndSaveTempData(@RequestParam("excel_file") MultipartFile excFile) {
        try {
            return AppResponse.build(HttpStatus.OK).body(psUpLoadService.readFileAndSaveTempData(excFile));
        } catch (Exception ex) {
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, null, ex);
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    

}

