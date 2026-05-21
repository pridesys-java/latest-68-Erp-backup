/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.controller.DataLoadController;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1006Dao;
import com.pridesyserp.in.jpa.entity.InItem;
import com.pridesyserp.in.jpa.entity.InItemAllow;
import com.pridesyserp.in.jpa.entity.InItemConsumption;
import com.pridesyserp.in.jpa.entity.InItemWeavingAllow;
import com.pridesyserp.in.jpa.entity.InItemWiseProcess;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InPrSetupProcess;
import com.pridesyserp.in.jpa.entity.InReq;
import com.pridesyserp.in.jpa.entity.InReqdtl;
import com.pridesyserp.in.jpa.entity.InReqdtlSrl;
import com.pridesyserp.in.jpa.entity.InStoreitem;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.jpa.entity.InWashtear;
import com.pridesyserp.in.jpa.entity.InWastPcCal;
import com.pridesyserp.in.jpa.repo.InItemAllowRepo;
import com.pridesyserp.in.jpa.repo.InItemConsumptionRepo;
import com.pridesyserp.in.jpa.repo.InItemRepo;
import com.pridesyserp.in.jpa.repo.InItemWeavingAllowRepo;
import com.pridesyserp.in.jpa.repo.InItemWiseProcessRepo;
import com.pridesyserp.in.jpa.repo.InItemsrlRepo;
import com.pridesyserp.in.jpa.repo.InLocationRepo;
import com.pridesyserp.in.jpa.repo.InPrSetupProcessRepo;
import com.pridesyserp.in.jpa.repo.InStoreitemRepo;
import com.pridesyserp.in.jpa.repo.InTrnRepo;
import com.pridesyserp.in.jpa.repo.InTrndtlRepo;
import com.pridesyserp.in.jpa.repo.InWashtearRepo;
import com.pridesyserp.in.jpa.repo.InWastPcCalRepo;

import lombok.RequiredArgsConstructor;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.transaction.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 *
 * @author LENOVO
 */
@Service
@RequiredArgsConstructor
public class IN1278Service {
	
	private static final Logger log = LoggerFactory.getLogger(IN1278Service.class);

	private final InItemRepo masterRepo;
	private final InItemConsumptionRepo itemConsumptionRepo;
	private final InWastPcCalRepo wastPcCalRepo;
	private final InStoreitemRepo storeitemRepo;
	private final InItemWiseProcessRepo itemWiseProcessRepo;
	private final InWashtearRepo washtearRepo;
	private final InItemAllowRepo itemAllowRepo;
	private final InItemWeavingAllowRepo itemWeavingAllowRepo;
	private final CommonService commonService;
	private final ModelService modelService;
	private final InPrSetupProcessRepo prSetupProcessRepo;

	@Transactional
	public Map<String, Object> saveInItem(Map<String, Object> request) {
		
		

		Map<String, Object> masterData = modelService.filterByEntity(request, InItem.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InItem master = objectMapper.convertValue(masterData, InItem.class);

		try {

			if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
				master = modelService.bindAccessInfoWithNoWhenInsert(master);
				master.WASTAGE_FLAG = 3L;

				if (!StringUtils.hasText(master.ITEM_ID)) {
					master.ITEM_ID = master.ITEM_NO.toString();
				}

				master.SMP_CODE = null;
				Map valueBySubitemOf = new HashMap<>();

				if (master.SUBITEM_OF == null) {
					master.LVL_NO = 1L;
				} else {
					valueBySubitemOf = masterRepo.getValueBySubitemOf(master.SUBITEM_OF);
					if (valueBySubitemOf != null) {
						if (valueBySubitemOf.get("LVL_NO") != null) {
							master.LVL_NO = Long.valueOf(valueBySubitemOf.get("LVL_NO").toString());
						}
						if (valueBySubitemOf.get("UOM_NO") != null) {
							master.UOM_NO = Long.valueOf(valueBySubitemOf.get("UOM_NO").toString());
						}
						if (valueBySubitemOf.get("SRL_FLAG") != null) {
							master.SRL_FLAG = Long.valueOf(valueBySubitemOf.get("SRL_FLAG").toString());
						}
					}
				}

				if (master.UOM_NO == null && master.GROUP_FLAG == null) {
					throw new IllegalArgumentException("UOM cannot be null!");
				}

				if (master.LVL_NO > 6) {
					throw new IllegalArgumentException("Cannot create more than 6 Level!");
				}

				master.UOC_NO = master.UOM_NO;
				master.SL_UOM_NO = master.UOM_NO;
				master.PR_UOM_NO = master.UOM_NO;
				master.INV_UOM_NO = master.UOM_NO;
				master.PD_UOM_NO = master.UOM_NO;
				master.SL = 1L;
				master.PR = 1L;
				master.INV = 1L;
				master.PD = 1L;
				master.CATEGORY_NO = 99L;

				master = modelService.save(masterRepo, master);

				request.put(commonService.getPkName(InItem.class), master.pickNo());
				request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

			} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {

				masterData.put("UOC_NO", master.UOM_NO);
				masterData.put("SL_UOM_NO", master.UOM_NO);
				masterData.put("PR_UOM_NO", master.UOM_NO);
				masterData.put("INV_UOM_NO", master.UOM_NO);
				masterData.put("PD_UOM_NO", master.UOM_NO);

				if (request.get("P_REED_COUNT_PER") != null
						&& Long.valueOf(request.get("P_REED_COUNT_PER").toString()) == 1) {
					master.REED_COUNT_PER = Long.valueOf(request.get("P_REED_COUNT_PER").toString());
					request.put("REED_COUNT_PER", request.get("P_REED_COUNT_PER"));
				}

				if (master.SUBITEM_OF == null) {
					masterData.put("LVL_NO", 1L);
					request.put("LVL_NO", 1L);
				}

				commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InItem.class, masterData);

				request.put("UOC_NO", master.UOM_NO);
				request.put("SL_UOM_NO", master.UOM_NO);
				request.put("PR_UOM_NO", master.UOM_NO);
				request.put("INV_UOM_NO", master.UOM_NO);
				request.put("PD_UOM_NO", master.UOM_NO);
			}

			if (request.get("IN_ITEM_CONSUMPTION") != null) {
				List<Map<String, Object>> srlDtlList = modelService.saveDtl(itemConsumptionRepo, master,
						(List<Map<String, Object>>) request.get("IN_ITEM_CONSUMPTION"), InItemConsumption.class);

				request.put("IN_ITEM_CONSUMPTION", srlDtlList);
			}
			if (request.get("IN_WAST_PC_CAL") != null) {
				List<Map<String, Object>> srlDtlList = modelService.saveDtl(wastPcCalRepo, master,
						(List<Map<String, Object>>) request.get("IN_WAST_PC_CAL"), InWastPcCal.class);

				request.put("IN_WAST_PC_CAL", srlDtlList);
			}
			if (request.get("IN_STOREITEM") != null) {
				List<Map<String, Object>> srlDtlList = modelService.saveDtl(storeitemRepo, master,
						(List<Map<String, Object>>) request.get("IN_STOREITEM"), InStoreitem.class);

				request.put("IN_STOREITEM", srlDtlList);
			}
			if (request.get("IN_ITEM_WISE_PROCESS") != null) {
				List<Map<String, Object>> srlDtlList = modelService.saveDtl(itemWiseProcessRepo, master,
						(List<Map<String, Object>>) request.get("IN_ITEM_WISE_PROCESS"), InItemWiseProcess.class);

				request.put("IN_ITEM_WISE_PROCESS", srlDtlList);
			}
			if (request.get("IN_WASHTEAR") != null) {
				List<Map<String, Object>> srlDtlList = modelService.saveDtl(washtearRepo, master,
						(List<Map<String, Object>>) request.get("IN_WASHTEAR"), InWashtear.class);

				request.put("IN_WASHTEAR", srlDtlList);
			}

			if (request.get("IN_ITEM_ALLOW") != null) {
				List<Map<String, Object>> srlDtlList = modelService.saveDtl(itemAllowRepo, master,
						(List<Map<String, Object>>) request.get("IN_ITEM_ALLOW"), InItemAllow.class);

				request.put("IN_ITEM_ALLOW", srlDtlList);
			}
			if (request.get("IN_ITEM_WEAVING_ALLOW") != null) {
				List<Map<String, Object>> srlDtlList = modelService.saveDtl(itemWeavingAllowRepo, master,
						(List<Map<String, Object>>) request.get("IN_ITEM_WEAVING_ALLOW"), InItemWeavingAllow.class);

				request.put("IN_ITEM_WEAVING_ALLOW", srlDtlList);
			}

			if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
				masterRepo.delete(master);
			}
		} catch (Exception e) {
			e.printStackTrace();
			log.info("error_In1278"+e);
		}
		return request;

	}

	public List<Map<String, Object>> savePrSetupProcess(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(prSetupProcessRepo, request, InPrSetupProcess.class);
		return response;
	}

}
