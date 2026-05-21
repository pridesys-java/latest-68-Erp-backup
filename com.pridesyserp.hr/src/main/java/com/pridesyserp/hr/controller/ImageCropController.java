
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.hr.dao.ImageCropDao;
import com.pridesyserp.hr.service.ImageCropService;
import org.json.JSONException;
import java.sql.Connection;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author sarker
 */

@RestController
@RequestMapping(value = {"hr/IMAGE_CROP"} , method = RequestMethod.POST, produces = MediaType.ALL_VALUE, consumes = MediaType.ALL_VALUE)
public class ImageCropController {
    
    private static final Logger logger = LoggerFactory.getLogger(ImageCropController.class);

    @Autowired
    private ImageCropService imageCropService;
    

    @RequestMapping(value = "/EXPORT")
    public AppResponse getExport() {
            return imageCropService.getExport();
    }
    

    @RequestMapping(value = "/IMPORT")
    public AppResponse getImport() {
            return imageCropService.getImport();
    }
    
}
