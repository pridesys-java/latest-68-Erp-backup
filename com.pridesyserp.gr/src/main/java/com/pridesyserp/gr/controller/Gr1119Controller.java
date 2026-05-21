package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.jpa.entity.GrAllowBookcompany;
import com.pridesyserp.gr.jpa.entity.GrAtrworkComPriv;
import com.pridesyserp.gr.jpa.entity.GrCutCompanyPriv;
import com.pridesyserp.gr.jpa.entity.GrManagementboardUser;
import com.pridesyserp.gr.jpa.entity.GrMerchanboardUser;
import com.pridesyserp.gr.jpa.entity.GrPlanner;
import com.pridesyserp.gr.service.GR1119Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.jpa.entity.GrUserBuyer;
import com.pridesyserp.gr.jpa.entity.GrUserProdcompany;
import com.pridesyserp.gr.jpa.entity.GrUserTnasubgroup;

@RestController
@RequestMapping(value = {"/gr/gr1119"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1119Controller extends BaseController {

    @Autowired
    GR1119Service service;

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

    //#API_SECTION#






}
