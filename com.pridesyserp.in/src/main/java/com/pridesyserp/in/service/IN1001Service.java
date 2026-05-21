/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1001Dao;
import com.pridesyserp.in.jpa.entity.InCompanyItemprice;
import com.pridesyserp.in.jpa.entity.InItem;
import com.pridesyserp.in.jpa.entity.InItemBarcode;
import com.pridesyserp.in.jpa.entity.InItemBuAcc;
import com.pridesyserp.in.jpa.entity.InItemConsumption;
import com.pridesyserp.in.jpa.entity.InItemOrdertypeAcc;
import com.pridesyserp.in.jpa.entity.InItemdiscountRange;
import com.pridesyserp.in.jpa.entity.InItemelement;
import com.pridesyserp.in.jpa.entity.InItemsalespriceRange;
import com.pridesyserp.in.jpa.entity.InManufacturer;
import com.pridesyserp.in.jpa.entity.InPack;
import com.pridesyserp.in.jpa.entity.InPackdesc;
import com.pridesyserp.in.jpa.entity.InStoreitem;
import com.pridesyserp.in.jpa.entity.InUom;
import com.pridesyserp.in.jpa.repo.InCompanyItempriceRepo;
import com.pridesyserp.in.jpa.repo.InItemBarcodeRepo;
import com.pridesyserp.in.jpa.repo.InItemBuAccRepo;
import com.pridesyserp.in.jpa.repo.InItemConsumptionRepo;
import com.pridesyserp.in.jpa.repo.InItemOrdertypeAccRepo;
import com.pridesyserp.in.jpa.repo.InItemRepo;
import com.pridesyserp.in.jpa.repo.InItemdiscountRangeRepo;
import com.pridesyserp.in.jpa.repo.InItemelementRepo;
import com.pridesyserp.in.jpa.repo.InItemsalespriceRangeRepo;
import com.pridesyserp.in.jpa.repo.InManufacturerRepo;
import com.pridesyserp.in.jpa.repo.InPackRepo;
import com.pridesyserp.in.jpa.repo.InPackdescRepo;
import com.pridesyserp.in.jpa.repo.InStoreitemRepo;
import com.pridesyserp.in.jpa.repo.InUomRepo;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
@RequiredArgsConstructor
public class IN1001Service {
	private final ModelService modelService;
	private final InPackRepo masterRepo;
	private final InPackdescRepo dtlRepo;
	private final InUomRepo uomRepo;
	private final InItemRepo itemRepo;
	private final InStoreitemRepo itemDtlRepo;
	private final InItemOrdertypeAccRepo itemOrdertypeAccRepo;
	private final InItemBuAccRepo buAccRepo;
	private final InItemdiscountRangeRepo itemdiscountRangeRepo;
	private final InCompanyItempriceRepo companyItempriceRepo;
	private final InItemsalespriceRangeRepo itemsalespriceRangeRepo;
	private final InItemelementRepo inItemelementRepo;
	private final IN1001Dao dao;
	private final InItemBarcodeRepo inItemBarcodeRepo;
	private final InItemConsumptionRepo itemConsumptionRepo;
	private final CommonService commonService;
	private final InManufacturerRepo manufacturerRepo;

	@Transactional
	public Map<String, Object> savePack(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InPack.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", InPackdesc.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		InPack master = objectMapper.convertValue(masterData, InPack.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InPack.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InPack.class, masterData);
		}

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InPackdesc.class);

			request.put("DTL_LIST", dtlList);
		}

		return request;
	}

	@Transactional
	public boolean delete(Long packNo) {
		dtlRepo.delete(packNo);
		masterRepo.deleteById(packNo);
		return true;
	}

	@Transactional
	public List<Map<String, Object>> saveUom(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(uomRepo, request, InUom.class);
		return response;

	}

	@Transactional
	public Map<String, Object> saveItem(Map<String, Object> request) {
		Map<String, Object> masterData = modelService.filterByEntity(request, InItem.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", InStoreitem.class));
		}
		if (request.get("IN_ITEM_CONSUMPTION") != null) {
			masterData.put("IN_ITEM_CONSUMPTION",
					modelService.getDtlList(request, "IN_ITEM_CONSUMPTION", InItemConsumption.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		InItem master = objectMapper.convertValue(masterData, InItem.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master.ITEM_ID = dao.getItemId(master);
			master = modelService.save(itemRepo, master);

			request.put(commonService.getPkName(InItem.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InItem.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(itemDtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InStoreitem.class);

			request.put("DTL_LIST", dtlList);
		}
		if (request.get("IN_ITEM_CONSUMPTION") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(itemConsumptionRepo, master,
					(List<Map<String, Object>>) request.get("IN_ITEM_CONSUMPTION"), InItemConsumption.class);

			request.put("IN_ITEM_CONSUMPTION", dtlList);
		}

		return request;
	}

	@Transactional
	public List<Map<String, Object>> saveItemBuAcc(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(buAccRepo, request, InItemBuAcc.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveItemOrdertypeAcc(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(itemOrdertypeAccRepo, request,
				InItemOrdertypeAcc.class);
		return response;
	}

	@Transactional
	public boolean deleteItem(Long itemNo) {
		itemDtlRepo.delete(itemNo);
		itemOrdertypeAccRepo.delete(itemNo);
		itemRepo.deleteById(itemNo);
		return true;
	}

	@Transactional
	public Map createStoreItem(InItem master) {
		Map result = dao.createStoreItem(master);
		return result;
	}

	@Transactional
	public Map createAssignAll(InItem master) {
		Map result = dao.createAssignAll(master);
		return result;
	}

	@Transactional
	public Map createAssignGroupModule(InItem master) {
		Map result = dao.createAssignGroupModule(master);
		return result;
	}

	@Transactional
	public Map procBuAccApply(InItem master) {
		Map result = dao.procBuAccApply(master);
		return result;
	}

	@Transactional
	public Map procOrderTypeAccApply(InItem master) {
		Map result = dao.procOrderTypeAccApply(master);

		return result;
	}

	@Transactional
	public Map procAssignGroup(InStoreitem master) {
		Map result = dao.procAssignGroup(master);

		return result;

	}

	@Transactional
	public Map procAddAll(InItem master) {
		Map result = dao.procAddAll(master);

		return result;
	}

	@Transactional
	public Map procStoreAccApply(InItem master) {
		Map result = dao.procStoreAccApply(master);

		return result;
	}

	@Transactional
	public List<Map<String, Object>> saveItemdiscountRanges(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(itemdiscountRangeRepo, request,
				InItemdiscountRange.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveCompanyItemprice(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(companyItempriceRepo, request,
				InCompanyItemprice.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveItemsalespriceRange(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(itemsalespriceRangeRepo, request,
				InItemsalespriceRange.class);
		return response;
	}

	public List<Map<String, Object>> saveInItemElement(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(inItemelementRepo, request, InItemelement.class);
		return response;
	}

	public List<Map<String, Object>> saveInItemBarcode(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(inItemBarcodeRepo, request, InItemBarcode.class);
		return response;
	}

	public Map<String, Object> updateStoreItemByModal(Map<String, Object> request) {
		Map<String, Object> masterData = modelService.filterByEntity(request, InStoreitem.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InStoreitem master = objectMapper.convertValue(masterData, InStoreitem.class);

		if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InStoreitem.class, masterData);
		}

		return request;
	}

	@Transactional
	public List<Map<String, Object>> saveInManufacturer(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(manufacturerRepo, request, InManufacturer.class);
		return response;
	}
}
