package com.pridesyserp.ac.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.ac.service.FA1307Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.ac.jpa.entity.AcInItemCategory;
//#IMPORT_SECTION#

@RestController
@RequestMapping(value = {"/ac/fa1307"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Fa1307ControllerOld extends BaseController{

    @Autowired
    FA1307Service service;

        @RequestMapping("/save-in-item-category")
    public AppResponse saveInItemCategory(@RequestBody AcInItemCategory data){
        return AppResponse.build(HttpStatus.OK).body(service.saveInItemCategory(data));
    }

    //#API_SECTION#

} 
