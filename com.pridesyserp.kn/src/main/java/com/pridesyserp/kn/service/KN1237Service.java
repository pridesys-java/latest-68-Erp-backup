package com.pridesyserp.kn.service;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.kn.dao.KN1237Dao;
import java.util.Calendar;
import java.util.HashMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;

/**
 *
 * @author masum
 */
@Service
public class KN1237Service {

	private static Logger logger = LoggerFactory.getLogger(KN1237Service.class);

	@Autowired
	ModelService modelService;

	@Autowired
	private CommonService commonService;

	@Autowired
	private KN1237Dao kn1237Dao;

	public AppResponse getLineIdNames(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> row = kn1237Dao.getLineIdNames(params);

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

			List<Map<String, Object>> row = kn1237Dao.getCuttingQty(params);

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

			List<Map<String, Object>> row = kn1237Dao.getAchieveQty(params);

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

			List<Map<String, Object>> row = kn1237Dao.getTrimStatus(params);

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

			Map<String, Object> row = kn1237Dao.getVirtualLineStatus();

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

			List<Map<String, Object>> row = kn1237Dao.getPlansByLine(params);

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

			List<Map<String, Object>> row = kn1237Dao.getMachineRequirements(params);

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

			List<Map<String, Object>> row = kn1237Dao.getAllPendingBatch(params);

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

			List<Map<String, Object>> row = kn1237Dao.getAllPendingColorList(params);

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

			List<Map<String, Object>> row = kn1237Dao.allPendingBatchCentral(params);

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

			int status = kn1237Dao.centralPlanRevoke(params);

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
			int status;

			if (isColorWiseChck) {
				status = kn1237Dao.colorMoveProcedure(params);
			} else {
				status = kn1237Dao.queueProcedure(params);
			}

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

	public AppResponse adjustPlanProcedure(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int status = kn1237Dao.adjustPlanProcedure(params);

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

			List<Map<String, Object>> status = kn1237Dao.getPlanDetails(params);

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

			int status = kn1237Dao.returnToQueueProcedure(params);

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

			int status = kn1237Dao.returnToPendingBatchProcedure(params);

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

			List<Map<String, Object>> status = kn1237Dao.getQueuedBatchList(params);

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

			int status = kn1237Dao.splitEqualProcedure(params);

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

			Map<String, Object> status = kn1237Dao.planSubmitProcedure(params);

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, params);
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

			int status = kn1237Dao.planSubmitOnBoardProcedure(params);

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

			int status = kn1237Dao.planMoveProcedureProcedure(params);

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

			List<Map<String, Object>> rows = kn1237Dao.getPlanStatusColors();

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

			List<Map<String, Object>> rows = kn1237Dao.getAllPlansByCompany(params);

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

			List<Map<String, Object>> rows = kn1237Dao.getLearningCarve();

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

			int status = kn1237Dao.lineRearrangeProcedure(params);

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

			List<Map<String, Object>> rows = kn1237Dao.getBatchPlanStatus(params);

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

			String methodNo = kn1237Dao.setUpTemplateMethod(params);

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

			kn1237Dao.updateSetUpTemplateMethod(params);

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

			result = kn1237Dao.setUpTemplateMethodDetails(params);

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

			result = kn1237Dao.updateSetUpTemplateMethodDetails(params);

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

			result = kn1237Dao.deleteMethodForLearningCarve(params);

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

			result = kn1237Dao.deleteMethodDetailsForLearningCarve(params);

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

			List<Map<String, Object>> rows = kn1237Dao.getPOList(params);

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

			int status = kn1237Dao.ladderPlanProcedure(params);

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

			kn1237Dao.createBatch(params);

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

			Map<String, Object> data = kn1237Dao.calendarChangeProcedure(params);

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

			List<Map<String, Object>> rows = kn1237Dao.getSuggestedBatchName(params);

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

			kn1237Dao.setPlanTarget(params);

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

			kn1237Dao.prodSettledProcedure(params);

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

			kn1237Dao.splitQuantity(params);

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

			kn1237Dao.updateCuttingSizeProcedure(params);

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

			int i = kn1237Dao.setTargetplanHalt(params);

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

			int i = kn1237Dao.targetplanHaltRevoke(params);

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

			int i = kn1237Dao.setChangeExtraPct(params);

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

			int i = kn1237Dao.cutSettledProcedure(params);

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

			int i = kn1237Dao.cutUnsettledProcedure(params);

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

			Map<String, Object> i = kn1237Dao.splitPlanColor(params);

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

			List<Map<String, Object>> rows = kn1237Dao.getPlanPendingPo(params);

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

			List<Map<String, Object>> rows = kn1237Dao.getCompanies(params);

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

			int i = kn1237Dao.pendingToPoNoAdjust(params);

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

	public AppResponse getAutoBatch(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {
			Map<String, Object> row = kn1237Dao.getAutoBatch(params);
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

			Map<String, Object> row = kn1237Dao.isCentralPlanner(params);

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

			Map<String, Object> row = kn1237Dao.getPlanWitoutProd(params);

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

			Map<String, Object> row = kn1237Dao.getCalChange(params);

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
			Map<String, Object> status = kn1237Dao.updatePendingDetail(params);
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
			int status = kn1237Dao.batchReloadProcedure(params);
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

			List<Map<String, Object>> rows = kn1237Dao.getProductionCalendar(params);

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
			Map<String, Object> status = kn1237Dao.updateProductionCalendar(params);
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
			Map<String, Object> status = kn1237Dao.getLinesWorkingHoursSave(params);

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

			List<Map<String, Object>> rows = kn1237Dao.getLinesWorkingHours(params);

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

			Map<String, Object> i = kn1237Dao.pendingToPlanQty(params);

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

			kn1237Dao.batchInActive(params);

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

			List<Map<String, Object>> rows = kn1237Dao.getOrderDetail(params);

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

			int i = kn1237Dao.copyCalendarForMultipleCompany(params);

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

			int status = kn1237Dao.splitQueuedPlan(params);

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

	public AppResponse planMergeProcedure(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int status;

			status = kn1237Dao.planMergeProcedure(params);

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

	public AppResponse queueBatchInactive(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int status;

			status = kn1237Dao.queueBatchInactive(params);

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

			status = kn1237Dao.planActiveResponse(params);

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

			status = kn1237Dao.batchActive(params);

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

			data = kn1237Dao.setCentralPlans(params);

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
			Map<String, Object> status = kn1237Dao.getLinesWorkingHoursUpdate(params);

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
			int status = kn1237Dao.saveExtraCutPercent(params);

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

			List<Map<String, Object>> rows = kn1237Dao.accHolderNameList(params);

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

			List<Map<String, Object>> rows = kn1237Dao.merchandiserList(params);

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

			List<Map<String, Object>> rows = kn1237Dao.seasonsByBuyer(params);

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

			List<Map<String, Object>> rows = kn1237Dao.getAllCompanies(params);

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

	@Transactional
	public AppResponse setPlanHaltGrantDtlMethod(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int status = kn1237Dao.setPlanHaltGrantDtlMethod(params);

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

	@Transactional
	public AppResponse setPlanHaltRevokeDtlMethod(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int status = kn1237Dao.setPlanHaltRevokeDtlMethod(params);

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

	@Transactional
	public AppResponse learningCurveSmvInsert(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int status = kn1237Dao.learningCurveSmvInsert(params);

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

	@Transactional
	public AppResponse learningCurveSmvUpdate(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int status = kn1237Dao.learningCurveSmvUpdate(params);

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

	@Transactional
	public AppResponse learningCurveSmvDelete(Map<String, Object> params) {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int status = kn1237Dao.learningCurveSmvDelete(params);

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

	public AppResponse planMoveToQueue(Map<String, Object> params) {
		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Boolean isColorWiseChck = ParserUtils.getBoolean(params, KEY.IS_COLOR_WISE_CHCK);
			Map<String, Object> status = new HashMap<>();

			if (isColorWiseChck) {
				status = kn1237Dao.planColorMoveToQueue(params);
			} else {
				status = kn1237Dao.planMoveToQueue(params);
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

}
