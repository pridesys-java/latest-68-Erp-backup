package com.pridesyserp.gr.service;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.gr.dao.GR1196Dao;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

import com.pridesyserp.gr.jpa.entity.GrCapacityplan;
import com.pridesyserp.gr.jpa.entity.GrCapacityplandtl;
import com.pridesyserp.gr.jpa.entity.GrCapacityplanfloordtl;
import com.pridesyserp.gr.jpa.entity.GrLocalAgent;
import com.pridesyserp.gr.jpa.repo.GrCapacityplanRepo;
import com.pridesyserp.gr.jpa.repo.GrCapacityplandtlRepo;
import com.pridesyserp.gr.jpa.repo.GrCapacityplanfloordtlRepo;
import com.pridesyserp.gr.jpa.repo.GrLocalAgentRepo;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
//#IMPORT_SECTION#

@Service
public class GR1196Service {

	private static Logger logger = LoggerFactory.getLogger(GR2702Service.class);

	@Autowired
	ModelService modelService;

	@Autowired
	private CommonService commonService;

	@Autowired
	private GrCapacityplanRepo grCapacityplanRepo;

	@Autowired
	private GrCapacityplandtlRepo grCapacityplandtlRepo;

	@Autowired
	private GrCapacityplanfloordtlRepo grCapacityplanfloordtlRepo;

	@Autowired
	GR1196Dao gr1196Dao;

	public AppResponse getCompanies(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> row = gr1196Dao.getCompanies(params);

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

	public AppResponse getAccountHolders(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> row = gr1196Dao.getAccountHolders(params);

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

	public AppResponse copyCapacityMonth(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Map<String, Object> row = gr1196Dao.copyCapacityMonth(params);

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

	public AppResponse capacitiesByMonth(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> row = gr1196Dao.capacitiesByMonth(params);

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

	public AppResponse getCapacity(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> row = gr1196Dao.getCapacity(params);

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

	public AppResponse addCapacityMonth(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Map<String, Object> status = gr1196Dao.addCapacityMonth(params);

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

	public AppResponse updateCapacityMonth(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Map<String, Object> status = gr1196Dao.updateCapacityMonth(params);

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

	public AppResponse removeCapacityMonth(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int status = gr1196Dao.removeCapacityMonth(params);

			Map<String, Object> statusRes = new HashMap<>();
			statusRes.put("P_OUT_CODE", "001");
			statusRes.put("P_OUT_MSG", "Information Deleted Successfully");
			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, statusRes);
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

	public AppResponse capacityAllocationsByMonth(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			List<Map<String, Object>> row = gr1196Dao.capacityAllocationsByMonth(params);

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

	public AppResponse getCapacityAllocation(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Map<String, Object> row = gr1196Dao.getCapacityAllocation(params);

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

	public AppResponse addCapacityAllocation(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Map<String, Object> status = gr1196Dao.addCapacityAllocation(params);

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

	public AppResponse updateCapacityAllocation(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Map<String, Object> status = gr1196Dao.updateCapacityAllocation(params);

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

	public AppResponse removeCapacityAllocation(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int status = gr1196Dao.removeCapacityAllocation(params);

			Map<String, Object> statusRes = new HashMap<>();
			statusRes.put("P_OUT_CODE", "001");
			statusRes.put("P_OUT_MSG", "Information Deleted Successfully");

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, statusRes);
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

	public AppResponse planFloorDtlInsert(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Map<String, Object> row = gr1196Dao.planFloorDtlInsert(params);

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

	public AppResponse planFloorDtlUpdate(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			Map<String, Object> row = gr1196Dao.planFloorDtlUpdate(params);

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

	public AppResponse planFloorDtlDelete(Map<String, Object> params) throws Exception {

		long startTime = Calendar.getInstance().getTimeInMillis();
		try {

			int status = gr1196Dao.planFloorDtlDelete(params);
			Map<String, Object> statusRes = new HashMap<>();
			statusRes.put("P_OUT_CODE", "001");
			statusRes.put("P_OUT_MSG", "Information Deleted Successfully");

			Map<String, Object> result = new HashMap<>();
			try {
				result.put(KEY.DATA, statusRes);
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

	public AppResponse saveCapacityPlan(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(grCapacityplanRepo, request, GrCapacityplan.class);

		return AppResponse.build(HttpStatus.OK).body(response);
	}

	public AppResponse saveCapacityPlandtlList(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(grCapacityplandtlRepo, request,
				GrCapacityplandtl.class);

		return AppResponse.build(HttpStatus.OK).body(response);
	}

	public AppResponse saveCapacityPlanFloordtlList(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(grCapacityplanfloordtlRepo, request,
				GrCapacityplanfloordtl.class);

		return AppResponse.build(HttpStatus.OK).body(response);
	}

}
