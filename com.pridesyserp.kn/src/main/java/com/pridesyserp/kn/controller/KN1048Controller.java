package com.pridesyserp.kn.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.kn.jpa.entity.GrAllowBookcompany;
import com.pridesyserp.kn.jpa.entity.GrAtrworkComPriv;
import com.pridesyserp.kn.jpa.entity.GrCutCompanyPriv;
import com.pridesyserp.kn.jpa.entity.GrManagementboardUser;
import com.pridesyserp.kn.jpa.entity.GrMerchanboardUser;
import com.pridesyserp.kn.jpa.entity.GrPlanner;
import com.pridesyserp.kn.jpa.entity.GrUserBuyer;
import com.pridesyserp.kn.jpa.entity.GrUserProdcompany;
import com.pridesyserp.kn.jpa.entity.GrUserTnasubgroup;
import com.pridesyserp.kn.service.KN1048Service;

@RestController
@RequestMapping(value = {"/kn/kn1048"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class KN1048Controller {
	@Autowired
	KN1048Service service;

    @RequestMapping("/gr-user-buyer-list")
    public AppResponse grUserBuyerList(@RequestBody List<GrUserBuyer> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grUserBuyerList(data));
    }

    @RequestMapping("/gr-merchanboard-user-list")
    public AppResponse grMerchanboardUserList(@RequestBody List<GrMerchanboardUser> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grMerchanboardUserList(data));
    }

    @RequestMapping("/gr-managementboard-user-list")
    public AppResponse grManagementboardUserList(@RequestBody List<GrManagementboardUser> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grManagementboardUserList(data));
    }

        @RequestMapping("/gr-planner-detail-single")
    public AppResponse grPlannerDetailSingle(@RequestBody GrPlanner data){
        return AppResponse.build(HttpStatus.OK).body(service.grPlannerDetailSingle(data));
    }

        @RequestMapping("/gr-allow-book-company-list")
    public AppResponse grAllowBookCompanyList(@RequestBody List<GrAllowBookcompany> data){
        return AppResponse.build(HttpStatus.OK).body(service.grAllowBookCompanyList(data));
    }

        @RequestMapping("/gr-prod-company-single")
    public AppResponse grProdCompanySingle(@RequestBody GrUserProdcompany data){
        return AppResponse.build(HttpStatus.OK).body(service.grProdCompanySingle(data));
    }

        @RequestMapping("/gr-user-tnasubgroup-list")
    public AppResponse grUserTnasubgroupList(@RequestBody List<GrUserTnasubgroup> data){
        return AppResponse.build(HttpStatus.OK).body(service.grUserTnasubgroupList(data));
    }

        @RequestMapping("/gr-cut-company-priv-single")
    public AppResponse grCutCompanyPrivSingle(@RequestBody GrCutCompanyPriv data){
        return AppResponse.build(HttpStatus.OK).body(service.grCutCompanyPrivSingle(data));
    }

        @RequestMapping("/gr-artwork-com-priv-single")
    public AppResponse grArtworkComPrivSingle(@RequestBody GrAtrworkComPriv data){
        return AppResponse.build(HttpStatus.OK).body(service.grArtworkComPrivSingle(data));
    }
}
