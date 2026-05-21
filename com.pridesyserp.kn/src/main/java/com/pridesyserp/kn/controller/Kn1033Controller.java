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
import com.pridesyserp.kn.jpa.entity.GrAdditionalMerchant;
import com.pridesyserp.kn.jpa.entity.GrAllowBookcompany;
import com.pridesyserp.kn.jpa.entity.GrBblcduedays;
import com.pridesyserp.kn.jpa.entity.GrBuyerstyleCategory;
import com.pridesyserp.kn.jpa.entity.GrCentralplanner;
import com.pridesyserp.kn.jpa.entity.GrCommission;
import com.pridesyserp.kn.jpa.entity.GrConsumptionrate;
import com.pridesyserp.kn.jpa.entity.GrCosthead;
import com.pridesyserp.kn.jpa.entity.GrCostheadBulletin;
import com.pridesyserp.kn.jpa.entity.GrCountry;
import com.pridesyserp.kn.jpa.entity.GrCutcausegroup;
import com.pridesyserp.kn.jpa.entity.GrCuttingtable;
import com.pridesyserp.kn.jpa.entity.GrDhucuttable;
import com.pridesyserp.kn.jpa.entity.GrDhuline;
import com.pridesyserp.kn.jpa.entity.GrDhuuser;
import com.pridesyserp.kn.jpa.entity.GrEmbcosthead;
import com.pridesyserp.kn.jpa.entity.GrEmpskillgrade;
import com.pridesyserp.kn.jpa.entity.GrFixedcost;
import com.pridesyserp.kn.jpa.entity.GrFloorwiseAccHolder;
import com.pridesyserp.kn.jpa.entity.GrGmttype;
import com.pridesyserp.kn.jpa.entity.GrHour;
import com.pridesyserp.kn.jpa.entity.GrHourprod;
import com.pridesyserp.kn.jpa.entity.GrInstructionlist;
import com.pridesyserp.kn.jpa.entity.GrKnitcosthead;
import com.pridesyserp.kn.jpa.entity.GrMarkerplanlevel;
import com.pridesyserp.kn.jpa.entity.GrMerchantOrdersourcetype;
import com.pridesyserp.kn.jpa.entity.GrPaymentcharge;
import com.pridesyserp.kn.jpa.entity.GrPaymentterm;
import com.pridesyserp.kn.jpa.entity.GrPiecerateperiod;
import com.pridesyserp.kn.jpa.entity.GrPort;
import com.pridesyserp.kn.jpa.entity.GrPrintcosthead;
import com.pridesyserp.kn.jpa.entity.GrProcess;
import com.pridesyserp.kn.jpa.entity.GrProdSmsCompany;
import com.pridesyserp.kn.jpa.entity.GrProdhourtemp;
import com.pridesyserp.kn.jpa.entity.GrRejectcause;
import com.pridesyserp.kn.jpa.entity.GrTeam;
import com.pridesyserp.kn.jpa.entity.GrTenor;
import com.pridesyserp.kn.jpa.entity.GrUomrelation;
import com.pridesyserp.kn.jpa.entity.GrUsedplace;
import com.pridesyserp.kn.jpa.entity.InComposition;
import com.pridesyserp.kn.jpa.entity.InItem;
import com.pridesyserp.kn.jpa.entity.KnArtworktype;
import com.pridesyserp.kn.service.KN1033Service;

@RestController
@RequestMapping(value = {"/kn/kn1033"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Kn1033Controller {

	@Autowired
	KN1033Service service;

    @RequestMapping("/gr-port-list")
    public AppResponse grPortList(@RequestBody List<GrPort> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knPortList(data));
    }

    @RequestMapping("/gr-rejectcause-list")
    public AppResponse grRejectcauseList(@RequestBody List<GrRejectcause> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knRejectcauseList(data));
    }

    @RequestMapping("/gr-piecerateperiod-list")
    public AppResponse grPiecerateperiodList(@RequestBody List<GrPiecerateperiod> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knPiecerateperiodList(data));
    }

    @RequestMapping("/gr-country-list")
    public AppResponse grCountryList(@RequestBody List<GrCountry> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knCountryList(data));
    }

    @RequestMapping("/gr-usedplace-list")
    public AppResponse grUsedplaceList(@RequestBody List<GrUsedplace> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knUsedplaceList(data));
    }

    @RequestMapping("/kn-artworktype-single")
    public AppResponse grArtworktypeSingle(@RequestBody KnArtworktype data) {
        return AppResponse.build(HttpStatus.OK).body(service.knArtworktypeSingle(data));
    }

    @RequestMapping("/gr-centralplanner-list")
    public AppResponse grCentralplannerList(@RequestBody List<GrCentralplanner> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knCentralplannerList(data));
    }

    @RequestMapping("/gr-costhead-list")
    public AppResponse grCostheadList(@RequestBody List<GrCosthead> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knCostheadList(data));
    }

    @RequestMapping("/gr-allow-bookcompany-list")
    public AppResponse grAllowBookcompanyList(@RequestBody List<GrAllowBookcompany> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knAllowBookcompanyList(data));
    }

    @RequestMapping("/gr-merchant-ordersourcetype-list")
    public AppResponse grMerchantOrdersourcetypeList(@RequestBody List<GrMerchantOrdersourcetype> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knMerchantOrdersourcetypeList(data));
    }

    @RequestMapping("/gr-consumptionrate-list")
    public AppResponse grConsumptionrateList(@RequestBody List<GrConsumptionrate> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knConsumptionrateList(data));
    }

    @RequestMapping("/gr-cuttingtable-single")
    public AppResponse grCuttingtableSingle(@RequestBody GrCuttingtable data) {
        return AppResponse.build(HttpStatus.OK).body(service.knCuttingtableSingle(data));
    }

    @RequestMapping("/gr-uomrelation-list")
    public AppResponse grUomrelationList(@RequestBody List<GrUomrelation> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knUomrelationList(data));
    }

    @RequestMapping("/gr-instructionlist-list")
    public AppResponse grInstructionlistList(@RequestBody List<GrInstructionlist> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knInstructionlistList(data));
    }

    @RequestMapping("/gr-fixedcost-list")
    public AppResponse grFixedcostList(@RequestBody List<GrFixedcost> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knFixedcostList(data));
    }

    @RequestMapping("/gr-knitcosthead-list")
    public AppResponse grKnitcostheadList(@RequestBody List<GrKnitcosthead> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knKnitcostheadList(data));
    }

    @RequestMapping("/gr-paymentcharge-list")
    public AppResponse grPaymentchargeList(@RequestBody List<GrPaymentcharge> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knPaymentchargeList(data));
    }

    @RequestMapping("/in-item-list")
    public AppResponse inItemList(@RequestBody List<InItem> data) {
        return AppResponse.build(HttpStatus.OK).body(service.inItemList(data));
    }

    @RequestMapping("/gr-team-list")
    public AppResponse grTeamList(@RequestBody List<GrTeam> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knTeamList(data));
    }

    @RequestMapping("/gr-prod-sms-company-list")
    public AppResponse grProdSmsCompanyList(@RequestBody List<GrProdSmsCompany> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knProdSmsCompanyList(data));
    }

    @RequestMapping("/gr-commission-list")
    public AppResponse grCommissionList(@RequestBody List<GrCommission> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knCommissionList(data));
    }

    @RequestMapping("/gr-buyerstyle-category-list")
    public AppResponse grBuyerstyleCategoryList(@RequestBody List<GrBuyerstyleCategory> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knBuyerstyleCategoryList(data));
    }

    @RequestMapping("/gr-process-list")
    public AppResponse grProcessList(@RequestBody List<GrProcess> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knProcessList(data));
    }

    @RequestMapping("/gr-additional-merchant-list")
    public AppResponse grAdditionalMerchantList(@RequestBody List<GrAdditionalMerchant> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knAdditionalMerchantList(data));
    }

    @RequestMapping("/gr-markerplanlevel-list")
    public AppResponse grMarkerplanlevelList(@RequestBody List<GrMarkerplanlevel> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knMarkerplanlevelList(data));
    }

    @RequestMapping("/gr-gmttype-list")
    public AppResponse grGmttypeList(@RequestBody List<GrGmttype> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knGmttypeList(data));
    }

    @RequestMapping("/gr-paymentterm-list")
    public AppResponse grPaymenttermList(@RequestBody List<GrPaymentterm> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knPaymenttermList(data));
    }

    @RequestMapping("/gr-tenor-list")
    public AppResponse grTenorList(@RequestBody List<GrTenor> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knTenorList(data));
    }

    @RequestMapping("/gr-embcosthead-list")
    public AppResponse grEmbcostheadList(@RequestBody List<GrEmbcosthead> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knEmbcostheadList(data));
    }

    @RequestMapping("/gr-printcosthead-list")
    public AppResponse grPrintcostheadList(@RequestBody List<GrPrintcosthead> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knPrintcostheadList(data));
    }

    @RequestMapping("/gr-hourprod-single")
    public AppResponse grHourprodSingle(@RequestBody GrHourprod data) {
        return AppResponse.build(HttpStatus.OK).body(service.knHourprodSingle(data));
    }

    @RequestMapping("/in-composition-list")
    public AppResponse inCompositionList(@RequestBody List<InComposition> data) {
        return AppResponse.build(HttpStatus.OK).body(service.inCompositionList(data));
    }

    @RequestMapping("/gr-costhead-bulletin-list")
    public AppResponse grCostheadBulletinList(@RequestBody List<GrCostheadBulletin> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knCostheadBulletinList(data));
    }

    @RequestMapping("/gr-floorwise-acc-holder-list")
    public AppResponse grFloorwiseAccHolderList(@RequestBody List<GrFloorwiseAccHolder> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knFloorwiseAccHolderList(data));
    }

    @RequestMapping("/gr-empskillgrade-list")
    public AppResponse grEmpskillgradeList(@RequestBody List<GrEmpskillgrade> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knEmpskillgradeList(data));
    }

    @RequestMapping("/gr-cutcausegroup-list")
    public AppResponse grCutcausegroupList(@RequestBody List<GrCutcausegroup> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knCutcausegroupList(data));
    }

    @RequestMapping("/gr-hour-list")
    public AppResponse grHourList(@RequestBody List<GrHour> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knHourList(data));
    }

    @RequestMapping("/gr-prodhourtemp-single")
    public AppResponse grProdhourtempSingle(@RequestBody GrProdhourtemp data) {
        return AppResponse.build(HttpStatus.OK).body(service.knProdhourtempSingle(data));
    }

    @RequestMapping("/gr-bblcduedays-list")
    public AppResponse grBblcduedaysList(@RequestBody List<GrBblcduedays> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knBblcduedaysList(data));
    }

    @RequestMapping("/gr-dhuuser-single")
    public AppResponse grDhuuserSingle(@RequestBody GrDhuuser data) {
        return AppResponse.build(HttpStatus.OK).body(service.knDhuuserSingle(data));
    }

    @RequestMapping("/gr-dhuline-list")
    public AppResponse grDhulineList(@RequestBody List<GrDhuline> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knDhulineList(data));
    }
    
    @RequestMapping("/gr-cuttable-list")
    public AppResponse grCuttableList(@RequestBody List<GrDhucuttable> data) {
        return AppResponse.build(HttpStatus.OK).body(service.knCuttableList(data));
    }
}
