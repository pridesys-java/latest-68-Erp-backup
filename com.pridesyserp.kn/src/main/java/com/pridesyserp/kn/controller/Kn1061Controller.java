package com.pridesyserp.kn.controller;
/**
*
* @author Sohel Ahmed
*/
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.kn.jpa.entity.KnAccdefloc;
import com.pridesyserp.kn.service.KN1061Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@RestController
@RequestMapping(value = { "/kn/kn1061" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Kn1061Controller {
	@Autowired
	KN1061Service service;

	@RequestMapping("/gr-accdefloc-list")
	public AppResponse knAccdefloc(@RequestBody List<KnAccdefloc> data) {
		return AppResponse.build(HttpStatus.OK).body(service.knAccdefloc(data));
	}
}
