package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.kn.service.KN1237Service;
import java.sql.Connection;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author masum
 */
@RestController
@RequestMapping(value = {"/kn/report"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Kn1237Controller extends BaseController {

    @Autowired
    private KN1237Service kn1237service;

    @RequestMapping(value = "/kn1237/lineIds")
    public AppResponse getLineIdNames(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.getLineIdNames(params);

    }

    @RequestMapping(value = "/kn1237/get-cutting-qty")
    public AppResponse getCuttingQty(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.getCuttingQty(params);

    }

    @RequestMapping(value = "/kn1237/get-achieve-qty")
    public AppResponse getAchieveQty(@RequestBody Map<String, Object> params) throws Exception {
        return kn1237service.getAchieveQty(params);
    }

    @RequestMapping(value = "/kn1237/trim-status")
    public AppResponse getTrimStatus(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.getTrimStatus(params);

    }

    @RequestMapping(value = "/kn1237/get-virtual-line-status")
    public AppResponse getVirtualLineStatus() throws Exception {

        return kn1237service.getVirtualLineStatus();

    }

    @RequestMapping(value = "/kn1237/plans")
    public AppResponse getPlansByLine(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.getPlansByLine(params);

    }

    @RequestMapping(value = "/kn1237/machine-requirements")
    public AppResponse getMachineRequirements(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.getMachineRequirements(params);

    }

    @RequestMapping(value = "/kn1237/allPendingBatch")
    public AppResponse getAllPendingBatch(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.getAllPendingBatch(params);

    }

    @RequestMapping(value = "/kn1237/allPendingColorList")
    public AppResponse getAllPendingColorList(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.getAllPendingColorList(params);

    }

    @RequestMapping(value = "/kn1237/allPendingBatchCentral")
    public AppResponse allPendingBatchCentral(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.allPendingBatchCentral(params);

    }

    @RequestMapping(value = "/kn1237/central_plan_revoke")
    public AppResponse centralPlanRevoke(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.centralPlanRevoke(params);

    }

    @RequestMapping(value = "/kn1237/moveToQueue")
    public AppResponse queueProcedure(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.queueProcedure(params);

    }

    @RequestMapping(value = "/kn1237/adjust-plan")
    public AppResponse adjustPlanProcedure(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.adjustPlanProcedure(params);

    }

    @RequestMapping(value = "/kn1237/planDetails")
    public AppResponse getPlanDetails(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.getPlanDetails(params);

    }

    @RequestMapping(value = "/kn1237/returnToQueue")
    public AppResponse returnToQueueProcedure(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.returnToQueueProcedure(params);

    }

    @RequestMapping(value = "/kn1237/returnToPending")
    public AppResponse returnToPendingBatchProcedure(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.returnToPendingBatchProcedure(params);

    }

    @RequestMapping(value = "/kn1237/queuedBatchList")
    public AppResponse getQueuedBatchList(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.getQueuedBatchList(params);

    }

    @RequestMapping(value = "/kn1237/splitEqual")
    public AppResponse splitEqualProcedure(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.splitEqualProcedure(params);

    }

    @RequestMapping(value = "/kn1237/submitPlan")
    public AppResponse planSubmitProcedure(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.planSubmitProcedure(params);

    }

    @RequestMapping(value = "/kn1237/submitPlanOnBoard")
    public AppResponse planSubmitOnBoardProcedure(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.planSubmitOnBoardProcedure(params);

    }

    @RequestMapping(value = "/kn1237/plan-move-forward")
    public AppResponse planMoveProcedureProcedure(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.planMoveProcedureProcedure(params);

    }

    @RequestMapping(value = "/kn1237/planStatusColors")
    public AppResponse getPlanStatusColors() throws Exception {

        return kn1237service.getPlanStatusColors();

    }

    @RequestMapping(value = "/kn1237/allPlans")
    public AppResponse getAllPlansByCompany(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.getAllPlansByCompany(params);

    }

    @RequestMapping(value = "/kn1237/learning-curve")
    public AppResponse getLearningCarve() throws Exception {

        return kn1237service.getLearningCarve();

    }

    @RequestMapping(value = "/kn1237/re-arrange-line")
    public AppResponse lineRearrangeProcedure(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.lineRearrangeProcedure(params);

    }

    @RequestMapping(value = "/kn1237/batch-plan-status")
    public AppResponse getBatchPlanStatus(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.getBatchPlanStatus(params);

    }

    @RequestMapping(value = "/kn1237/learning-curve/template-setup/method/add")
    public AppResponse setUpTemplateMethod(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.setUpTemplateMethod(params);

    }

    @RequestMapping(value = "/kn1237/learning-curve/template-setup/method/update")
    public AppResponse updateSetUpTemplateMethod(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.updateSetUpTemplateMethod(params);

    }

    @RequestMapping(value = "/kn1237/learning-curve/template-setup/method-dtl/add")
    public AppResponse setUpTemplateMethodDetails(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.setUpTemplateMethodDetails(params);

    }

    @RequestMapping(value = "/kn1237/learning-curve/template-setup/method-dtl/update")
    public AppResponse updateSetUpTemplateMethodDetails(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.updateSetUpTemplateMethodDetails(params);

    }

    @RequestMapping(value = "/kn1237/learning-curve/template-setup/method/delete")
    public AppResponse deleteMethodForLearningCarve(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.deleteMethodForLearningCarve(params);

    }

    @RequestMapping(value = "/kn1237/learning-curve/template-setup/method-dtl/delete")
    public AppResponse deleteMethodDetailsForLearningCarve(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.deleteMethodDetailsForLearningCarve(params);

    }

    @RequestMapping(value = "/kn1237/po-list")
    public AppResponse getPOList(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.getPOList(params);

    }

    @RequestMapping(value = "/kn1237/updateLadderPlan")
    public AppResponse ladderPlanProcedure(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.ladderPlanProcedure(params);

    }

    @RequestMapping(value = "/kn1237/create-batch")
    public AppResponse createBatch(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.createBatch(params);

    }

    @RequestMapping(value = "/kn1237/calendar-change")
    public AppResponse calendarChangeProcedure(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.calendarChangeProcedure(params);

    }

    @RequestMapping(value = "/kn1237/suggest-po")
    public AppResponse getSuggestedBatchName(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.getSuggestedBatchName(params);

    }

    @RequestMapping(value = "/kn1237/ladder-plans/set-target")
    public AppResponse setPlanTarget(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.setPlanTarget(params);

    }

    @RequestMapping(value = "/kn1237/splitCustom")
    public AppResponse splitQuantity(@RequestBody Map<String, Object> params) throws Exception {

        return kn1237service.splitQuantity(params);

    }
    
    @RequestMapping(value = "/kn1237/pProdbatchSizeInsertUpdate")
    public AppResponse updateCuttingSizeProcedure(@RequestBody Map<String, Object> params) throws Exception {
        return kn1237service.updateCuttingSizeProcedure(params);
    }

    @RequestMapping("/kn1237/halt-target-plan")
    public AppResponse setTargetplanHalt(@RequestBody Map<String, Object> params) throws Exception  {
        return kn1237service.setTargetplanHalt(params);
    }

    @RequestMapping("/kn1237/halt-target-plan-revoke")
    public AppResponse targetplanHaltRevoke(@RequestBody Map<String, Object> params) throws Exception  {
        return kn1237service.targetplanHaltRevoke(params);
    }

    @RequestMapping("/kn1237/companies")
    public AppResponse getCompanies(@RequestBody Map<String, Object> params) throws Exception  {
        return kn1237service.getCompanies(params);
    }

    @RequestMapping("/kn1237/set-change-extra-pct")
    public AppResponse setChangeExtraPct(@RequestBody Map<String, Object> params) throws Exception  {
        return kn1237service.setChangeExtraPct(params);
    }

    @RequestMapping("/kn1237/set-cut-settled")
    public AppResponse cutSettledProcedure(@RequestBody Map<String, Object> params) throws Exception  {
        return kn1237service.cutSettledProcedure(params);
    }

    @RequestMapping("/kn1237/set-cut-unsettled")
    public AppResponse cutUnsettledProcedure(@RequestBody Map<String, Object> params) throws Exception  {
        return kn1237service.cutUnsettledProcedure(params);
    }

    @RequestMapping("/kn1237/split-plan-color")
    public AppResponse splitPlanColor(@RequestBody Map<String, Object> params) throws Exception  {
        return kn1237service.splitPlanColor(params);
    }

    @RequestMapping("/kn1237/set-prod-settled")
    public AppResponse prodSettledProcedure(@RequestBody Map<String, Object> params) throws Exception  {
        return kn1237service.prodSettledProcedure(params);
    }

    @RequestMapping("/kn1237/get-plan-pending-po")
    public AppResponse getPlanPendingPo(@RequestBody Map<String, Object> params) throws Exception  {
        return kn1237service.getPlanPendingPo(params);
    }

    @RequestMapping("/kn1237/pending-to-po-no-adjust")
    public AppResponse pendingToPoNoAdjust(@RequestBody Map<String, Object> params) throws Exception  {
        return kn1237service.pendingToPoNoAdjust(params);
    }

    @RequestMapping("/kn1237/get-auto-batch")
    public AppResponse getAutoBatch(@RequestBody Map<String, Object> params) throws Exception  {
        return kn1237service.getAutoBatch(params);
    }

    @RequestMapping("/kn1237/is-central-planner")
    public AppResponse isCentralPlanner(@RequestBody Map<String, Object> params) throws Exception  {
        return kn1237service.isCentralPlanner(params);
    }

    @RequestMapping("/kn1237/plan-without-prod")
    public AppResponse getPlanWitoutProd(@RequestBody Map<String, Object> params) throws Exception  {
        return kn1237service.getPlanWitoutProd(params);
    }

    @RequestMapping("/kn1237/get-calendar-change")
    public AppResponse getCalChange(@RequestBody Map<String, Object> params) throws Exception  {
        return kn1237service.getCalChange(params);
    }

    @RequestMapping("/kn1237/update-pending-detail")
    public AppResponse updatePendingDetail(@RequestBody Map<String, Object> params) throws Exception  {
        return kn1237service.updatePendingDetail(params);
    }

    @RequestMapping("/kn1237/batch-reload")
    public AppResponse batchReloadProcedure(@RequestBody Map<String, Object> params) throws Exception  {
        return kn1237service.batchReloadProcedure(params);
    }

    @RequestMapping("/kn1237/production-calendar")
    public AppResponse getProductionCalendar(@RequestBody Map<String, Object> params) throws Exception  {
        return kn1237service.getProductionCalendar(params);
    }

    @RequestMapping("/kn1237/production-calendar/update")
    public AppResponse updateProductionCalendar(@RequestBody Map<String, Object> params) throws Exception  {
        return kn1237service.updateProductionCalendar(params);
    }

    @RequestMapping("/kn1237/lines-whrs-insert")
    public AppResponse getLinesWorkingHoursSave(@RequestBody Map<String, Object> params) throws Exception  {
        return kn1237service.getLinesWorkingHoursSave(params);
    }

    @RequestMapping("/kn1237/lines-whrs")
    public AppResponse getLinesWorkingHours(@RequestBody Map<String, Object> params) throws Exception  {
        return kn1237service.getLinesWorkingHours(params);
    }

    @RequestMapping("/kn1237/pending-to-plan-qty")
    public AppResponse pendingToPlanQty(@RequestBody Map<String, Object> params) throws Exception  {
        return kn1237service.pendingToPlanQty(params);
    }

    @RequestMapping(value = "/kn1237/set-batch-inactive")
    public AppResponse batchInActive(@RequestBody Map<String, Object> params) throws Exception {
        return kn1237service.batchInActive(params);
    }

    @RequestMapping("/kn1237/order-detail")
    public AppResponse getOrderDetail(@RequestBody Map<String, Object> params) throws Exception  {
        return kn1237service.getOrderDetail(params);
    }

    @RequestMapping("/kn1237/copyCalenderToMultipleCompany")
    public AppResponse copyCalendarForMultipleCompany(@RequestBody Map<String, Object> params) throws Exception  {
        return kn1237service.copyCalendarForMultipleCompany(params);
    }

    @RequestMapping(value = "/kn1237/split-queued-plan")
    public AppResponse splitQueuedPlan(@RequestBody Map<String, Object> params) throws Exception {
        return kn1237service.splitQueuedPlan(params);
    }


    @RequestMapping(value = "/kn1237/plan-merge")
    public AppResponse planMergeProcedure(@RequestBody Map<String, Object> params) throws Exception {
        return kn1237service.planMergeProcedure(params);
    }


    @RequestMapping(value = "/kn1237/set-queue-batch-inactive")
    public AppResponse queueBatchInactive(@RequestBody Map<String, Object> params) throws Exception {
        return kn1237service.queueBatchInactive(params);
    }


    @RequestMapping(value = "/kn1237/plan-set-active")
    public AppResponse planActiveResponse(@RequestBody Map<String, Object> params) throws Exception {
        return kn1237service.planActiveResponse(params);
    }


    @RequestMapping(value = "/kn1237/set-batch-active")
    public AppResponse batchActive(@RequestBody Map<String, Object> params) throws Exception {
        return kn1237service.batchActive(params);
    }

    @RequestMapping(value = "/kn1237/set-central-plans")
    public AppResponse setCentralPlans(@RequestBody Map<String, Object> params) throws Exception {
        return kn1237service.setCentralPlans(params);
    }

    @RequestMapping(value = "/kn1237/lines-whrs-update")
    public AppResponse getLinesWorkingHoursUpdate(@RequestBody Map<String, Object> params) throws Exception {
        return kn1237service.getLinesWorkingHoursUpdate(params);
    }
    
    @RequestMapping(value = "/kn1237/saveExtraCutPercent")
    public AppResponse saveExtraCutPercent(@RequestBody Map<String, Object> params) throws Exception {
        return kn1237service.saveExtraCutPercent(params);

    }
    
    @RequestMapping(value = "/kn1237/acc-holder-name-list")
    public AppResponse accHolderNameList(@RequestBody Map<String, Object> params) throws Exception {
        return kn1237service.accHolderNameList(params);

    }
    
    @RequestMapping(value = "/kn1237/merchandiser-list")
    public AppResponse merchandiserList(@RequestBody Map<String, Object> params) throws Exception {
        return kn1237service.merchandiserList(params);

    }
    
    @RequestMapping(value = "/kn1237/seasons-by-buyer")
    public AppResponse seasonsByBuyer(@RequestBody Map<String, Object> params) throws Exception {
        return kn1237service.seasonsByBuyer(params);

    }
    
    @RequestMapping(value = "/kn1237/get-all-companies")
    public AppResponse getAllCompanies(@RequestBody Map<String, Object> params) throws Exception {
        return kn1237service.getAllCompanies(params);

    }
    
    @RequestMapping("/kn1237/plan-halt-revoke-dtl")
    public AppResponse setPlanHaltRevokeDtlMethod(@RequestBody Map<String,Object> data) {
        return AppResponse.build(HttpStatus.OK).body(kn1237service.setPlanHaltRevokeDtlMethod(data));
    }

    @RequestMapping("/kn1237/plan-halt-grant-dtl")
    public AppResponse setPlanHaltGrantDtlMethod(@RequestBody Map<String,Object> data) {
        return AppResponse.build(HttpStatus.OK).body(kn1237service.setPlanHaltGrantDtlMethod(data));
    }

    @RequestMapping("/kn1237/learning_curve_smv_insert")
    public AppResponse learningCurveSmvInsert(@RequestBody Map<String,Object> data) {
        return AppResponse.build(HttpStatus.OK).body(kn1237service.learningCurveSmvInsert(data));
    }

    @RequestMapping("/kn1237/learning_curve_smv_update")
    public AppResponse learningCurveSmvUpdate(@RequestBody Map<String,Object> data) {
        return AppResponse.build(HttpStatus.OK).body(kn1237service.learningCurveSmvUpdate(data));
    }

    @RequestMapping("/kn1237/learning_curve_smv_delete")
    public AppResponse learningCurveSmvDelete(@RequestBody Map<String,Object> data) {
        return AppResponse.build(HttpStatus.OK).body(kn1237service.learningCurveSmvDelete(data));
    }
    
    @RequestMapping(value = "/kn1237/plan-move-to-queue")
	public AppResponse planMoveToQueue(@RequestBody Map<String, Object> params) throws Exception {
		return kn1237service.planMoveToQueue(params);
	}


}
