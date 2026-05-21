package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1120Service;
import com.pridesyserp.gr.service.GR1657Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.jpa.entity.SlCustomer;
import com.pridesyserp.gr.jpa.entity.GrBuyersize;
import com.pridesyserp.gr.jpa.entity.GrBuyersubdept;
import com.pridesyserp.gr.jpa.entity.GrBuyersubdeptsize;
import com.pridesyserp.gr.jpa.entity.GrBuyercuttoff;
import com.pridesyserp.gr.jpa.entity.GrColorgroup;
import com.pridesyserp.gr.jpa.entity.GrBuyerdoc;
import com.pridesyserp.gr.jpa.entity.GrBuyerterms;

@RestController
@RequestMapping(value = { "/gr/gr1657" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Gr1657Controller extends BaseController {

	@Autowired
	GR1657Service service;

	@RequestMapping("/save-fabric-return-back-to-store")
	public AppResponse saveFabricReturnBackToStore(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveFabricReturnBackToStore(data));
	}

}
