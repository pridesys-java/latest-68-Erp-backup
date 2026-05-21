package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.jpa.entity.AcMoneyadjustMstr;
import com.pridesyserp.ac.service.AC1306Service;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController(value = "AC1306Controller")
@RequestMapping(value = {"/ac/ac1306"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1306Controller extends BaseController {
    private final AC1306Service service;
    private final AuthService authService;

    @Autowired
    public AC1306Controller(AC1306Service _service, AuthService authService) {
        this.service = _service;
        this.authService = authService;
    }

    @RequestMapping("/save-ac-moneyadjust-mstr")
    public AppResponse save(@RequestBody AcMoneyadjustMstr data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveAcMoneyadjustMstr(data));
    }

    @RequestMapping("/remove-ac-moneyadjust-mstr")
    public AppResponse deleteMoneyAdjustMstr(@RequestParam("MONEYADJUST_MSTR_NO") Long id) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteMoneyAdjustMstr(id));
    }
}
