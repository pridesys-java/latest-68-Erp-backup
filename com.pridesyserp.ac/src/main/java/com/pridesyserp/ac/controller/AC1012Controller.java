package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.model.Nature;
import com.pridesyserp.ac.dao.AC1012Dao;
import com.pridesyserp.ac.service.AC1012Service;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.constant.KEY;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import com.pridesyserp.core.service.AuthService;
import java.util.List;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.RestController;

@RestController(value = "AC1012Controller")
@RequestMapping(value = {"/ac/ac1012"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1012Controller extends BaseController {

    public static final String NATURE_ADD = "/save-natures";
    public static final String NATURES = "/get-natures";
    public static final String NATURES_ADD = "/save-natures";
    public static final String NATURE_REMOVE = "/remove-nature";

    private AC1012Dao dao;
    private AC1012Service service;
    private AuthService authService;

    @Autowired
    public AC1012Controller(AC1012Dao _dao, AC1012Service _service, AuthService authService) {
        this.dao = _dao;
        this.service = _service;
        this.authService = authService;

    }
    //private AuthService authService;

    @RequestMapping(NATURE_ADD)

    public AppResponse saveNature(@RequestBody List<Nature> natureList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveNatures(natureList));

    }

    @RequestMapping(NATURE_REMOVE)
    public AppResponse removeNature(@RequestParam(value = KEY.NATURE_NO) String natureNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.naturesDelete(natureNo));
    }
}
