/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.dao.SL1113Dao;
import com.pridesyserp.sl.jpa.entity.SlLoanDelivery;
import com.pridesyserp.sl.jpa.entity.SlOrder;
import com.pridesyserp.sl.jpa.entity.SlOrderdtl;
import com.pridesyserp.sl.jpa.repo.SlLoanDeliveryRepo;
import com.pridesyserp.sl.jpa.repo.SlOrderRepo;
import com.pridesyserp.sl.jpa.repo.SlOrderdtlRepo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 3rd May 2026
 */

@Service
public class SL1113Service {

	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	SlOrderRepo masterRepo;

	@Autowired
	SlOrderdtlRepo dtlRepo;

	@Autowired
	SlLoanDeliveryRepo loanDelivaryRepo;

	@Autowired
	KeyDao keyDao;

	@Autowired
	SpRepo spRepo;

	@Autowired
	private CommonService commonService;

	@Autowired
	SL1113Dao dao;

	@Transactional
	public Map<String, Object> saveslOrder(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlOrder.class);
		ObjectMapper objectMapper = new ObjectMapper();
		SlOrder master = objectMapper.convertValue(masterData, SlOrder.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master.SO_NO = keyDao.getPk("BM_SO_NO", "SO_NO", null);
			modelService.bindAccessInfo(master);

			Map result = dao.orderPreInsert(master);

			if (result.get("P_OUT_REQUIRED_BY") != null) {
				master.REQUIRED_BY = Long.parseLong(result.get("P_OUT_REQUIRED_BY").toString());
				request.put("REQUIRED_BY", master.REQUIRED_BY);
			}
			if (result.get("P_OUT_STATUS_NO") != null) {
				master.STATUS_NO = Long.parseLong(result.get("P_OUT_STATUS_NO").toString());
				request.put("STATUS_NO", master.STATUS_NO);
			}
			if (result.get("P_OUT_SO_ID") != null) {
				master.SO_ID = result.get("P_OUT_SO_ID").toString();
				request.put("COST_NO", master.SO_ID);
			}
			if (result.get("P_OUT_RATE_SHOW_FLAG") != null) {
				master.RATE_SHOW_FLAG = result.get("P_OUT_RATE_SHOW_FLAG").toString();
				request.put("RATE_SHOW_FLAG", master.RATE_SHOW_FLAG);
			}
			if (result.get("P_OUT_ORDER_FORM") != null) {
				master.ORDER_FORM = result.get("P_OUT_ORDER_FORM").toString();
				request.put("ORDER_FORM", master.ORDER_FORM);
			}
			if (result.get("P_OUT_ORDER_TYPE") != null) {
				master.ORDER_TYPE = Long.parseLong(result.get("P_OUT_ORDER_TYPE").toString());
				request.put("ORDER_TYPE", master.ORDER_TYPE);
			}

			master = modelService.save(masterRepo, master);

			request.put("SO_NO", master.SO_NO);
			request.put("SO_ID", master.SO_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			dao.orderPreUpdate(master);
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlOrder.class, masterData);
		}
		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> responseList = new ArrayList<>();
			for (Map<String, Object> data : (List<Map<String, Object>>) request.get("DTL_LIST")) {
				Map<String, Object> dtlData = modelService.filterByEntity(data, SlOrderdtl.class);
				SlOrderdtl dtlOrder = objectMapper.convertValue(dtlData, SlOrderdtl.class);

				if (dtlOrder.SQL_STATE == Model.SQL_STATE_INSERT) {
					dtlOrder.SO_DTL_NO = keyDao.getPk("BM_SO_DTL_NO", "SO_DTL_NO", null);
					dtlOrder.SO_NO = master.SO_NO;
					modelService.bindAccessInfo(dtlOrder);

					Map result = dao.orderDtlPreInsert(dtlOrder, data);
					if (result.get("P_OUT_QNTY") != null) {
						dtlOrder.QNTY = Double.parseDouble(result.get("P_OUT_QNTY").toString());
						request.put("QNTY", dtlOrder.QNTY);
					}

					dtlOrder = modelService.save(dtlRepo, dtlOrder);

					data.put("SO_DTL_NO", dtlOrder.SO_DTL_NO);
					data.put("SO_NO", master.SO_NO);
					data.put(commonService.getPkName(SlOrderdtl.class), dtlOrder.pickNo());
					data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

					responseList.add(data);
				} else if (dtlOrder.SQL_STATE == Model.SQL_STATE_UPDATE) {
					dao.orderDtlPreUpdate(dtlOrder, data);
					commonService.updateBySqlQueryForDynamicJson(dtlOrder.pickTableName(), SlOrderdtl.class, dtlData);
					responseList.add(data);
				}
				if (dtlOrder.SQL_STATE == Model.SQL_STATE_DELETE) {
					dao.orderDtlPreDelete(dtlOrder);
					dtlRepo.deleteById(dtlOrder.pickNo());
				}
			}
			request.put("DTL_LIST", responseList);
		}
		if (request.get("DTL_LIST_LOAN_DELIVERY") != null) {
			List<Map<String, Object>> loanList = modelService.saveDtl(loanDelivaryRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_LOAN_DELIVERY"), SlLoanDelivery.class);

			request.put("DTL_LIST_LOAN_DELIVERY", loanList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			dao.orderPreDelete(master, request);
			dtlRepo.delete(master.SO_NO);
			loanDelivaryRepo.delete(master.SO_NO);
			masterRepo.deleteById(master.SO_NO);
		}

		return request;
	}

	@Transactional
	public boolean delete(Long soNo) {
		dtlRepo.delete(soNo);
		loanDelivaryRepo.delete(soNo);
		masterRepo.deleteById(soNo);
		return true;
		// SO_NO
	}

}
