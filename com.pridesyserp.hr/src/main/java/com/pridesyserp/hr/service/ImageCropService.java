/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.hr.controller.ImageCropController;
import com.pridesyserp.hr.dao.ImageCropDao;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

/**
 *
 * @author Pridesys.8416
 */
@Service
public class ImageCropService {

    private static final Logger logger = LoggerFactory.getLogger(ImageCropController.class);

    @Autowired
    private ImageCropDao imageCropDao;

    @Autowired
    private CommonService commonService;

    public AppResponse getExport() {

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {
//            String data = imageCropDao.imageExport(connection);
            String data = imageCropDao.imageExport();
            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, data);
                result.put(KEY.META_DATA, commonService.getMenuPath("HR_1116"));
            } catch (JSONException ex) {
                throw new Exception("JSON_EXCEPTION", ex);
            }
            return AppResponse.build(HttpStatus.OK).body(result).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {
            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :" + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
    

    public AppResponse getImport() {
        
        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            Long data = imageCropDao.imageImport();
            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, data);
                result.put(KEY.META_DATA, commonService.getMenuPath("HR_1116"));
            } catch (Exception ex) {
                throw new Exception("JSON_EXCEPTION", ex);
            }
            return AppResponse.build(HttpStatus.OK).body(result).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {
            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :" + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
}
