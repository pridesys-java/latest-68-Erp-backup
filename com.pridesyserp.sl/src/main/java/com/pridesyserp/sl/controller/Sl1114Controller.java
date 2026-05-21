/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.service.SL1114Service;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Pridesys
 */
@RestController
@RequestMapping(value = { "/sl/sl1114" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Sl1114Controller extends BaseController {

	@Autowired
	SL1114Service service;

	@RequestMapping("/save-doc-creation")
	public AppResponse saveSlDocumentCreation(@RequestBody Map<String, Object> data) throws SQLException {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlDoc(data));
	}

	@RequestMapping("/save-docname-setup")
	public AppResponse saveDocnameSetup(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveDocnameSetup(data));
	}

	@RequestMapping("/remove-doc-creation")
	public AppResponse delete(@RequestParam("DOC_NO") Long docNo) {
		return AppResponse.build(HttpStatus.OK).body(service.delete(docNo));
	}

	@RequestMapping("/save-sl_doc_attach")
	public AppResponse saveSlDocAttach(@RequestBody List<Map<String, Object>> data) throws SQLException {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlDocAttach(data));
	}

	@RequestMapping("/save-sl_doc_dcdist")
	public AppResponse saveSlDocDcDist(@RequestBody List<Map<String, Object>> data) throws SQLException {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlDocDcDist(data));
	}

}
