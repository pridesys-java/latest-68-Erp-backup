package com.pridesyserp.ac.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.ac.service.FA1308Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.ac.jpa.entity.AcInUom;
import com.pridesyserp.ac.jpa.entity.InPack;
//#IMPORT_SECTION#


@RestController
@RequestMapping(value = {"/ac/fa1308"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Fa1308ControllerOld extends BaseController {

    @Autowired
    FA1308Service service;

    @RequestMapping("/save-in-uom-list")
    public AppResponse saveInUomList(@RequestBody List<AcInUom> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveInUomList(data));
    }

        @RequestMapping("/save-in-pack-single")
    public AppResponse saveInPackSingle(@RequestBody InPack data){
        return AppResponse.build(HttpStatus.OK).body(service.saveInPackSingle(data));
    }

    //#API_SECTION#

}
