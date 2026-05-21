
package com.pridesyserp.gr.controller;

//import com.pridesyserp.bi.common.dao.CommonDao;
////import com.pridesyserp.bi.config.DbManager;
//import com.pridesyserp.bi.constant.Keys;
//import com.pridesyserp.bi.exception.AppBiException;
//import com.pridesyserp.bi.exception.ErrorCode;
//import com.pridesyserp.bi.utils.ParserUtil;

import com.pridesyserp.core.config.DBConfig;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GRCommonService;
import java.sql.Connection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Shahad Al Alam
 */
@RestController(value = "GrCommonController")
@RequestMapping(value = {"/gr/common"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class GrCommonController extends BaseController {

    private static Logger logger = LoggerFactory.getLogger(GrCommonController.class);
    
    @Autowired
    private GRCommonService service;


    @RequestMapping("/get-ourref-by-buyer")
    public AppResponse getOurRefByBuyer(@RequestBody Map<String,Object> data) throws Exception {
        return AppResponse.build(HttpStatus.OK).body(service.getOurRefByBuyer(data));
    }    
}
