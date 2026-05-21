package com.pridesyserp.gr.service;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.gr.dao.GR2702Dao;
import java.util.Calendar;
import java.util.HashMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;

/**
 *
 * @author masum
 */
@Service
public class GR2702Service {

	private static Logger logger = LoggerFactory.getLogger(GR2702Service.class);

	@Autowired
	ModelService modelService;

	@Autowired
	private CommonService commonService;

	@Autowired
	private GR2702Dao gr2702Dao;

	public AppResponse getLineIdNames(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> row = gr2702Dao.getLineIdNames(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, row);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getCuttingQty(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> row = gr2702Dao.getCuttingQty(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, row);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getAchieveQty(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> row = gr2702Dao.getAchieveQty(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, row);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getTrimStatus(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> row = gr2702Dao.getTrimStatus(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, row);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getVirtualLineStatus() throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Map<String, Object> row = gr2702Dao.getVirtualLineStatus();

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, row);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getPlansByLine(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> row = gr2702Dao.getPlansByLine(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, row);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getMachineRequirements(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> row = gr2702Dao.getMachineRequirements(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, row);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getAllPendingBatch(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> row = gr2702Dao.getAllPendingBatch(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, row);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getAllPendingColorList(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> row = gr2702Dao.getAllPendingColorList(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, row);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse allPendingBatchCentral(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> row = gr2702Dao.allPendingBatchCentral(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, row);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse centralPlanRevoke(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int status = gr2702Dao.centralPlanRevoke(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, status);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse queueProcedure(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Boolean isColorWiseChck = ParserUtils.getBoolean(params, KEY.IS_COLOR_WISE_CHCK);
			Map<String, Object> status = new HashMap<>();

			if (isColorWiseChck) {
				status = gr2702Dao.colorMoveProcedure(params);
			} else {
				status = gr2702Dao.queueProcedure(params);
			}

			return AppResponse.build(HttpStatus.OK).body(status);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse adjustPlanProcedure(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int status = gr2702Dao.adjustPlanProcedure(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, status);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getPlanDetails(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> status = gr2702Dao.getPlanDetails(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, status);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse returnToQueueProcedure(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int status = gr2702Dao.returnToQueueProcedure(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, status);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse returnToPendingBatchProcedure(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int status = gr2702Dao.returnToPendingBatchProcedure(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, status);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getQueuedBatchList(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> status = gr2702Dao.getQueuedBatchList(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, status);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse splitEqualProcedure(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int status = gr2702Dao.splitEqualProcedure(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, status);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse planSubmitProcedure(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Map<String, Object> status = gr2702Dao.planSubmitProcedure(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, status);
				result.put(KEY.META_DATA, "NULL_VALUE");
				result.put("OUT_RESPONSE", status);
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse planSubmitOnBoardProcedure(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int status = gr2702Dao.planSubmitOnBoardProcedure(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, status);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse planMoveProcedureProcedure(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int status = gr2702Dao.planMoveProcedureProcedure(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, status);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getPlanStatusColors() throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> rows = gr2702Dao.getPlanStatusColors();

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, rows);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getAllPlansByCompany(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> rows = gr2702Dao.getAllPlansByCompany(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, rows);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getLearningCarve() throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> rows = gr2702Dao.getLearningCarve();

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, rows);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse lineRearrangeProcedure(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int status = gr2702Dao.lineRearrangeProcedure(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, status);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getBatchPlanStatus(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> rows = gr2702Dao.getBatchPlanStatus(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, rows);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}
			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse setUpTemplateMethod(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			String methodNo = gr2702Dao.setUpTemplateMethod(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put("PLANMETHOD_NO", methodNo);
				result.put(KEY.DATA, null);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse updateSetUpTemplateMethod(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			gr2702Dao.updateSetUpTemplateMethod(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, "SETUP TEMPLATE UPDATED");
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse setUpTemplateMethodDetails(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {
			Map<String, Object> result = new HashMap<>();

			result = gr2702Dao.setUpTemplateMethodDetails(params);

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse updateSetUpTemplateMethodDetails(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Map<String, Object> result = new HashMap<>();

			result = gr2702Dao.updateSetUpTemplateMethodDetails(params);

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse deleteMethodForLearningCarve(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Map<String, Object> result = new HashMap<>();

			result = gr2702Dao.deleteMethodForLearningCarve(params);

			return AppResponse.build(HttpStatus.OK).body(result);

		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse deleteMethodDetailsForLearningCarve(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {
			Map<String, Object> result = new HashMap<>();

			result = gr2702Dao.deleteMethodDetailsForLearningCarve(params);

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getPOList(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> rows = gr2702Dao.getPOList(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, rows);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse ladderPlanProcedure(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int status = gr2702Dao.ladderPlanProcedure(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, status);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}
			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse createBatch(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			gr2702Dao.createBatch(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put("MESSAGE", "PROCESS ENDED SUCCESSFULLY");
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse calendarChangeProcedure(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Map<String, Object> data = gr2702Dao.calendarChangeProcedure(params);

			Map<String, Object> result = new HashMap<>();

			try {
				result.put(KEY.DATA, data);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getSuggestedBatchName(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> rows = gr2702Dao.getSuggestedBatchName(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, rows);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse setPlanTarget(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			gr2702Dao.setPlanTarget(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put("MESSAGE", "PROCESS ENDED SUCCESSFULLY");
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse prodSettledProcedure(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			gr2702Dao.prodSettledProcedure(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put("MESSAGE", "PROCESS ENDED SUCCESSFULLY");
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse splitQuantity(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			gr2702Dao.splitQuantity(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put("MESSAGE", "PROCESS ENDED SUCCESSFULLY");
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse updateCuttingSizeProcedure(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			gr2702Dao.updateCuttingSizeProcedure(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put("MESSAGE", "PROCESS ENDED SUCCESSFULLY");
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse setTargetplanHalt(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int i = gr2702Dao.setTargetplanHalt(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put("MESSAGE", "PROCESS ENDED SUCCESSFULLY");
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse targetplanHaltRevoke(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int i = gr2702Dao.targetplanHaltRevoke(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put("MESSAGE", "PROCESS ENDED SUCCESSFULLY");
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse setChangeExtraPct(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int i = gr2702Dao.setChangeExtraPct(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put("MESSAGE", "PROCESS ENDED SUCCESSFULLY");
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse cutSettledProcedure(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int i = gr2702Dao.cutSettledProcedure(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put("MESSAGE", "PROCESS ENDED SUCCESSFULLY");
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse cutUnsettledProcedure(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int i = gr2702Dao.cutUnsettledProcedure(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put("MESSAGE", "PROCESS ENDED SUCCESSFULLY");
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse splitPlanColor(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Map<String, Object> i = gr2702Dao.splitPlanColor(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, i);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getPlanPendingPo(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> rows = gr2702Dao.getPlanPendingPo(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, rows);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getCompanies(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> rows = gr2702Dao.getCompanies(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, rows);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse pendingToPoNoAdjust(Map<String, Object> params) throws Exception {
		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Map<String, Object> i = gr2702Dao.pendingToPoNoAdjust(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put("MESSAGE", "PROCESS ENDED SUCCESSFULLY");
				result.put(KEY.META_DATA, "NULL_VALUE");
				result.put("OUT_RESPONSE", i);
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}
			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getAutoBatch(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {
			Map<String, Object> row = gr2702Dao.getAutoBatch(params);
			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, row);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}
			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse isCentralPlanner(Map<String, Object> params) throws Exception {
		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Map<String, Object> row = gr2702Dao.isCentralPlanner(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, row);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getPlanWitoutProd(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Map<String, Object> row = gr2702Dao.getPlanWitoutProd(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, row);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getCalChange(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Map<String, Object> row = gr2702Dao.getCalChange(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, row);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse updatePendingDetail(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Boolean isColorWiseChck = ParserUtils.getBoolean(params, KEY.IS_COLOR_WISE_CHCK);
			Map<String, Object> status = gr2702Dao.updatePendingDetail(params);
			;

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, status);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse batchReloadProcedure(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Boolean isColorWiseChck = ParserUtils.getBoolean(params, KEY.IS_COLOR_WISE_CHCK);
			int status = gr2702Dao.batchReloadProcedure(params);
			;

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, status);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getProductionCalendar(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> rows = gr2702Dao.getProductionCalendar(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, rows);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse updateProductionCalendar(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Boolean isColorWiseChck = ParserUtils.getBoolean(params, KEY.IS_COLOR_WISE_CHCK);
			Map<String, Object> status = gr2702Dao.updateProductionCalendar(params);
			;

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, status);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getLinesWorkingHoursSave(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Boolean isColorWiseChck = ParserUtils.getBoolean(params, KEY.IS_COLOR_WISE_CHCK);
			Map<String, Object> status = gr2702Dao.getLinesWorkingHoursSave(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, status);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getLinesWorkingHours(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> rows = gr2702Dao.getLinesWorkingHours(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, rows);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse pendingToPlanQty(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Map<String, Object> i = gr2702Dao.pendingToPlanQty(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, i);
//                result.put("MESSAGE", "PROCESS ENDED SUCCESSFULLY");
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse batchInActive(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			gr2702Dao.batchInActive(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put("MESSAGE", "PROCESS ENDED SUCCESSFULLY");
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getOrderDetail(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> rows = gr2702Dao.getOrderDetail(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, rows);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse copyCalendarForMultipleCompany(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int i = gr2702Dao.copyCalendarForMultipleCompany(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put("MESSAGE", "PROCESS ENDED SUCCESSFULLY");
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse splitQueuedPlan(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Map<String, Object> result = new HashMap<>();

			result = gr2702Dao.splitQueuedPlan(params);

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse planMergeProcedure(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();

		try {

			Map<String, Object> rows = gr2702Dao.planMergeProcedure(params);

			return AppResponse.build(HttpStatus.OK).body(rows);

		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		}

	}

	public AppResponse queueBatchInactive(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int status;

			status = gr2702Dao.queueBatchInactive(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, status);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse planActiveResponse(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int status;

			status = gr2702Dao.planActiveResponse(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, status);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse batchActive(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int status;

			status = gr2702Dao.batchActive(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, status);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse setCentralPlans(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Map<String, Object> result = new HashMap<>();

			Map<String, Object> data = new HashMap<>();

			data = gr2702Dao.setCentralPlans(params);

			try {
				result.put(KEY.DATA, data);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getLinesWorkingHoursUpdate(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {
			Map<String, Object> result = new HashMap<>();
			Map<String, Object> status = gr2702Dao.getLinesWorkingHoursUpdate(params);

			try {
				result.put(KEY.DATA, status);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse saveExtraCutPercent(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {
			Map<String, Object> result = new HashMap<>();
			int status = gr2702Dao.saveExtraCutPercent(params);

			try {
				result.put(KEY.DATA, status);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse accHolderNameList(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> rows = gr2702Dao.accHolderNameList(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, rows);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse merchandiserList(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> rows = gr2702Dao.merchandiserList(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, rows);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse seasonsByBuyer(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> rows = gr2702Dao.seasonsByBuyer(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, rows);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getAllCompanies(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> rows = gr2702Dao.getAllCompanies(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, rows);
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse getOneColorMultiplePart(Map<String, Object> params) throws Exception {

		try {

			Map<String, Object> rows = gr2702Dao.getOneColorMultiplePart(params);

			return AppResponse.build(HttpStatus.OK).body(rows);

		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		}
	}

	public AppResponse projectionCenterPlan(Map<String, Object> params) throws Exception {

		try {
			Map<String, Object> status = gr2702Dao.projectionCenterPlan(params);
			return AppResponse.build(HttpStatus.OK).body(status);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		}
	}

	public AppResponse projectionCenterPlanRevoke(Map<String, Object> params) throws Exception {

		try {
			Map<String, Object> status = gr2702Dao.projectionCenterPlanRevoke(params);
			return AppResponse.build(HttpStatus.OK).body(status);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		}
	}

	public AppResponse projectionMoveToQueue(Map<String, Object> params) throws Exception {

		try {
			Map<String, Object> status = gr2702Dao.projectionMoveToQueue(params);
			return AppResponse.build(HttpStatus.OK).body(status);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		}
	}

	public AppResponse pendingToprojectionPoAdjust(Map<String, Object> params) throws Exception {

		try {
			Map<String, Object> status = gr2702Dao.pendingToprojectionPoAdjust(params);
			return AppResponse.build(HttpStatus.OK).body(status);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		}
	}

	public AppResponse setPlanMerge(Map<String, Object> params) {
		try {
			Map<String, Object> status = gr2702Dao.setPlanMerge(params);
			return AppResponse.build(HttpStatus.OK).body(status);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		}
	}

	public AppResponse projToRegMoveToQueue(Map<String, Object> params) {
		try {
			Map<String, Object> status = gr2702Dao.projToRegMoveToQueue(params);
			return AppResponse.build(HttpStatus.OK).body(status);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		}
	}

	public AppResponse projToRegMoveToBoard(Map<String, Object> params) {
		try {
			Map<String, Object> status = gr2702Dao.projToRegMoveToBoard(params);
			return AppResponse.build(HttpStatus.OK).body(status);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		}
	}

	public AppResponse setHaltProjectionPlan(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int i = gr2702Dao.setHaltProjectionPlan(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put("MESSAGE", "PROCESS ENDED SUCCESSFULLY");
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse setHaltProjectionPlanRevoke(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int i = gr2702Dao.setHaltProjectionPlanRevoke(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put("MESSAGE", "PROCESS ENDED SUCCESSFULLY");
				result.put(KEY.META_DATA, "NULL_VALUE");
			} catch (Exception ex) {
				logger.info("JSON_EXCEPTION " + ex.getMessage());
			}

			return AppResponse.build(HttpStatus.OK).body(result);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse planMoveToQueue(Map<String, Object> params) {
		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Boolean isColorWiseChck = ParserUtils.getBoolean(params, KEY.IS_COLOR_WISE_CHCK);
			Map<String, Object> status = new HashMap<>();

			if (isColorWiseChck) {
				status = gr2702Dao.planColorMoveToQueue(params);
			} else {
				status = gr2702Dao.planMoveToQueue(params);
			}

			return AppResponse.build(HttpStatus.OK).body(status);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}

	public AppResponse pendingBalToPlanQtyAdjust(Map<String, Object> params) {
		long startTime = Calendar.getInstance().getTimeInMillis();
		try {
			Map<String, Object> status = gr2702Dao.pendingBalToPlanQtyAdjust(params);
			return AppResponse.build(HttpStatus.OK).body(status);
		} catch (Exception ex) {
			logger.debug("EXCEPTION " + ex.getMessage());
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
		} finally {
			logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
					+ (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
		}
	}
}
