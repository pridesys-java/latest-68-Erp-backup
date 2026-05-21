/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1024Dao;
import com.pridesyserp.in.dto.IN1024AssetDto;
import com.pridesyserp.in.jpa.entity.InFaAsset;
import com.pridesyserp.in.jpa.entity.InFaAssetdtl;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.jpa.repo.InFaAssetRepo;
import com.pridesyserp.in.jpa.repo.InFaAssetdtlRepo;
import com.pridesyserp.in.jpa.repo.InItemsrlRepo;
import com.pridesyserp.in.jpa.repo.InLocationRepo;
import com.pridesyserp.in.jpa.repo.InTrnRepo;
import com.pridesyserp.in.jpa.repo.InTrndtlRepo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class IN1024Service {

	@Autowired
	AuthService auth;
	@Autowired
	InTrnRepo masterRepo;
	@Autowired
	InTrndtlRepo dtlRepo;

	@Autowired
	InLocationRepo dtlLocationRepo;

	@Autowired
	InItemsrlRepo dtlItemsrlRepo;

	@Autowired
	ModelService modelService;

	@Autowired
	SpRepo spRepo;

	@Autowired
	KeyDao keyDao;

	@Autowired
	IN1024Dao dao;

	@Autowired
	InFaAssetRepo assetRepo;

	@Autowired
	InFaAssetdtlRepo assetdtlRepo;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> save(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InTrn.class);

		if (request.get("DTL_LIST_ITEM_SRL") != null) {
			masterData.put("DTL_LIST_ITEM_SRL", modelService.getDtlList(request, "DTL_LIST_ITEM_SRL", InItemsrl.class));
		}
		if (request.get("DTL_LIST_LOCATION") != null) {
			masterData.put("DTL_LIST_LOCATION",
					modelService.getDtlList(request, "DTL_LIST_LOCATION", InLocation.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		InTrn master = objectMapper.convertValue(masterData, InTrn.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master.TRN_ID = keyDao.getId("IN_TRN", null, null, null, "IN_1024", null);
			master.RCV_FLAG = 1L;

			Map result = dao.in1024TrnPreInsert(master, request);

			master.RCV_FLAG = result.get("P_OUT_RCV_FLAG") != null
					? Long.parseLong(result.get("P_OUT_RCV_FLAG").toString())
					: 1L;

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InTrn.class), master.pickNo());
			request.put("TRN_ID", master.TRN_ID);
			request.put("RCV_FLAG", master.RCV_FLAG);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			dao.in1024TrnPreUpdate(master, request);
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrn.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = (List<Map<String, Object>>) request.get("DTL_LIST");
			List<Map<String, Object>> responseList = new ArrayList<>();

			for (Map<String, Object> data : dtlList) {
				Map<String, Object> dtlData = modelService.filterByEntity(data, InTrndtl.class);

				InTrndtl dtlTrn = objectMapper.convertValue(dtlData, InTrndtl.class);

				if (dtlTrn.SQL_STATE == Model.SQL_STATE_INSERT) {
					if (dtlTrn.PER_UNIT_LCM == null) {
						dtlTrn.PER_UNIT_LCM_FORMULA = 0D;
					} else {
						dtlTrn.PER_UNIT_LCM_FORMULA = dtlTrn.PER_UNIT_LCM;
					}

					if (dtlTrn.ACT_UNIT_PRICE == null) {
						dtlTrn.ACT_UNIT_PRICE_FORMULA = 0.00;
					} else {
						dtlTrn.ACT_UNIT_PRICE_FORMULA = dtlTrn.ACT_UNIT_PRICE;
					}

					dtlTrn.UNIT_PRICE = (dtlTrn.ACT_UNIT_PRICE_FORMULA + dtlTrn.PER_UNIT_LCM_FORMULA)
							* master.EXCHANGE_RATE;

					dtlTrn.TRN_NO = master.pickNo();
					modelService.bindAccessInfoWithNoWhenInsert(dtlTrn);
					dtlTrn.QC_STATUS = "A";

					dtlTrn = modelService.save(dtlRepo, dtlTrn);

					data.put("PER_UNIT_LCM_FORMULA", dtlTrn.PER_UNIT_LCM_FORMULA);
					data.put("ACT_UNIT_PRICE_FORMULA", dtlTrn.ACT_UNIT_PRICE_FORMULA);
					data.put("UNIT_PRICE", dtlTrn.UNIT_PRICE);
					data.put("TRN_NO", master.TRN_NO);
					data.put("QC_STATUS", dtlTrn.QC_STATUS);
					data.put(commonService.getPkName(InTrndtl.class), dtlTrn.pickNo());
					data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				} else if ((dtlTrn.SQL_STATE == Model.SQL_STATE_UPDATE)) {
					if (dtlTrn.PER_UNIT_LCM == null) {
						dtlTrn.PER_UNIT_LCM_FORMULA = 0D;
					} else {
						dtlTrn.PER_UNIT_LCM_FORMULA = dtlTrn.PER_UNIT_LCM;
					}

					if (dtlTrn.ACT_UNIT_PRICE == null) {
						dtlTrn.ACT_UNIT_PRICE_FORMULA = 0.00;
					} else {
						dtlTrn.ACT_UNIT_PRICE_FORMULA = dtlTrn.ACT_UNIT_PRICE;
					}
					dtlTrn.UNIT_PRICE = (dtlTrn.ACT_UNIT_PRICE_FORMULA + dtlTrn.PER_UNIT_LCM_FORMULA)
							* master.EXCHANGE_RATE;

					Map result = dao.procDataDelete(dtlTrn);
					dtlTrn.P_NO = ParserUtils.getLong(result, "P_TRNDTL_NO");

					dtlData.put("UNIT_PRICE", dtlTrn.UNIT_PRICE);
					dtlData.put("QC_STATUS", dtlTrn.QC_STATUS);
					dtlData.put("TRN_NO", master.pickNo());

					Map map = dao.in1024TrnDtlPreUpdate(master, data);

					dtlTrn.UNIT_PRICE = map.get("P_OUT_UNIT_PRICE") != null
							? Double.parseDouble(map.get("P_OUT_UNIT_PRICE").toString())
							: 1D;

					dtlData.put("UNIT_PRICE", dtlTrn.UNIT_PRICE);
					commonService.updateBySqlQueryForDynamicJson(dtlTrn.pickTableName(), InTrndtl.class, dtlData);

					data.put("PER_UNIT_LCM_FORMULA", dtlTrn.PER_UNIT_LCM_FORMULA);
					data.put("UNIT_PRICE", dtlTrn.UNIT_PRICE);
					data.put("FLAG", 1L);
					data.put("TRN_DATE", master.TRN_DATE);
					data.put("P_NO", dtlTrn.P_NO);
					data.put("QC_STATUS", "A");
					data.put("TRN_NO", master.pickNo());
					data.put("UNIT_PRICE", dtlTrn.UNIT_PRICE);
				}

				if (data.get("DTL_LIST_ITEM_SRL") != null) {
					List<Map<String, Object>> srlDtlList = saveSrlDtls(master, data, dtlTrn,
							(List<Map<String, Object>>) data.get("DTL_LIST_ITEM_SRL"), InItemsrl.class);

					data.put("DTL_LIST_ITEM_SRL", srlDtlList);
				}

				if (data.get("DTL_LIST_LOCATION") != null) {
					List<Map<String, Object>> locationDtlList = saveLocationDtls(master, dtlTrn,
							(List<Map<String, Object>>) data.get("DTL_LIST_LOCATION"), InLocation.class);

					data.put("DTL_LIST_LOCATION", locationDtlList);
				}

				if (dtlTrn.SQL_STATE == Model.SQL_STATE_DELETE) {
					dtlTrn.FLAG = 0L;
					dtlTrn.CURR_BU = master.BU_NO;
					dtlTrn.QTY = dtlTrn.RCV_QTY;
					dtlTrn.TRN_DATE = master.TRN_DATE;
					Map result = dao.procDataDelete(dtlTrn);
					dtlTrn.P_NO = ParserUtils.getLong(result, "P_TRNDTL_NO");
					if (dtlTrn.P_NO >= 0) {
						dao.in1024TrnDtlPreDelete(master, data);
						dtlLocationRepo.delete(dtlTrn.TRND_NO);
						dtlItemsrlRepo.delete(dtlTrn.TRND_NO);
						dtlRepo.delete(dtlTrn.TRND_NO);
						dtlTrn.MESSEGE = " Successfully Deleted";
						System.out.println("Successfully Deleted");
					} else {
						dtlTrn.MESSEGE = " Successfully Updated";
						System.out.println("Successfully Updated");

					}
				}

				responseList.add(data);
			}

			request.put("DTL_LIST", responseList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;

	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveSrlDtls(InTrn master,
			Map<String, Object> trnDtlData, InTrndtl dtlTrn, List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InItemsrl dtlSrl = objectMapper.convertValue(dtlData, InItemsrl.class);

			if (dtlSrl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtlSrl.TRND_NO = dtlTrn.TRND_NO;
				modelService.bindAccessInfoWithNoWhenInsert(dtlSrl);
				dtlSrl = modelService.save(dtlItemsrlRepo, dtlSrl);

				data.put(commonService.getPkName(entityClass), dtlSrl.pickNo());
				data.put("TRND_NO", dtlTrn.TRND_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtlSrl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				Long srlFlag = Long.parseLong(trnDtlData.get("SRL_FLAG").toString());
				if (srlFlag == 3) {
					if (dtlSrl.SERIAL_NO == null) {
						dtlSrl.MSG_ITM_SRL = "Serial No cannot be blank!";
						return null;
					}
					dao.in1024comItemsrlPreUpdate(master, trnDtlData, data);
				} else if (srlFlag == 2) {
					dao.in1024comItemsrlPreUpdate(master, trnDtlData, data);
					if (dtlSrl.BATCH_QTY == null) {
						dtlSrl.BATCH_QTY = 0.00;
					}
					if (dtlSrl.BATCH_QTY < 0.00) {
						dtlSrl.MSG_ITM_SRL = "Serial Qty cannot be blank/zero";
						return null;
					}

				} else if (srlFlag == 5) {
					dao.in1024comItemsrlPreUpdate(master, trnDtlData, data);
					if (dtlSrl.BATCH_QTY == null) {
						dtlSrl.BATCH_QTY = 0.00;
					}
					if (dtlSrl.BATCH_QTY < 0.00) {
						dtlSrl.MSG_ITM_SRL = "Serial Qty cannot be blank/zero";
						return null;
					}

				}

				dtlData.put("TRND_NO", dtlTrn.TRND_NO);
				dtlData.put("ITEM_NO", dtlTrn.ITEM_NO);
				dtlData.put("BATCH_QTY", dtlSrl.BATCH_QTY);
				commonService.updateBySqlQueryForDynamicJson(dtlSrl.pickTableName(), entityClass, dtlData);

				data.put("TRN_NO", master.TRN_NO);
				data.put("CURR_BU", master.CURR_BU);
				data.put("ITEM_NO", dtlTrn.ITEM_NO);
				data.put("BATCH_QTY", dtlSrl.BATCH_QTY);

				responseList.add(data);
			} else if (dtlSrl.SQL_STATE == Model.SQL_STATE_DELETE) {
				Long srlFlag = Long.parseLong(trnDtlData.get("SRL_FLAG").toString());
				if (srlFlag == 3) {
					dtlSrl.CURR_BU = master.CURR_BU;
					dtlSrl.ITEM_NO = dtlTrn.ITEM_NO;
					dtlSrl.SO_DTL_NO = dtlTrn.SO_DTL_NO;
					dao.in1024comItemsrlPreDelete(master, trnDtlData, data);
					if (dtlSrl.P_NO != null && dtlSrl.P_NO < 0) {
						throw new IllegalArgumentException("P_NO is negative");
					} else {
						dtlItemsrlRepo.deleteById(dtlSrl.pickNo());
					}
				} else if (srlFlag == 2) {
					dtlSrl.CURR_BU = master.CURR_BU;
					dtlSrl.ITEM_NO = dtlTrn.ITEM_NO;
					dtlSrl.SO_DTL_NO = dtlTrn.SO_DTL_NO;
					dao.in1024comItemsrlPreDelete(master, trnDtlData, data);
					if (dtlSrl.P_NO != null && dtlSrl.P_NO < 0) {
						throw new IllegalArgumentException("P_NO is negative");
					} else {
						dtlItemsrlRepo.deleteById(dtlSrl.pickNo());
					}
				} else if (srlFlag == 5) {
					dtlSrl.CURR_BU = master.CURR_BU;
					dtlSrl.ITEM_NO = dtlTrn.ITEM_NO;
					dtlSrl.SO_DTL_NO = dtlTrn.SO_DTL_NO;
					dao.in1024comItemsrlPreDelete(master, trnDtlData, data);
					if (dtlSrl.P_NO != null && dtlSrl.P_NO < 0) {
						throw new IllegalArgumentException("P_NO is negative");
					} else {
						dtlItemsrlRepo.deleteById(dtlSrl.pickNo());
					}
				}
			}
		}

		return responseList;

	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveLocationDtls(InTrn master, InTrndtl dtlTrn,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InLocation dtlLoc = objectMapper.convertValue(dtlData, InLocation.class);

			if (dtlLoc.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtlLoc.TRND_NO = dtlTrn.TRND_NO;
				modelService.bindAccessInfoWithNoWhenInsert(dtlLoc);
				dtlLoc = modelService.save(dtlLocationRepo, dtlLoc);

				data.put(commonService.getPkName(entityClass), dtlLoc.pickNo());
				data.put("TRND_NO", dtlLoc.TRND_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtlLoc.SQL_STATE == Model.SQL_STATE_UPDATE) {

				dtlLoc.ITEM_NO = dtlTrn.ITEM_NO;
				dtlLoc.CURR_BU = master.CURR_BU;
				dtlLoc.SOURCE_NO = dtlTrn.ITEM_NO;
				dtlLoc.TRN_DATE = master.TRN_DATE;

				dao.procLocSrl1DataDelete(dtlLoc);

				dtlData.put("ITEM_NO", dtlTrn.ITEM_NO);
				dtlData.put("CURR_BU", master.CURR_BU);

				commonService.updateBySqlQueryForDynamicJson(dtlLoc.pickTableName(), entityClass, dtlData);

				data.put("ITEM_NO", dtlTrn.ITEM_NO);
				data.put("CURR_BU", master.CURR_BU);
				data.put("SOURCE_NO", dtlTrn.ITEM_NO);
				data.put("TRN_DATE", master.TRN_DATE);

				responseList.add(data);
			} else if (dtlLoc.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlLoc.ITEM_NO = dtlTrn.ITEM_NO;
				dtlLoc.CURR_BU = master.CURR_BU;
				dtlLoc.SOURCE_NO = dtlTrn.ITEM_NO;
				dtlLoc.TRN_DATE = master.TRN_DATE;

				dao.procLocSrl0DataDelete(dtlLoc);
				dtlLocationRepo.deleteById(dtlLoc.pickNo());
			}
		}

		return responseList;
	}

	@Transactional
	public List<Map<String, Object>> saveItemSrl(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlItemsrlRepo, request, InItemsrl.class);
		return response;

	}

	@Transactional
	public List<Map<String, Object>> saveLocation(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlLocationRepo, request, InLocation.class);
		return response;
	}

	@Transactional
	public InTrndtl deletedtl(InTrndtl master) {

		master.FLAG = 0L;
		Map result = dao.procDataDelete(master);
		master.P_NO = ParserUtils.getLong(result, "P_TRNDTL_NO");

		if (master.P_NO >= 0) {
			dtlLocationRepo.delete(master.TRND_NO);
			dtlItemsrlRepo.delete(master.TRND_NO);
			dtlRepo.delete(master.TRND_NO);
			master.OBI_DELETE_FLAG = 1l;
			master.MESSEGE = " Successfully Delete";

		} else {

			master.MESSEGE = " Not a Valid Data for Delete";
		}

		return master;
	}

	@Transactional
	public InTrndtl delete(InTrndtl master) {

		// master.QTY = master.RCV_QTY;
		master.FLAG = 0L;
		Map result = dao.procDataDelete(master);
		master.P_NO = ParserUtils.getLong(result, "P_TRNDTL_NO");

		if (master.P_NO >= 0) {
			dtlLocationRepo.deleteByTrnNo(master.TRN_NO);
			dtlItemsrlRepo.deleteByTrnNo(master.TRN_NO);
			dtlRepo.deleteByTrnNo(master.TRN_NO);
			// dtlRepo.deleteMaster(master.TRN_NO);
			masterRepo.deleteMaster(master.TRN_NO);
			master.OBI_DELETE_FLAG = 1L;
			master.MESSEGE = " Successfully Delete";
		} else {
			master.MESSEGE = " Cannot delete master record when matching details records exist.";
			master.OBI_DELETE_FLAG = 0L;
		}

		return master;
	}

	public boolean deleteLocation(InLocation data) {

		data.FLAG = 0L;
		Map result = dao.procDataDeleteLocation(data);
		data.P_NO = ParserUtils.getLong(result, "P_TRNDTL_NO");

		if (data.P_NO >= 0) {
			dtlLocationRepo.deleteById(data.LOCLATIONDTL_NO);
			return true;

		} else {
			return false;
		}
	}

	@Transactional
	public String saveAsset(List<IN1024AssetDto> dataList) {
		Map result = new HashMap();

		for (IN1024AssetDto asset : dataList) {
			if (asset.SQL_STATE == Model.SQL_STATE_INSERT) {
				result = dao.procInsertAsset(asset);
			} else if (asset.SQL_STATE == Model.SQL_STATE_UPDATE) {
				result = dao.procUpdateAsset(asset);
			} else if (asset.SQL_STATE == Model.SQL_STATE_DELETE) {
				result = dao.procDeleteAsset(asset);
			}
			System.out.println("Procedure result ==>> " + ParserUtils.getString(result, "P_OUT_MSG"));
		}

		return ParserUtils.getString(result, "P_OUT_MSG");
	}

	@Transactional
	public String deleteAsset(IN1024AssetDto asset) {
		dao.procDeleteAsset(asset);
		return "OK";
	}

	@Transactional
	public Map procDataDelete(InTrndtl master) {

		Map result = dao.procDataDelete(master);
		long pNO = ParserUtils.getLong(result, "P_TRNDTL_NO");
		return result;

	}

	public Map<String, Object> saveFixedAsset(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InFaAsset.class);
		if (request.get("FA_ASSETDTL") != null) {
			masterData.put("FA_ASSETDTL", modelService.getDtlList(request, "FA_ASSETDTL", InFaAssetdtl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		InFaAsset master = objectMapper.convertValue(masterData, InFaAsset.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InFaAsset.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InFaAsset.class, masterData);
		}

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(assetRepo, master);
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			master = modelService.save(assetRepo, master);
		}

		if (master.FA_ASSETDTL != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(assetdtlRepo, master,
					(List<Map<String, Object>>) request.get("FA_ASSETDTL"), InFaAssetdtl.class);

			request.put("FA_ASSETDTL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			assetRepo.delete(master);
		}
		return request;

	}

}
