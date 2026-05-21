package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.jpa.entity.GrAdditionalMerchant;
import com.pridesyserp.gr.jpa.entity.GrAllowBookcompany;
import com.pridesyserp.gr.jpa.entity.GrArtworktype;
import com.pridesyserp.gr.jpa.entity.GrBblcduedays;
import com.pridesyserp.gr.jpa.entity.GrBuyerstyleCategory;
import com.pridesyserp.gr.jpa.entity.GrCentralplanner;
import com.pridesyserp.gr.jpa.entity.GrCommission;
import com.pridesyserp.gr.jpa.entity.GrConsumptionrate;
import com.pridesyserp.gr.jpa.entity.GrCosthead;
import com.pridesyserp.gr.jpa.entity.GrCostheadBulletin;
import com.pridesyserp.gr.jpa.entity.GrCountry;
import com.pridesyserp.gr.jpa.entity.GrCutcausegroup;
import com.pridesyserp.gr.jpa.entity.GrCuttingtable;
import com.pridesyserp.gr.jpa.entity.GrDhucuttable;
import com.pridesyserp.gr.jpa.entity.GrDhufloor;
import com.pridesyserp.gr.jpa.entity.GrDhuline;
import com.pridesyserp.gr.jpa.entity.GrDhuuser;
import com.pridesyserp.gr.jpa.entity.GrEmbcosthead;
import com.pridesyserp.gr.jpa.entity.GrEmpskillgrade;
import com.pridesyserp.gr.jpa.entity.GrFixedcost;
import com.pridesyserp.gr.jpa.entity.GrFloorwiseAccHolder;
import com.pridesyserp.gr.jpa.entity.GrGmttype;
import com.pridesyserp.gr.jpa.entity.GrHour;
import com.pridesyserp.gr.jpa.entity.GrHourprod;
import com.pridesyserp.gr.jpa.entity.GrInstructionlist;
import com.pridesyserp.gr.jpa.entity.GrKnitcosthead;
import com.pridesyserp.gr.jpa.entity.GrMarkerplanlevel;
import com.pridesyserp.gr.jpa.entity.GrMerchantOrdersourcetype;
import com.pridesyserp.gr.jpa.entity.GrPaymentcharge;
import com.pridesyserp.gr.jpa.entity.GrPaymentterm;
import com.pridesyserp.gr.jpa.entity.GrPiecerateperiod;
import com.pridesyserp.gr.service.GR1101Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.jpa.entity.GrPort;
import com.pridesyserp.gr.jpa.entity.GrPrintcosthead;
import com.pridesyserp.gr.jpa.entity.GrProcess;
import com.pridesyserp.gr.jpa.entity.GrProdSmsCompany;
import com.pridesyserp.gr.jpa.entity.GrProdhourtemp;
import com.pridesyserp.gr.jpa.entity.GrRejectcause;
import com.pridesyserp.gr.jpa.entity.GrTeam;
import com.pridesyserp.gr.jpa.entity.GrTenor;
import com.pridesyserp.gr.jpa.entity.GrUomrelation;
import com.pridesyserp.gr.jpa.entity.GrUsedplace;
import com.pridesyserp.gr.jpa.entity.InComposition;
import com.pridesyserp.gr.jpa.entity.InItem;

@RestController
@RequestMapping(value = {"/gr/gr1101"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1101Controller extends BaseController {

    @Autowired
    GR1101Service service;

    @RequestMapping("/gr-port-list")
    public AppResponse grPortList(@RequestBody List<Map<String, Object>> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grPortList(data));
    }

    @RequestMapping("/gr-rejectcause-list")
    public AppResponse grRejectcauseList(@RequestBody List<Map<String, Object>> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grRejectcauseList(data));
    }

    @RequestMapping("/gr-piecerateperiod-list")
    public AppResponse grPiecerateperiodList(@RequestBody List<GrPiecerateperiod> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grPiecerateperiodList(data));
    }

    @RequestMapping("/gr-country-list")
    public AppResponse grCountryList(@RequestBody List<GrCountry> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grCountryList(data));
    }

    @RequestMapping("/gr-usedplace-list")
    public AppResponse grUsedplaceList(@RequestBody List<GrUsedplace> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grUsedplaceList(data));
    }

    @RequestMapping("/gr-artworktype-single")
    public AppResponse grArtworktypeSingle(@RequestBody GrArtworktype data) {
        return AppResponse.build(HttpStatus.OK).body(service.grArtworktypeSingle(data));
    }

    @RequestMapping("/gr-centralplanner-list")
    public AppResponse grCentralplannerList(@RequestBody List<GrCentralplanner> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grCentralplannerList(data));
    }

    @RequestMapping("/gr-costhead-list")
    public AppResponse grCostheadList(@RequestBody List<GrCosthead> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grCostheadList(data));
    }

    @RequestMapping("/gr-allow-bookcompany-list")
    public AppResponse grAllowBookcompanyList(@RequestBody List<GrAllowBookcompany> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grAllowBookcompanyList(data));
    }

    @RequestMapping("/gr-merchant-ordersourcetype-list")
    public AppResponse grMerchantOrdersourcetypeList(@RequestBody List<GrMerchantOrdersourcetype> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grMerchantOrdersourcetypeList(data));
    }

    @RequestMapping("/gr-consumptionrate-list")
    public AppResponse grConsumptionrateList(@RequestBody List<GrConsumptionrate> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grConsumptionrateList(data));
    }

    @RequestMapping("/gr-cuttingtable-single")
    public AppResponse grCuttingtableSingle(@RequestBody GrCuttingtable data) {
        return AppResponse.build(HttpStatus.OK).body(service.grCuttingtableSingle(data));
    }

    @RequestMapping("/gr-uomrelation-list")
    public AppResponse grUomrelationList(@RequestBody List<GrUomrelation> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grUomrelationList(data));
    }

    @RequestMapping("/gr-instructionlist-list")
    public AppResponse grInstructionlistList(@RequestBody List<GrInstructionlist> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grInstructionlistList(data));
    }

    @RequestMapping("/gr-fixedcost-list")
    public AppResponse grFixedcostList(@RequestBody List<GrFixedcost> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grFixedcostList(data));
    }

    @RequestMapping("/gr-knitcosthead-list")
    public AppResponse grKnitcostheadList(@RequestBody List<GrKnitcosthead> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grKnitcostheadList(data));
    }

    @RequestMapping("/gr-paymentcharge-list")
    public AppResponse grPaymentchargeList(@RequestBody List<GrPaymentcharge> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grPaymentchargeList(data));
    }

    @RequestMapping("/in-item-list")
    public AppResponse inItemList(@RequestBody List<InItem> data) {
        return AppResponse.build(HttpStatus.OK).body(service.inItemList(data));
    }

    @RequestMapping("/gr-team-list")
    public AppResponse grTeamList(@RequestBody List<GrTeam> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grTeamList(data));
    }

    @RequestMapping("/gr-prod-sms-company-list")
    public AppResponse grProdSmsCompanyList(@RequestBody List<GrProdSmsCompany> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grProdSmsCompanyList(data));
    }

    @RequestMapping("/gr-commission-list")
    public AppResponse grCommissionList(@RequestBody List<GrCommission> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grCommissionList(data));
    }

    @RequestMapping("/gr-buyerstyle-category-list")
    public AppResponse grBuyerstyleCategoryList(@RequestBody List<GrBuyerstyleCategory> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grBuyerstyleCategoryList(data));
    }

    @RequestMapping("/gr-process-list")
    public AppResponse grProcessList(@RequestBody List<GrProcess> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grProcessList(data));
    }

    @RequestMapping("/gr-additional-merchant-list")
    public AppResponse grAdditionalMerchantList(@RequestBody List<GrAdditionalMerchant> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grAdditionalMerchantList(data));
    }

    @RequestMapping("/gr-markerplanlevel-list")
    public AppResponse grMarkerplanlevelList(@RequestBody List<GrMarkerplanlevel> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grMarkerplanlevelList(data));
    }

    @RequestMapping("/gr-gmttype-list")
    public AppResponse grGmttypeList(@RequestBody List<GrGmttype> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grGmttypeList(data));
    }

    @RequestMapping("/gr-paymentterm-list")
    public AppResponse grPaymenttermList(@RequestBody List<GrPaymentterm> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grPaymenttermList(data));
    }

    @RequestMapping("/gr-tenor-list")
    public AppResponse grTenorList(@RequestBody List<GrTenor> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grTenorList(data));
    }

    @RequestMapping("/gr-embcosthead-list")
    public AppResponse grEmbcostheadList(@RequestBody List<GrEmbcosthead> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grEmbcostheadList(data));
    }

    @RequestMapping("/gr-printcosthead-list")
    public AppResponse grPrintcostheadList(@RequestBody List<GrPrintcosthead> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grPrintcostheadList(data));
    }

    @RequestMapping("/gr-hourprod-single")
    public AppResponse grHourprodSingle(@RequestBody GrHourprod data) {
        return AppResponse.build(HttpStatus.OK).body(service.grHourprodSingle(data));
    }

    @RequestMapping("/in-composition-list")
    public AppResponse inCompositionList(@RequestBody List<InComposition> data) {
        return AppResponse.build(HttpStatus.OK).body(service.inCompositionList(data));
    }

    @RequestMapping("/gr-costhead-bulletin-list")
    public AppResponse grCostheadBulletinList(@RequestBody List<GrCostheadBulletin> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grCostheadBulletinList(data));
    }

    @RequestMapping("/gr-floorwise-acc-holder-list")
    public AppResponse grFloorwiseAccHolderList(@RequestBody List<GrFloorwiseAccHolder> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grFloorwiseAccHolderList(data));
    }

    @RequestMapping("/gr-empskillgrade-list")
    public AppResponse grEmpskillgradeList(@RequestBody List<GrEmpskillgrade> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grEmpskillgradeList(data));
    }

    @RequestMapping("/gr-cutcausegroup-list")
    public AppResponse grCutcausegroupList(@RequestBody List<GrCutcausegroup> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grCutcausegroupList(data));
    }

    @RequestMapping("/gr-hour-list")
    public AppResponse grHourList(@RequestBody List<GrHour> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grHourList(data));
    }

    @RequestMapping("/gr-prodhourtemp-single")
    public AppResponse grProdhourtempSingle(@RequestBody GrProdhourtemp data) {
        return AppResponse.build(HttpStatus.OK).body(service.grProdhourtempSingle(data));
    }

    @RequestMapping("/gr-bblcduedays-list")
    public AppResponse grBblcduedaysList(@RequestBody List<GrBblcduedays> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grBblcduedaysList(data));
    }

    @RequestMapping("/gr-dhuuser-single")
    public AppResponse grDhuuserSingle(@RequestBody GrDhuuser data) {
        return AppResponse.build(HttpStatus.OK).body(service.grDhuuserSingle(data));
    }

    @RequestMapping("/gr-dhuline-list")
    public AppResponse grDhulineList(@RequestBody List<GrDhuline> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grDhulineList(data));
    }
    
    @RequestMapping("/gr-cuttable-list")
    public AppResponse grCuttableList(@RequestBody List<GrDhucuttable> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grCuttableList(data));
    }

    //#API_SECTION#
}
