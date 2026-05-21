package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GrReportCommonService;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author masum
 */
@RestController
@RequestMapping(value = {"/gr/report"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class GrReportCommonController extends BaseController {

    @Autowired
    private GrReportCommonService reportCommonService;

    @RequestMapping(value = "/getBuyers")
    public AppResponse getBuyers() throws Exception {
        return reportCommonService.getBuyers();
    }

    @RequestMapping(value = "/sampleRequisition/details/{ID}")
    public AppResponse getSampleRequisitionDetails(@PathVariable String ID) throws Exception {

        return reportCommonService.getSampleRequisitionDetails(ID);

    }

    @RequestMapping(value = "/sizeinfo/{ID}")
    public AppResponse getSizeInfo(@PathVariable String ID) throws Exception {

        return reportCommonService.getSizeInfo(ID);

    }

    @RequestMapping(value = "/triminfo/{ID}")
    public AppResponse getTrimInfo(@PathVariable String ID) throws Exception {

        return reportCommonService.getTrimInfo(ID);

    }

    @RequestMapping(value = "/lines-by-company")
    public AppResponse getLinesByCompany(@RequestBody Map<String,Object> params) throws Exception {
        
        return reportCommonService.getLinesByCompany(params);

    }
 
}
