package com.pridesyserp.gr.dao;

import java.util.List;
import java.util.Map;

import com.pridesyserp.core.model.AppResponse;

/**
 *
 * @author masum
 */
public interface GR2702Dao extends BaseDao {

	public List<Map<String, Object>> getProductionPlanRegister(Map<String, Object> params);

	public List<Map<String, Object>> getPoDetails(Map<String, Object> params);

	public List<Map<String, Object>> getCapacityUtilization();

	public List<Map<String, Object>> getCapacityUtilizationSummery();

	public List<Map<String, Object>> getProductionCalendar(Map<String, Object> params);

	public Map<String, Object> updateProductionCalendar(Map<String, Object> params);

	public List<Map<String, Object>> getCapacityUtilizationByClockHour(Map<String, Object> params);

	public List<Map<String, Object>> getLineIdNames(Map<String, Object> params);

	public List<Map<String, Object>> getCuttingQty(Map<String, Object> params);

	public List<Map<String, Object>> getAchieveQty(Map<String, Object> params);

	public List<Map<String, Object>> getPlansByLine(Map<String, Object> params);

	public List<Map<String, Object>> getAllPlansByCompany(Map<String, Object> params);

	public List<Map<String, Object>> getMachineRequirements(Map<String, Object> params);

	public List<Map<String, Object>> getTrimStatus(Map<String, Object> params);

	public Map<String, Object> getVirtualLineStatus();

	public List<Map<String, Object>> getBatchPlanStatus(Map<String, Object> params);

	public int lineRearrangeProcedure(Map<String, Object> params);

	public List<Map<String, Object>> getAllPendingBatch(Map<String, Object> params);

	public List<Map<String, Object>> getAllPendingColorList(Map<String, Object> params);

	public List<Map<String, Object>> allPendingBatchCentral(Map<String, Object> params);

	public Map<String, Object> queueProcedure(Map<String, Object> params);

	public Map<String, Object> colorMoveProcedure(Map<String, Object> params);

	public int adjustPlanProcedure(Map<String, Object> params);

	public int returnToQueueProcedure(Map<String, Object> params);

	public Map<String, Object> splitQueuedPlan(Map<String, Object> params);

	public List<Map<String, Object>> getQueuedBatchList(Map<String, Object> params);

	public Map<String, Object> planSubmitProcedure(Map<String, Object> params);

	public int planSubmitOnBoardProcedure(Map<String, Object> params);

	public int planMoveProcedureProcedure(Map<String, Object> params);

	public List<Map<String, Object>> getPlanStatusColors();

	public List<Map<String, Object>> getPlanDetails(Map<String, Object> params);

	public int returnToPendingBatchProcedure(Map<String, Object> params);

	public int centralPlanRevoke(Map<String, Object> params);

	public int ladderPlanProcedure(Map<String, Object> params);

	public int updateCuttingSizeProcedure(Map<String, Object> params);

	public int lineInputStaetDayUpdate(Map<String, Object> params);

	/**
	 *
	 * @param params
	 * @return
	 */
	public int copyCalendarForMultipleCompany(Map<String, Object> params);

	public int splitEqualProcedure(Map<String, Object> params);

	public int splitCustomProcedure(String userNo, String planDetailId, String splitNo, String splitValues);

	public List<Map<String, Object>> getLearningCarve();

	public String setUpTemplateMethod(Map<String, Object> params);

	public void updateSetUpTemplateMethod(Map<String, Object> params);

	public Map<String, Object> setUpTemplateMethodDetails(Map<String, Object> params);

	public Map<String, Object> updateSetUpTemplateMethodDetails(Map<String, Object> params);

	public Map<String, Object> deleteMethodForLearningCarve(Map<String, Object> params);

	public Map<String, Object> deleteMethodDetailsForLearningCarve(Map<String, Object> params);

	public List<Map<String, Object>> getPOList(Map<String, Object> params);

	public void createBatch(Map<String, Object> params);

	public Map<String, Object> calendarChangeProcedure(Map<String, Object> params);

	public List<Map<String, Object>> getSuggestedBatchName(Map<String, Object> params);

	public void setPlanTarget(Map<String, Object> params);

	public void splitQuantity(Map<String, Object> params);

	public int setTargetplanHalt(Map<String, Object> params);

	public int targetplanHaltRevoke(Map<String, Object> params);

	public List<Map<String, Object>> getCompanies(Map<String, Object> params);

	public int setChangeExtraPct(Map<String, Object> params);

	public int cutSettledProcedure(Map<String, Object> params);

	public Map<String, Object> splitPlanColor(Map<String, Object> params);

	public int prodSettledProcedure(Map<String, Object> params);

	public List<Map<String, Object>> getPlanPendingPo(Map<String, Object> params);

//    public int pendingToPoNoAdjust(Map<String, Object> params);
	public Map<String, Object> pendingToPoNoAdjust(Map<String, Object> params);

	public Map<String, Object> getAutoBatch(Map<String, Object> params);

	public Map<String, Object> isCentralPlanner(Map<String, Object> params);

	public Map<String, Object> getPlanWitoutProd(Map<String, Object> params);

	public Map<String, Object> getCalChange(Map<String, Object> params);

	public Map<String, Object> updatePendingDetail(Map<String, Object> params);

	public int batchReloadProcedure(Map<String, Object> params);

	public Map<String, Object> getLinesWorkingHoursSave(Map<String, Object> params);

	public List<Map<String, Object>> getLinesWorkingHours(Map<String, Object> params);

	public int cutUnsettledProcedure(Map<String, Object> params);

	public Map<String, Object> pendingToPlanQty(Map<String, Object> params);

	public void batchInActive(Map<String, Object> params);

	public List<Map<String, Object>> getOrderDetail(Map<String, Object> params);

	public Map<String, Object> planMergeProcedure(Map<String, Object> params);

	public int queueBatchInactive(Map<String, Object> params);

	public int planActiveResponse(Map<String, Object> params);

	public int batchActive(Map<String, Object> params);

//    public int setCentralPlans(Map<String, Object> params);
	public Map<String, Object> setCentralPlans(Map<String, Object> params);

	public Map<String, Object> getLinesWorkingHoursUpdate(Map<String, Object> params);

	public int saveExtraCutPercent(Map<String, Object> params);

	public List<Map<String, Object>> accHolderNameList(Map<String, Object> params);

	public List<Map<String, Object>> merchandiserList(Map<String, Object> params);

	public List<Map<String, Object>> seasonsByBuyer(Map<String, Object> params);

	public List<Map<String, Object>> getAllCompanies(Map<String, Object> params);

	public Map<String, Object> getOneColorMultiplePart(Map<String, Object> params);

	public Map<String, Object> projectionCenterPlan(Map<String, Object> params);

	public Map<String, Object> projectionCenterPlanRevoke(Map<String, Object> params);

	public Map<String, Object> projectionMoveToQueue(Map<String, Object> params);

	public Map<String, Object> pendingToprojectionPoAdjust(Map<String, Object> params);

	public Map<String, Object> setPlanMerge(Map<String, Object> params);

	public Map<String, Object> projToRegMoveToQueue(Map<String, Object> params);

	public Map<String, Object> projToRegMoveToBoard(Map<String, Object> params);

	public int setHaltProjectionPlan(Map<String, Object> params);

	public int setHaltProjectionPlanRevoke(Map<String, Object> params);

	public Map planMoveToQueue(Map<String, Object> params);

	public Map planColorMoveToQueue(Map<String, Object> params);
	
	public Map pendingBalToPlanQtyAdjust(Map<String, Object> params);

}
