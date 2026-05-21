package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR2702Service;
import java.sql.Connection;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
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
@RequestMapping(value = { "/gr/report" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Gr2702Controller extends BaseController {

	@Autowired
	private GR2702Service gr2702service;

	@RequestMapping(value = "/gr2702/lineIds")
	public AppResponse getLineIdNames(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getLineIdNames(params);
	}

	@RequestMapping(value = "/gr2702/get-cutting-qty")
	public AppResponse getCuttingQty(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getCuttingQty(params);
	}

	@RequestMapping(value = "/gr2702/get-achieve-qty")
	public AppResponse getAchieveQty(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getAchieveQty(params);
	}

	@RequestMapping(value = "/gr2702/trim-status")
	public AppResponse getTrimStatus(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getTrimStatus(params);
	}

	@RequestMapping(value = "/gr2702/get-virtual-line-status")
	public AppResponse getVirtualLineStatus() throws Exception {
		return gr2702service.getVirtualLineStatus();
	}

	@RequestMapping(value = "/gr2702/plans")
	public AppResponse getPlansByLine(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getPlansByLine(params);
	}

	@RequestMapping(value = "/gr2702/machine-requirements")
	public AppResponse getMachineRequirements(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getMachineRequirements(params);
	}

	@RequestMapping(value = "/gr2702/allPendingBatch")
	public AppResponse getAllPendingBatch(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getAllPendingBatch(params);
	}

	@RequestMapping(value = "/gr2702/allPendingColorList")
	public AppResponse getAllPendingColorList(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getAllPendingColorList(params);
	}

	@RequestMapping(value = "/gr2702/allPendingBatchCentral")
	public AppResponse allPendingBatchCentral(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.allPendingBatchCentral(params);
	}

	@RequestMapping(value = "/gr2702/central_plan_revoke")
	public AppResponse centralPlanRevoke(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.centralPlanRevoke(params);
	}

	@RequestMapping(value = "/gr2702/moveToQueue")
	public AppResponse queueProcedure(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.queueProcedure(params);
	}

	@RequestMapping(value = "/gr2702/adjust-plan")
	public AppResponse adjustPlanProcedure(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.adjustPlanProcedure(params);
	}

	@RequestMapping(value = "/gr2702/planDetails")
	public AppResponse getPlanDetails(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getPlanDetails(params);
	}

	@RequestMapping(value = "/gr2702/returnToQueue")
	public AppResponse returnToQueueProcedure(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.returnToQueueProcedure(params);
	}

	@RequestMapping(value = "/gr2702/returnToPending")
	public AppResponse returnToPendingBatchProcedure(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.returnToPendingBatchProcedure(params);
	}

	@RequestMapping(value = "/gr2702/queuedBatchList")
	public AppResponse getQueuedBatchList(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getQueuedBatchList(params);
	}

	@RequestMapping(value = "/gr2702/splitEqual")
	public AppResponse splitEqualProcedure(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.splitEqualProcedure(params);
	}

	@RequestMapping(value = "/gr2702/submitPlan")
	public AppResponse planSubmitProcedure(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.planSubmitProcedure(params);
	}

	@RequestMapping(value = "/gr2702/submitPlanOnBoard")
	public AppResponse planSubmitOnBoardProcedure(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.planSubmitOnBoardProcedure(params);
	}

	@RequestMapping(value = "/gr2702/plan-move-forward")
	public AppResponse planMoveProcedureProcedure(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.planMoveProcedureProcedure(params);
	}

	@RequestMapping(value = "/gr2702/planStatusColors")
	public AppResponse getPlanStatusColors() throws Exception {
		return gr2702service.getPlanStatusColors();
	}

	@RequestMapping(value = "/gr2702/allPlans")
	public AppResponse getAllPlansByCompany(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getAllPlansByCompany(params);
	}

	@RequestMapping(value = "/gr2702/learning-curve")
	public AppResponse getLearningCarve() throws Exception {
		return gr2702service.getLearningCarve();
	}

	@RequestMapping(value = "/gr2702/re-arrange-line")
	public AppResponse lineRearrangeProcedure(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.lineRearrangeProcedure(params);
	}

	@RequestMapping(value = "/gr2702/batch-plan-status")
	public AppResponse getBatchPlanStatus(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getBatchPlanStatus(params);
	}

	@RequestMapping(value = "/gr2702/learning-curve/template-setup/method/add")
	public AppResponse setUpTemplateMethod(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.setUpTemplateMethod(params);
	}

	@RequestMapping(value = "/gr2702/learning-curve/template-setup/method/update")
	public AppResponse updateSetUpTemplateMethod(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.updateSetUpTemplateMethod(params);
	}

	@RequestMapping(value = "/gr2702/learning-curve/template-setup/method-dtl/add")
	public AppResponse setUpTemplateMethodDetails(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.setUpTemplateMethodDetails(params);
	}

	@RequestMapping(value = "/gr2702/learning-curve/template-setup/method-dtl/update")
	public AppResponse updateSetUpTemplateMethodDetails(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.updateSetUpTemplateMethodDetails(params);
	}

	@RequestMapping(value = "/gr2702/learning-curve/template-setup/method/delete")
	public AppResponse deleteMethodForLearningCarve(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.deleteMethodForLearningCarve(params);
	}

	@RequestMapping(value = "/gr2702/learning-curve/template-setup/method-dtl/delete")
	public AppResponse deleteMethodDetailsForLearningCarve(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.deleteMethodDetailsForLearningCarve(params);
	}

	@RequestMapping(value = "/gr2702/po-list")
	public AppResponse getPOList(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getPOList(params);
	}

	@RequestMapping(value = "/gr2702/updateLadderPlan")
	public AppResponse ladderPlanProcedure(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.ladderPlanProcedure(params);
	}

	@RequestMapping(value = "/gr2702/create-batch")
	public AppResponse createBatch(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.createBatch(params);
	}

	@RequestMapping(value = "/gr2702/calendar-change")
	public AppResponse calendarChangeProcedure(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.calendarChangeProcedure(params);
	}

	@RequestMapping(value = "/gr2702/suggest-po")
	public AppResponse getSuggestedBatchName(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getSuggestedBatchName(params);
	}

	@RequestMapping(value = "/gr2702/ladder-plans/set-target")
	public AppResponse setPlanTarget(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.setPlanTarget(params);
	}

	@RequestMapping(value = "/gr2702/splitCustom")
	public AppResponse splitQuantity(@RequestBody Map<String, Object> params) throws Exception {

		return gr2702service.splitQuantity(params);

	}

	@RequestMapping(value = "/gr2702/pProdbatchSizeInsertUpdate")
	public AppResponse updateCuttingSizeProcedure(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.updateCuttingSizeProcedure(params);
	}

	@RequestMapping("/gr2702/halt-target-plan")
	public AppResponse setTargetplanHalt(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.setTargetplanHalt(params);
	}

	@RequestMapping("/gr2702/halt-target-plan-revoke")
	public AppResponse targetplanHaltRevoke(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.targetplanHaltRevoke(params);
	}

	@RequestMapping("/gr2702/halt-projection-plan")
	public AppResponse setHaltProjectionPlan(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.setHaltProjectionPlan(params);
	}

	@RequestMapping("/gr2702/halt-projection-plan-revoke")
	public AppResponse setHaltProjectionPlanRevoke(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.setHaltProjectionPlanRevoke(params);
	}

	@RequestMapping("/gr2702/companies")
	public AppResponse getCompanies(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getCompanies(params);
	}

	@RequestMapping("/gr2702/set-change-extra-pct")
	public AppResponse setChangeExtraPct(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.setChangeExtraPct(params);
	}

	@RequestMapping("/gr2702/set-cut-settled")
	public AppResponse cutSettledProcedure(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.cutSettledProcedure(params);
	}

	@RequestMapping("/gr2702/set-cut-unsettled")
	public AppResponse cutUnsettledProcedure(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.cutUnsettledProcedure(params);
	}

	@RequestMapping("/gr2702/split-plan-color")
	public AppResponse splitPlanColor(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.splitPlanColor(params);
	}

	@RequestMapping("/gr2702/set-prod-settled")
	public AppResponse prodSettledProcedure(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.prodSettledProcedure(params);
	}

	@RequestMapping("/gr2702/get-plan-pending-po")
	public AppResponse getPlanPendingPo(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getPlanPendingPo(params);
	}

	@RequestMapping("/gr2702/pending-to-po-no-adjust")
	public AppResponse pendingToPoNoAdjust(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.pendingToPoNoAdjust(params);
	}

	@RequestMapping("/gr2702/get-auto-batch")
	public AppResponse getAutoBatch(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getAutoBatch(params);
	}

	@RequestMapping("/gr2702/is-central-planner")
	public AppResponse isCentralPlanner(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.isCentralPlanner(params);
	}

	@RequestMapping("/gr2702/plan-without-prod")
	public AppResponse getPlanWitoutProd(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getPlanWitoutProd(params);
	}

	@RequestMapping("/gr2702/get-calendar-change")
	public AppResponse getCalChange(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getCalChange(params);
	}

	@RequestMapping("/gr2702/update-pending-detail")
	public AppResponse updatePendingDetail(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.updatePendingDetail(params);
	}

	@RequestMapping("/gr2702/batch-reload")
	public AppResponse batchReloadProcedure(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.batchReloadProcedure(params);
	}

	@RequestMapping("/gr2702/production-calendar")
	public AppResponse getProductionCalendar(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getProductionCalendar(params);
	}

	@RequestMapping("/gr2702/production-calendar/update")
	public AppResponse updateProductionCalendar(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.updateProductionCalendar(params);
	}

	@RequestMapping("/gr2702/lines-whrs-insert")
	public AppResponse getLinesWorkingHoursSave(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getLinesWorkingHoursSave(params);
	}

	@RequestMapping("/gr2702/lines-whrs")
	public AppResponse getLinesWorkingHours(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getLinesWorkingHours(params);
	}

	@RequestMapping("/gr2702/pending-to-plan-qty")
	public AppResponse pendingToPlanQty(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.pendingToPlanQty(params);
	}

	@RequestMapping(value = "/gr2702/set-batch-inactive")
	public AppResponse batchInActive(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.batchInActive(params);
	}

	@RequestMapping("/gr2702/order-detail")
	public AppResponse getOrderDetail(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getOrderDetail(params);
	}

	@RequestMapping("/gr2702/copyCalenderToMultipleCompany")
	public AppResponse copyCalendarForMultipleCompany(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.copyCalendarForMultipleCompany(params);
	}

	@RequestMapping(value = "/gr2702/split-queued-plan")
	public AppResponse splitQueuedPlan(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.splitQueuedPlan(params);
	}

	@RequestMapping(value = "/gr2702/plan-merge")
	public AppResponse planMergeProcedure(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.planMergeProcedure(params);
	}

	@RequestMapping(value = "/gr2702/set-queue-batch-inactive")
	public AppResponse queueBatchInactive(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.queueBatchInactive(params);
	}

	@RequestMapping(value = "/gr2702/plan-set-active")
	public AppResponse planActiveResponse(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.planActiveResponse(params);
	}

	@RequestMapping(value = "/gr2702/set-batch-active")
	public AppResponse batchActive(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.batchActive(params);
	}

	@RequestMapping(value = "/gr2702/set-central-plans")
	public AppResponse setCentralPlans(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.setCentralPlans(params);
	}

	@RequestMapping(value = "/gr2702/lines-whrs-update")
	public AppResponse getLinesWorkingHoursUpdate(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getLinesWorkingHoursUpdate(params);
	}

	@RequestMapping(value = "/gr2702/saveExtraCutPercent")
	public AppResponse saveExtraCutPercent(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.saveExtraCutPercent(params);
	}

	@RequestMapping(value = "/gr2702/acc-holder-name-list")
	public AppResponse accHolderNameList(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.accHolderNameList(params);
	}

	@RequestMapping(value = "/gr2702/merchandiser-list")
	public AppResponse merchandiserList(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.merchandiserList(params);

	}

	@RequestMapping(value = "/gr2702/seasons-by-buyer")
	public AppResponse seasonsByBuyer(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.seasonsByBuyer(params);
	}

	@RequestMapping(value = "/gr2702/get-all-companies")
	public AppResponse getAllCompanies(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getAllCompanies(params);
	}

	@RequestMapping(value = "/gr2702/one_color_multiple_part")
	public AppResponse getOneColorMultiplePart(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.getOneColorMultiplePart(params);

	}

	@RequestMapping(value = "/gr2702/set-central-plans-projection")
	public AppResponse projectionCenterPlan(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.projectionCenterPlan(params);
	}

	@RequestMapping(value = "/gr2702/central_plan_revoke-projection")
	public AppResponse projectionCenterPlanRevoke(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.projectionCenterPlanRevoke(params);
	}

	@RequestMapping(value = "/gr2702/moveToQueue-projection")
	public AppResponse projectionMoveToQueue(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.projectionMoveToQueue(params);
	}

	@RequestMapping(value = "/gr2702/pending-to-po-no-adjust-projection")
	public AppResponse pendingToprojectionPoAdjust(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.pendingToprojectionPoAdjust(params);
	}

	@RequestMapping(value = "/gr2702/set-plan-merge")
	public AppResponse setPlanMerge(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.setPlanMerge(params);
	}

	@RequestMapping(value = "/gr2702/proj-to-reg-move-to-queue")
	public AppResponse projToRegMoveToQueue(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.projToRegMoveToQueue(params);
	}

	@RequestMapping(value = "/gr2702/proj-to-reg-move-to-board")
	public AppResponse projToRegMoveToBoard(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.projToRegMoveToBoard(params);
	}

	@RequestMapping(value = "/gr2702/plan-move-to-queue")
	public AppResponse planMoveToQueue(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.planMoveToQueue(params);
	}
	
	@RequestMapping(value = "/gr2702/pending-bal-to-plan-qty-adjust")
	public AppResponse pendingBalToPlanQtyAdjust(@RequestBody Map<String, Object> params) throws Exception {
		return gr2702service.pendingBalToPlanQtyAdjust(params);
	}


}
