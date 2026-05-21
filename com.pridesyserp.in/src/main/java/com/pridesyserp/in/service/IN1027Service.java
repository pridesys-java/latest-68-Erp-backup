/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1027Dao;
import com.pridesyserp.in.dto.IN1027AssetDto;
import com.pridesyserp.in.jpa.entity.InFaAsset;
import com.pridesyserp.in.jpa.entity.InItemBarcode;
import com.pridesyserp.in.jpa.entity.InItemcost;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrnLabtestEmp;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.jpa.repo.InFaAssetRepo;
import com.pridesyserp.in.jpa.repo.InFaAssetdtlRepo;
import com.pridesyserp.in.jpa.repo.InItemBarcodeRepo;
import com.pridesyserp.in.jpa.repo.InItemcostRepo;
import com.pridesyserp.in.jpa.repo.InItemsrlRepo;
import com.pridesyserp.in.jpa.repo.InLocationRepo;
import com.pridesyserp.in.jpa.repo.InTrnLabtestEmpRepo;
import com.pridesyserp.in.jpa.repo.InTrnRepo;
import com.pridesyserp.in.jpa.repo.InTrndtlRepo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pridesyserp.in.jpa.entity.InTrndtlitems;
import com.pridesyserp.in.jpa.entity.InTrnlcm;
import com.pridesyserp.in.jpa.repo.InTrndtlitemsRepo;
import com.pridesyserp.in.jpa.repo.InTrnlcmRepo;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Optional;
import javax.persistence.EntityManager;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 *
 * @author LENOVO
 */
@Service
public class IN1027Service {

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
	InTrnLabtestEmpRepo labtestRepo;

	@Autowired
	ModelService modelService;

	@Autowired
	SpRepo spRepo;

	@Autowired
	KeyDao keyDao;

	@Autowired
	IN1027Dao dao;

	@Autowired
	InTrndtlitemsRepo inTrndtlitemsRepo;

	@Autowired
	InItemBarcodeRepo inItemBarcodeRepo;

	@Autowired
	InTrnlcmRepo inTrnlcmRepo;

	@Autowired
	InItemcostRepo dtlIInItemcostRepo;

	@Autowired
	InFaAssetRepo assetRepo;

	@Autowired
	InFaAssetdtlRepo assetdtlRepo;

	@Autowired
	private EntityManager entityManager;

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Autowired
	private CommonService commonService;

	@Transactional
	public InTrn save(InTrn master) {

		modelService.bindAccessInfoWithNoWhenInsert(master);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master.TRN_ID = keyDao.getId("IN_TRN", "TRN_ID", master.TRNTYPE_NO, master.TRN_DATE, null, null);
		}

		master = modelService.save(masterRepo, master);

		if (master.DTL_LIST != null) {

			for (InTrndtl dtlTrn : master.DTL_LIST) {

				if (dtlTrn.SQL_STATE == Model.SQL_STATE_DELETE || dtlTrn.SQL_STATE == Model.SQL_STATE_UPDATE) {

					if (dtlTrn.SQL_STATE == Model.SQL_STATE_DELETE) {
						dtlTrn.FLAG = 0L;
						dtlTrn.CURR_BU = master.BU_NO;
						dtlTrn.QTY = dtlTrn.RCV_QTY;
						dtlTrn.TRN_DATE = master.TRN_DATE;
						Map result = dao.procDataDelete(dtlTrn);
						dtlTrn.P_NO = ParserUtils.getLong(result, "P_NO");
						if (dtlTrn.P_NO >= 0) {
							dtlLocationRepo.delete(dtlTrn.TRND_NO);
							dtlItemsrlRepo.delete(dtlTrn.TRND_NO);
							dtlRepo.delete(dtlTrn.TRND_NO);
							dtlTrn.MESSEGE = " Successfully Deleted";
							System.out.println("Successfully Deleted");
						} else {
							dtlTrn.MESSEGE = " Successfully Updated";
							System.out.println("Successfully Updated");

						}

					} else {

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

						dtlTrn.FLAG = 1L;

						dtlTrn.CURR_BU = master.BU_NO;
						dtlTrn.QTY = dtlTrn.RCV_QTY;

						dtlTrn.TRN_DATE = master.TRN_DATE;

						Map result = dao.procDataDelete(dtlTrn);
						dtlTrn.P_NO = ParserUtils.getLong(result, "P_NO");

						if (dtlTrn.P_NO >= 0) {
							dtlTrn.TRN_NO = master.pickNo();
							modelService.bindAccessInfoWithNoWhenInsert(dtlTrn);
							dtlTrn = modelService.save(dtlRepo, dtlTrn);
							// dtlTrn.MESSEGE = " Not a Valid Data for Update";
						} else {

							dtlTrn.MESSEGE = " Not a Valid Data for Update";
						}

//                         modelService.bindAccessInfoWithNoWhenInsert(dtlTrn);
//                              dtlTrn = modelService.save(dtlRepo, dtlTrn);
					}

				} else if (dtlTrn.SQL_STATE == Model.SQL_STATE_INSERT) {
					// dtlTrn.UNIT_PRICE =
					// ((dtlTrn.ACT_UNIT_PRICE,0)+(dtlTrn.PER_UNIT_LCM,0))*(master.EXCHANGE_RATE,0));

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

				}

				if (master.DTL_LIST_ITEM_SRL != null) {

					for (InItemsrl dtlSrl : master.DTL_LIST_ITEM_SRL) {

						dtlSrl.TRND_NO = dtlTrn.TRND_NO;
						modelService.bindAccessInfoWithNoWhenInsert(dtlSrl);
						dtlSrl.ORIG_SQL_STATE = dtlSrl.SQL_STATE;

						if (dtlSrl.ORIG_SQL_STATE == Model.SQL_STATE_INSERT) {
							// dtlSrl.TRND_NO = dtlTrn.TRND_NO;
							dtlSrl = modelService.save(dtlItemsrlRepo, dtlSrl);
						} else if (dtlSrl.ORIG_SQL_STATE == Model.SQL_STATE_UPDATE) {

							dtlSrl.TRN_NO = master.TRN_NO;
							dtlSrl.CURR_BU = master.CURR_BU;
							dtlSrl.ITEM_NO = dtlTrn.ITEM_NO;

							if (dtlTrn.SRL_FLAG != null) {
								if (dtlTrn.SRL_FLAG == 3) {
									if (dtlSrl.SERIAL_NO == null) {
										dtlSrl.MSG_ITM_SRL = "Serial No cannot be blank!";
										return null;
									}
									// EXECUTE QUERY15;
									dao.procFabSrl3DataDelete(dtlSrl);
									if (dtlSrl.P_NO < 0) {

										// dtlSrl = modelService.save(dtlItemsrlRepo, dtlSrl);
									} else {

										dtlSrl = modelService.save(dtlItemsrlRepo, dtlSrl);
									}

								} else if (dtlTrn.SRL_FLAG == 2) {
									// //QUERY16
									dao.procFabSrl2DataDelete(dtlSrl);
									if (dtlSrl.BATCH_QTY == null) {
										dtlSrl.BATCH_QTY = 0.00;
									}
									if (dtlSrl.BATCH_QTY < 0.00) {
										dtlSrl.MSG_ITM_SRL = "Serial Qty cannot be blank/zero";
										return null;
									}
									if (dtlSrl.P_NO < 0) {

										// dtlSrl = modelService.save(dtlItemsrlRepo, dtlSrl);
									} else {
										dtlSrl = modelService.save(dtlItemsrlRepo, dtlSrl);
									}

								}

							}

							/////
						} else if (dtlSrl.ORIG_SQL_STATE == Model.SQL_STATE_DELETE) {
							if (dtlTrn.SRL_FLAG != null) {

								if (dtlTrn.SRL_FLAG == 3) {
									dtlSrl.CURR_BU = master.CURR_BU;
									dtlSrl.ITEM_NO = dtlTrn.ITEM_NO;
									dtlSrl.SO_DTL_NO = dtlTrn.SO_DTL_NO;
									// EXECUTE QUERY 12
									dao.procfabSrl3DataDelete(dtlSrl);
									if (dtlSrl.P_NO < 0) {

										// SHOW MESSAGE ('System found negative roll stock .
										// You can not delete this transaction');
									} else {
										dtlItemsrlRepo.deleteById(dtlSrl.pickNo());
									}
								} else if (dtlTrn.SRL_FLAG == 2) {
									dtlSrl.CURR_BU = master.CURR_BU;
									dtlSrl.ITEM_NO = dtlTrn.ITEM_NO;
									dtlSrl.SO_DTL_NO = dtlTrn.SO_DTL_NO;
									// EXECUTE QUERY 13
									dao.procfabSrl2DataDelete(dtlSrl);
									if (dtlSrl.P_NO < 0) {

										System.out.println("P_NO is negative");

									} else {
										dtlItemsrlRepo.deleteById(dtlSrl.pickNo());
									}
								}
							}

						}

					}

				}

				if (master.DTL_LIST_LOCATION != null) {

					for (InLocation dtlLoc : master.DTL_LIST_LOCATION) {
						dtlLoc.TRND_NO = dtlTrn.TRND_NO;
						modelService.bindAccessInfoWithNoWhenInsert(dtlLoc);

						dtlLoc.ORIG_SQL_STATE = dtlLoc.SQL_STATE;
						if (dtlLoc.ORIG_SQL_STATE == Model.SQL_STATE_INSERT) {

							dtlLoc = modelService.save(dtlLocationRepo, dtlLoc);
						} else if (dtlLoc.ORIG_SQL_STATE == Model.SQL_STATE_UPDATE) {
							dtlLoc.ITEM_NO = dtlTrn.ITEM_NO;
							dtlLoc.CURR_BU = master.CURR_BU;
							dtlLoc.SOURCE_NO = dtlTrn.ITEM_NO;
							dtlLoc.TRN_DATE = master.TRN_DATE;

							// EXECUTE QUERY 17
							dao.procLocSrl1DataDelete(dtlLoc);
							// dao.procLocDataDelete(dtlLoc);
							if (dtlLoc.P_NO < 0) {

								// 'System found negative stock .You can not update or delete this transaction'
							} else {
								dtlLoc = modelService.save(dtlLocationRepo, dtlLoc);

							}

						} else if (dtlLoc.ORIG_SQL_STATE == Model.SQL_STATE_DELETE) {

							dtlLoc.ITEM_NO = dtlTrn.ITEM_NO;
							dtlLoc.CURR_BU = master.CURR_BU;
							dtlLoc.SOURCE_NO = dtlTrn.ITEM_NO;
							dtlLoc.TRN_DATE = master.TRN_DATE;

							// EXECUTE QUERY 17
							dao.procLocSrl0DataDelete(dtlLoc);
							if (dtlLoc.P_NO < 0) {

								// 'System found negative stock .You can not update or delete this transaction'
							} else {
								// dtlLoc = modelService.save(dtlLocationRepo, dtlLoc);
								dtlLocationRepo.deleteById(dtlLoc.pickNo());
							}

						}

					}

				}

			}
		}
		return master;

	}

	@Transactional
	public InTrn update(Map<String, Object> params) {

		if (ParserUtils.getLong(params, "TRN_NO") == null) {
			ObjectMapper mapper = new ObjectMapper();
			mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
			InTrn reqEntity = mapper.convertValue(params, InTrn.class);

			return save(reqEntity);
		}

		Optional<InTrn> masterOpt = masterRepo.findById(ParserUtils.getLong(params, "TRN_NO"));
		InTrn master = null;
		if (masterOpt.isPresent()) {
			master = masterOpt.get();
		}

		master.SQL_STATE = ParserUtils.getLong(params, "SQL_STATE");
//        master.DTL_LIST = (ArrayList<InTrndtl>) params.get("DTL_LIST");
		List<Map<String, Object>> dtl_list = (ArrayList) params.get("DTL_LIST");

		List<Map<String, Object>> dtl_list_item_srl = (ArrayList) params.get("DTL_LIST_ITEM_SRL");
		List<Map<String, Object>> dtl_list_location = (ArrayList) params.get("DTL_LIST_LOCATION");

		String customAttribute = dao.customAttributeData();
		Date date = dao.getTrnDate(ParserUtils.getLong(params, "TRN_NO"));

		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
		String date2 = dateFormat.format(date);
		String date3 = ParserUtils.getDate(params, "TRN_DATE").toString();
		String trnIdparse = ParserUtils.getString(params, "TRN_ID");
		Date trnDateParse = null;
		try {
			trnDateParse = dateFormat.parse(date3);
		} catch (ParseException ex) {
		}
		java.sql.Date trnDate = new java.sql.Date(trnDateParse.getTime());

		{
			if (customAttribute.equalsIgnoreCase("1") && (master.SQL_STATE == 2)
					&& (!(date2.equals(date3)) || trnIdparse.contains("TEMP"))) {
				master.TRN_ID = keyDao.getId("IN_TRN", "TRN_ID", master.TRNTYPE_NO, trnDate, null, null);
			} else if (params.containsKey("TRN_ID")) {
				master.TRN_ID = params.get("TRN_ID") != null ? ParserUtils.getString(params, "TRN_ID") : null;
			}

			if (params.containsKey("ACC_NO")) {
				master.ACC_NO = params.get("ACC_NO") != null ? ParserUtils.getLong(params, "ACC_NO") : null;
			}
			if (params.containsKey("AC_VOUCHER_NO")) {
				master.AC_VOUCHER_NO = params.get("AC_VOUCHER_NO") != null
						? ParserUtils.getLong(params, "AC_VOUCHER_NO")
						: null;
			}
			if (params.containsKey("APPROVE_BY")) {
				master.APPROVE_BY = params.get("APPROVE_BY") != null ? ParserUtils.getLong(params, "APPROVE_BY") : null;
			}
			if (params.containsKey("APPROVE_DATE")) {
				master.APPROVE_DATE = params.get("APPROVE_DATE") != null ? ParserUtils.getDate(params, "APPROVE_DATE")
						: null;
			}
			if (params.containsKey("APPROVE_FLAG")) {
				master.APPROVE_FLAG = params.get("APPROVE_FLAG") != null ? ParserUtils.getLong(params, "APPROVE_FLAG")
						: null;
			}
			if (params.containsKey("BEARER")) {
				master.BEARER = params.get("BEARER") != null ? ParserUtils.getString(params, "BEARER") : null;
			}
			if (params.containsKey("BILL_ID")) {
				master.BILL_ID = params.get("BILL_ID") != null ? ParserUtils.getString(params, "BILL_ID") : null;
			}
			if (params.containsKey("BILL_NO")) {
				master.BILL_NO = params.get("BILL_NO") != null ? ParserUtils.getLong(params, "BILL_NO") : null;
			}
			if (params.containsKey("BOM_NO")) {
				master.BOM_NO = params.get("BOM_NO") != null ? ParserUtils.getLong(params, "BOM_NO") : null;
			}
			if (params.containsKey("BOOKING_NO")) {
				master.BOOKING_NO = params.get("BOOKING_NO") != null ? ParserUtils.getLong(params, "BOOKING_NO") : null;
			}
			if (params.containsKey("CHALAN_NOTE")) {
				master.CHALAN_NOTE = params.get("CHALAN_NOTE") != null ? ParserUtils.getString(params, "CHALAN_NOTE")
						: null;
			}
			if (params.containsKey("CHALAN_SUPPLIER_NO")) {
				master.CHALAN_SUPPLIER_NO = params.get("CHALAN_SUPPLIER_NO") != null
						? ParserUtils.getLong(params, "CHALAN_SUPPLIER_NO")
						: null;
			}
			if (params.containsKey("CHALLAN_DATE")) {
				master.CHALLAN_DATE = params.get("CHALLAN_DATE") != null ? ParserUtils.getDate(params, "CHALLAN_DATE")
						: null;
			}
			if (params.containsKey("COMPANY_NO")) {
				master.COMPANY_NO = params.get("COMPANY_NO") != null ? ParserUtils.getLong(params, "COMPANY_NO") : null;
			}
			if (params.containsKey("COMPLAIN_ID")) {
				master.COMPLAIN_ID = params.get("COMPLAIN_ID") != null ? ParserUtils.getString(params, "COMPLAIN_ID")
						: null;
			}
			if (params.containsKey("CONE_NO")) {
				master.CONE_NO = params.get("CONE_NO") != null ? ParserUtils.getLong(params, "CONE_NO") : null;
			}
			if (params.containsKey("COST_NO")) {
				master.COST_NO = params.get("COST_NO") != null ? ParserUtils.getLong(params, "COST_NO") : null;
			}
			if (params.containsKey("CURRENCY_NO")) {
				master.CURRENCY_NO = params.get("CURRENCY_NO") != null ? ParserUtils.getLong(params, "CURRENCY_NO")
						: null;
			}
			if (params.containsKey("CURR_BU")) {
				master.CURR_BU = params.get("CURR_BU") != null ? ParserUtils.getLong(params, "CURR_BU") : null;
			}
			if (params.containsKey("CUSTOMER_NO")) {
				master.CUSTOMER_NO = params.get("CUSTOMER_NO") != null ? ParserUtils.getLong(params, "CUSTOMER_NO")
						: null;
			}
			if (params.containsKey("CUST_WO_NO")) {
				master.CUST_WO_NO = params.get("CUST_WO_NO") != null ? ParserUtils.getString(params, "CUST_WO_NO")
						: null;
			}
			if (params.containsKey("DEPARTURE_TIME")) {
				master.DEPARTURE_TIME = params.get("DEPARTURE_TIME") != null
						? ParserUtils.getDate(params, "DEPARTURE_TIME")
						: null;
			}
			if (params.containsKey("DESCR")) {
				master.DESCR = params.get("DESCR") != null ? ParserUtils.getString(params, "DESCR") : null;
			}
			if (params.containsKey("DESTINATION_CONTRACT")) {
				master.DESTINATION_CONTRACT = params.get("DESTINATION_CONTRACT") != null
						? ParserUtils.getString(params, "DESTINATION_CONTRACT")
						: null;
			}
			if (params.containsKey("DISCOUNT_INVOICE")) {
				master.DISCOUNT_INVOICE = params.get("DISCOUNT_INVOICE") != null
						? ParserUtils.getLong(params, "DISCOUNT_INVOICE")
						: null;
			}
			if (params.containsKey("DISCOUNT_ITEM")) {
				master.DISCOUNT_ITEM = params.get("DISCOUNT_ITEM") != null
						? ParserUtils.getLong(params, "DISCOUNT_ITEM")
						: null;
			}
			if (params.containsKey("DISCOUNT_TOTAL")) {
				master.DISCOUNT_TOTAL = params.get("DISCOUNT_TOTAL") != null
						? ParserUtils.getDouble(params, "DISCOUNT_TOTAL")
						: null;
			}
			if (params.containsKey("DISCOUNT_TYPE")) {
				master.DISCOUNT_TYPE = params.get("DISCOUNT_TYPE") != null
						? ParserUtils.getString(params, "DISCOUNT_TYPE")
						: null;
			}
			if (params.containsKey("DRIVER_NAME")) {
				master.DRIVER_NAME = params.get("DRIVER_NAME") != null ? ParserUtils.getString(params, "DRIVER_NAME")
						: null;
			}
			if (params.containsKey("DRIVER_TEL")) {
				master.DRIVER_TEL = params.get("DRIVER_TEL") != null ? ParserUtils.getString(params, "DRIVER_TEL")
						: null;
			}
			if (params.containsKey("EMP_NO")) {
				master.EMP_NO = params.get("EMP_NO") != null ? ParserUtils.getLong(params, "EMP_NO") : null;
			}
			if (params.containsKey("EXCHANGE_RATE")) {
				master.EXCHANGE_RATE = params.get("EXCHANGE_RATE") != null
						? ParserUtils.getDouble(params, "EXCHANGE_RATE")
						: null;
			}
			if (params.containsKey("FLOOR_NO")) {
				master.FLOOR_NO = params.get("FLOOR_NO") != null ? ParserUtils.getLong(params, "FLOOR_NO") : null;
			}
			if (params.containsKey("GATE_ENTRY_NO")) {
				master.GATE_ENTRY_NO = params.get("GATE_ENTRY_NO") != null
						? ParserUtils.getLong(params, "GATE_ENTRY_NO")
						: null;
			}
			if (params.containsKey("GENGATEPASSIN_NO")) {
				master.GENGATEPASSIN_NO = params.get("GENGATEPASSIN_NO") != null
						? ParserUtils.getLong(params, "GENGATEPASSIN_NO")
						: null;
			}
			if (params.containsKey("GEN_DOC_NO")) {
				master.GEN_DOC_NO = params.get("GEN_DOC_NO") != null ? ParserUtils.getLong(params, "GEN_DOC_NO") : null;
			}
			if (params.containsKey("GL_POSTDATE")) {
				master.GL_POSTDATE = params.get("GL_POSTDATE") != null ? ParserUtils.getDate(params, "GL_POSTDATE")
						: null;
			}
			if (params.containsKey("GL_POST_DATE")) {
				master.GL_POST_DATE = params.get("GL_POST_DATE") != null ? ParserUtils.getDate(params, "GL_POST_DATE")
						: null;
			}
			if (params.containsKey("GRAND_TOTAL")) {
				master.GRAND_TOTAL = params.get("GRAND_TOTAL") != null ? ParserUtils.getDouble(params, "GRAND_TOTAL")
						: null;
			}
			if (params.containsKey("INSPECTION_DATE")) {
				master.INSPECTION_DATE = params.get("INSPECTION_DATE") != null
						? ParserUtils.getDate(params, "INSPECTION_DATE")
						: null;
			}
			if (params.containsKey("INTERNAL_SLNO")) {
				master.INTERNAL_SLNO = params.get("INTERNAL_SLNO") != null
						? ParserUtils.getLong(params, "INTERNAL_SLNO")
						: null;
			}
			if (params.containsKey("ISSUED_FLAG")) {
				master.ISSUED_FLAG = params.get("ISSUED_FLAG") != null ? ParserUtils.getLong(params, "ISSUED_FLAG")
						: null;
			}
			if (params.containsKey("ITEMRETURN_NO")) {
				master.ITEMRETURN_NO = params.get("ITEMRETURN_NO") != null
						? ParserUtils.getLong(params, "ITEMRETURN_NO")
						: null;
			}
			if (params.containsKey("ITEM_LIST_TYPE")) {
				master.ITEM_LIST_TYPE = params.get("ITEM_LIST_TYPE") != null
						? ParserUtils.getString(params, "ITEM_LIST_TYPE")
						: null;
			}
			if (params.containsKey("ITEM_TYPE")) {
				master.ITEM_TYPE = params.get("ITEM_TYPE") != null ? ParserUtils.getString(params, "ITEM_TYPE") : null;
			}
			if (params.containsKey("ITEM_TYPE_TMP")) {
				master.ITEM_TYPE_TMP = params.get("ITEM_TYPE_TMP") != null
						? ParserUtils.getLong(params, "ITEM_TYPE_TMP")
						: null;
			}
			if (params.containsKey("LINE_NO")) {
				master.LINE_NO = params.get("LINE_NO") != null ? ParserUtils.getLong(params, "LINE_NO") : null;
			}
			if (params.containsKey("LO_NO")) {
				master.LO_NO = params.get("LO_NO") != null ? ParserUtils.getLong(params, "LO_NO") : null;
			}
			if (params.containsKey("LREQ_NO")) {
				master.LREQ_NO = params.get("LREQ_NO") != null ? ParserUtils.getLong(params, "LREQ_NO") : null;
			}
			if (params.containsKey("MC_TRN_NO")) {
				master.MC_TRN_NO = params.get("MC_TRN_NO") != null ? ParserUtils.getLong(params, "MC_TRN_NO") : null;
			}
			if (params.containsKey("NOTE")) {
				master.NOTE = params.get("NOTE") != null ? ParserUtils.getString(params, "NOTE") : null;
			}
			if (params.containsKey("OFFER_NO")) {
				master.OFFER_NO = ParserUtils.getLong(params, "OFFER_NO") != null
						? ParserUtils.getLong(params, "OFFER_NO")
						: null;
			}
			if (params.containsKey("PI_NO")) {
				master.PI_NO = ParserUtils.getLong(params, "PI_NO") != null ? ParserUtils.getLong(params, "PI_NO")
						: null;
			}
			if (params.containsKey("PLACE_OF_DESTINATION")) {
				master.PLACE_OF_DESTINATION = params.get("PLACE_OF_DESTINATION") != null
						? ParserUtils.getString(params, "PLACE_OF_DESTINATION")
						: null;
			}
			if (params.containsKey("PLACE_OF_LOADING")) {
				master.PLACE_OF_LOADING = params.get("PLACE_OF_LOADING") != null
						? ParserUtils.getString(params, "PLACE_OF_LOADING")
						: null;
			}
			if (params.containsKey("POST_BY")) {
				master.POST_BY = params.get("POST_BY") != null ? ParserUtils.getLong(params, "POST_BY") : null;
			}
			if (params.containsKey("POST_DATE")) {
				master.POST_DATE = params.get("POST_DATE") != null ? ParserUtils.getDate(params, "POST_DATE") : null;
			}
			if (params.containsKey("POST_FLAG")) {
				master.POST_FLAG = params.get("POST_FLAG") != null ? ParserUtils.getLong(params, "POST_FLAG") : null;
			}
			if (params.containsKey("POS_FLAG")) {
				master.POS_FLAG = params.get("POS_FLAG") != null ? ParserUtils.getLong(params, "POS_FLAG") : null;
			}
			if (params.containsKey("POS_TYPE")) {
				master.POS_TYPE = params.get("POS_TYPE") != null ? ParserUtils.getString(params, "POS_TYPE") : null;
			}
			if (params.containsKey("PRD_END_TIME")) {
				master.PRD_END_TIME = params.get("PRD_END_TIME") != null ? ParserUtils.getLong(params, "PRD_END_TIME")
						: null;
			}
			if (params.containsKey("PRD_START_TIME")) {
				master.PRD_START_TIME = params.get("PRD_START_TIME") != null
						? ParserUtils.getLong(params, "PRD_START_TIME")
						: null;
			}
			if (params.containsKey("PRD_TFG_REJ_QTY")) {
				master.PRD_TFG_REJ_QTY = params.get("PRD_TFG_REJ_QTY") != null
						? ParserUtils.getDouble(params, "PRD_TFG_REJ_QTY")
						: null;
			}
			if (params.containsKey("PRD_TGT_FG_QTY")) {
				master.PRD_TGT_FG_QTY = params.get("PRD_TGT_FG_QTY") != null
						? ParserUtils.getDouble(params, "PRD_TGT_FG_QTY")
						: null;
			}
			if (params.containsKey("PRINT_COMPANY_NO")) {
				master.PRINT_COMPANY_NO = params.get("PRINT_COMPANY_NO") != null
						? ParserUtils.getLong(params, "PRINT_COMPANY_NO")
						: null;
			}
			if (params.containsKey("PROD_BATCH_NO")) {
				master.PROD_BATCH_NO = params.get("PROD_BATCH_NO") != null
						? ParserUtils.getString(params, "PROD_BATCH_NO")
						: null;
			}
			if (params.containsKey("PROGRAM_NO")) {
				master.PROGRAM_NO = params.get("PROGRAM_NO") != null ? ParserUtils.getLong(params, "PROGRAM_NO") : null;
			}
			if (params.containsKey("PURCHASE_AMENDMENT_DATE")) {
				master.PURCHASE_AMENDMENT_DATE = params.get("PURCHASE_AMENDMENT_DATE") != null
						? ParserUtils.getDate(params, "PURCHASE_AMENDMENT_DATE")
						: null;
			}
			if (params.containsKey("PURCHASE_AMENDMENT_NO")) {
				master.PURCHASE_AMENDMENT_NO = params.get("PURCHASE_AMENDMENT_NO") != null
						? ParserUtils.getString(params, "PURCHASE_AMENDMENT_NO")
						: null;
			}
			if (params.containsKey("PURCHASE_ORDER_DATE")) {
				master.PURCHASE_ORDER_DATE = params.get("PURCHASE_ORDER_DATE") != null
						? ParserUtils.getDate(params, "PURCHASE_ORDER_DATE")
						: null;
			}
			if (params.containsKey("PURCHASE_ORDER_NO")) {
				master.PURCHASE_ORDER_NO = params.get("PURCHASE_ORDER_NO") != null
						? ParserUtils.getString(params, "PURCHASE_ORDER_NO")
						: null;
			}
			if (params.containsKey("PURCONTRACT_NO")) {
				master.PURCONTRACT_NO = params.get("PURCONTRACT_NO") != null
						? ParserUtils.getLong(params, "PURCONTRACT_NO")
						: null;
			}
			if (params.containsKey("QA_BY")) {
				master.QA_BY = params.get("QA_BY") != null ? ParserUtils.getLong(params, "QA_BY") : null;
			}
			if (params.containsKey("QC_ID")) {
				master.QC_ID = params.get("QC_ID") != null ? ParserUtils.getString(params, "QC_ID") : null;
			}
			if (params.containsKey("QC_LATER_TO")) {
				master.QC_LATER_TO = params.get("QC_LATER_TO") != null ? ParserUtils.getString(params, "QC_LATER_TO")
						: null;
			}
			if (params.containsKey("QUALITY_NOTE")) {
				master.QUALITY_NOTE = params.get("QUALITY_NOTE") != null ? ParserUtils.getString(params, "QUALITY_NOTE")
						: null;
			}
			if (params.containsKey("RCV_ASSIGN_TO")) {
				master.RCV_ASSIGN_TO = params.get("RCV_ASSIGN_TO") != null
						? ParserUtils.getString(params, "RCV_ASSIGN_TO")
						: null;
			}
			if (params.containsKey("RCV_CONFIRM")) {
				master.RCV_CONFIRM = params.get("RCV_CONFIRM") != null ? ParserUtils.getLong(params, "RCV_CONFIRM")
						: null;
			}
			if (params.containsKey("RCV_FLAG")) {
				master.RCV_FLAG = params.get("RCV_FLAG") != null ? ParserUtils.getLong(params, "RCV_FLAG") : null;
			}
			if (params.containsKey("RECEIVE_BY_NAME")) {
				master.RECEIVE_BY_NAME = params.get("RECEIVE_BY_NAME") != null
						? ParserUtils.getString(params, "RECEIVE_BY_NAME")
						: null;
			}
			if (params.containsKey("REF_COMPANY_NO")) {
				master.REF_COMPANY_NO = params.get("REF_COMPANY_NO") != null
						? ParserUtils.getLong(params, "REF_COMPANY_NO")
						: null;
			}
			if (params.containsKey("REF_COMPANY_TRN_NO")) {
				master.REF_COMPANY_TRN_NO = params.get("REF_COMPANY_TRN_NO") != null
						? ParserUtils.getLong(params, "REF_COMPANY_TRN_NO")
						: null;
			}
			if (params.containsKey("REF_INTER_PAYMENT_NO")) {
				master.REF_INTER_PAYMENT_NO = params.get("REF_INTER_PAYMENT_NO") != null
						? ParserUtils.getLong(params, "REF_INTER_PAYMENT_NO")
						: null;
			}
			if (params.containsKey("REF_INVOICE_NO")) {
				master.REF_INVOICE_NO = params.get("REF_INVOICE_NO") != null
						? ParserUtils.getLong(params, "REF_INVOICE_NO")
						: null;
			}
			if (params.containsKey("REF_NO")) {
				master.REF_NO = params.get("REF_NO") != null ? ParserUtils.getString(params, "REF_NO") : null;
			}
			if (params.containsKey("REF_TRN_NO")) {
				master.REF_TRN_NO = params.get("REF_TRN_NO") != null ? ParserUtils.getLong(params, "REF_TRN_NO") : null;
			}
			if (params.containsKey("REQ_FOR_QTY")) {
				master.REQ_FOR_QTY = params.get("REQ_FOR_QTY") != null ? ParserUtils.getDouble(params, "REQ_FOR_QTY")
						: null;
			}
			if (params.containsKey("REQ_NO")) {
				master.REQ_NO = params.get("REQ_NO") != null ? ParserUtils.getLong(params, "REQ_NO") : null;
			}
			if (params.containsKey("ROUND_DIFF")) {
				master.ROUND_DIFF = params.get("ROUND_DIFF") != null ? ParserUtils.getLong(params, "ROUND_DIFF") : null;
			}
			if (params.containsKey("SALESCONTRACT_NO")) {
				master.SALESCONTRACT_NO = params.get("SALESCONTRACT_NO") != null
						? ParserUtils.getLong(params, "SALESCONTRACT_NO")
						: null;
			}
			if (params.containsKey("SALES_TOTAL")) {
				master.SALES_TOTAL = params.get("SALES_TOTAL") != null ? ParserUtils.getDouble(params, "SALES_TOTAL")
						: null;
			}
			if (params.containsKey("SALES_TYPE")) {
				master.SALES_TYPE = params.get("SALES_TYPE") != null ? ParserUtils.getString(params, "SALES_TYPE")
						: null;
			}
			if (params.containsKey("SALES_TYPE_NO")) {
				master.SALES_TYPE_NO = params.get("SALES_TYPE_NO") != null
						? ParserUtils.getLong(params, "SALES_TYPE_NO")
						: null;
			}
			if (params.containsKey("SECURITY_SLNO")) {
				master.SECURITY_SLNO = params.get("SECURITY_SLNO") != null
						? ParserUtils.getLong(params, "SECURITY_SLNO")
						: null;
			}
			if (params.containsKey("SHIFTDTL_NO")) {
				master.SHIFTDTL_NO = params.get("SHIFTDTL_NO") != null ? ParserUtils.getLong(params, "SHIFTDTL_NO")
						: null;
			}
			if (params.containsKey("SI_NO")) {
				master.SI_NO = params.get("SI_NO") != null ? ParserUtils.getLong(params, "SI_NO") : null;
			}
			if (params.containsKey("SOURCE_NO")) {
				master.SOURCE_NO = params.get("SOURCE_NO") != null ? ParserUtils.getLong(params, "SOURCE_NO") : null;
			}
			if (params.containsKey("SO_NO")) {
				master.SO_NO = params.get("SO_NO") != null ? ParserUtils.getLong(params, "SO_NO") : null;
			}
			if (params.containsKey("SPECIAL_FLAG")) {
				master.SPECIAL_FLAG = params.get("SPECIAL_FLAG") != null ? ParserUtils.getLong(params, "SPECIAL_FLAG")
						: null;
			}
			if (params.containsKey("SR_DATE")) {
				master.SR_DATE = params.get("SR_DATE") != null ? ParserUtils.getDate(params, "SR_DATE") : null;
			}
			if (params.containsKey("SR_ID")) {
				master.SR_ID = params.get("SR_ID") != null ? ParserUtils.getString(params, "SR_ID") : null;
			}
			if (params.containsKey("SS_CREATED_ON")) {
				master.SS_CREATED_ON = params.get("SS_CREATED_ON") != null
						? ParserUtils.getString(params, "SS_CREATED_ON")
						: null;
			}
			if (params.containsKey("SS_CREATOR")) {
				master.SS_CREATOR = params.get("SS_CREATOR") != null ? ParserUtils.getLong(params, "SS_CREATOR") : null;
			}
			if (params.containsKey("SS_IS_DELETED")) {
				master.SS_IS_DELETED = params.get("SS_IS_DELETED") != null
						? ParserUtils.getLong(params, "SS_IS_DELETED")
						: null;
			}
			if (params.containsKey("SS_IS_UPLOADED")) {
				master.SS_IS_UPLOADED = params.get("SS_IS_UPLOADED") != null
						? ParserUtils.getLong(params, "SS_IS_UPLOADED")
						: null;
			}
			if (params.containsKey("SS_MODIFIED_ON")) {
				master.SS_MODIFIED_ON = params.get("SS_MODIFIED_ON") != null
						? ParserUtils.getString(params, "SS_MODIFIED_ON")
						: null;
			}
			if (params.containsKey("SS_MODIFIER")) {
				master.SS_MODIFIER = params.get("SS_MODIFIER") != null ? ParserUtils.getLong(params, "SS_MODIFIER")
						: null;
			}
			if (params.containsKey("SS_OG_NO")) {
				master.SS_OG_NO = params.get("SS_OG_NO") != null ? ParserUtils.getLong(params, "SS_OG_NO") : null;
			}
			if (params.containsKey("SS_UPLOADED_ON")) {
				master.SS_UPLOADED_ON = params.get("SS_UPLOADED_ON") != null
						? ParserUtils.getString(params, "SS_UPLOADED_ON")
						: null;
			}
			if (params.containsKey("STORE_USER_TEL")) {
				master.STORE_USER_TEL = params.get("STORE_USER_TEL") != null
						? ParserUtils.getString(params, "STORE_USER_TEL")
						: null;
			}
			if (params.containsKey("SUBCON_NO")) {
				master.SUBCON_NO = params.get("SUBCON_NO") != null ? ParserUtils.getLong(params, "SUBCON_NO") : null;
			}
			if (params.containsKey("SUPPLIER_NO")) {
				master.SUPPLIER_NO = params.get("SUPPLIER_NO") != null ? ParserUtils.getLong(params, "SUPPLIER_NO")
						: null;
			}
			if (params.containsKey("SUPPLY_DATE")) {
				master.SUPPLY_DATE = params.get("SUPPLY_DATE") != null ? ParserUtils.getDate(params, "SUPPLY_DATE")
						: null;
			}
			if (params.containsKey("SUPP_RCPT_NO")) {
				master.SUPP_RCPT_NO = params.get("SUPP_RCPT_NO") != null ? ParserUtils.getString(params, "SUPP_RCPT_NO")
						: null;
			}
			if (params.containsKey("TRANSPORT_AGENCY")) {
				master.TRANSPORT_AGENCY = params.get("TRANSPORT_AGENCY") != null
						? ParserUtils.getString(params, "TRANSPORT_AGENCY")
						: null;
			}
			if (params.containsKey("TRANSPORT_AGENCY_NO")) {
				master.TRANSPORT_AGENCY_NO = params.get("TRANSPORT_AGENCY_NO") != null
						? ParserUtils.getLong(params, "TRANSPORT_AGENCY_NO")
						: null;
			}
			if (params.containsKey("TRNTYPE_NO")) {
				master.TRNTYPE_NO = params.get("TRNTYPE_NO") != null ? ParserUtils.getLong(params, "TRNTYPE_NO") : null;
			}
			if (params.containsKey("TRN_BU")) {
				master.TRN_BU = params.get("TRN_BU") != null ? ParserUtils.getLong(params, "TRN_BU") : null;
			}
			if (params.containsKey("TRN_BY")) {
				master.TRN_BY = params.get("TRN_BY") != null ? ParserUtils.getLong(params, "TRN_BY") : null;
			}
			if (params.containsKey("TRN_DATE")) {
				master.TRN_DATE = params.get("TRN_DATE") != null ? ParserUtils.getDate(params, "TRN_DATE") : null;
			}
			if (params.containsKey("TRN_NO")) {
				master.TRN_NO = params.get("TRN_NO") != null ? ParserUtils.getLong(params, "TRN_NO") : null;
			}
			if (params.containsKey("VAT_AMOUNT")) {
				master.VAT_AMOUNT = params.get("VAT_AMOUNT") != null ? ParserUtils.getDouble(params, "VAT_AMOUNT")
						: null;
			}
			if (params.containsKey("VAT_PCT")) {
				master.VAT_PCT = params.get("VAT_PCT") != null ? ParserUtils.getLong(params, "VAT_PCT") : null;
			}
			if (params.containsKey("VEHICLE_LICENSE_NO")) {
				master.VEHICLE_LICENSE_NO = params.get("VEHICLE_LICENSE_NO") != null
						? ParserUtils.getString(params, "VEHICLE_LICENSE_NO")
						: null;
			}
			if (params.containsKey("VEHICLE_NO")) {
				master.VEHICLE_NO = params.get("VEHICLE_NO") != null ? ParserUtils.getString(params, "VEHICLE_NO")
						: null;
			}
			if (params.containsKey("VOID_FLAG")) {
				master.VOID_FLAG = params.get("VOID_FLAG") != null ? ParserUtils.getString(params, "VOID_FLAG") : null;
			}
			if (params.containsKey("V_NO")) {
				master.V_NO = params.get("V_NO") != null ? ParserUtils.getLong(params, "V_NO") : null;
			}
			if (params.containsKey("WASHJOB_NO")) {
				master.WASHJOB_NO = params.get("WASHJOB_NO") != null ? ParserUtils.getLong(params, "WASHJOB_NO") : null;
			}
			if (params.containsKey("WASHPROCESS_NO")) {
				master.WASHPROCESS_NO = params.get("WASHPROCESS_NO") != null
						? ParserUtils.getLong(params, "WASHPROCESS_NO")
						: null;
			}
			if (params.containsKey("WO_NO")) {
				master.WO_NO = params.get("WO_NO") != null ? ParserUtils.getLong(params, "WO_NO") : null;
			}
			// transient field
			if (params.containsKey("BU_NAME")) {
				master.BU_NAME = params.get("BU_NAME") != null ? ParserUtils.getString(params, "BU_NAME") : null;
			}
			if (params.containsKey("REQ_ID")) {
				master.REQ_ID = params.get("REQ_ID") != null ? ParserUtils.getString(params, "REQ_ID") : null;
			}
			if (params.containsKey("TRN_BU_NAME")) {
				master.TRN_BU_NAME = params.get("TRN_BU_NAME") != null ? ParserUtils.getString(params, "TRN_BU_NAME")
						: null;
			}
			if (params.containsKey("STORE_FLAG")) {
				master.STORE_FLAG = params.get("STORE_FLAG") != null ? ParserUtils.getLong(params, "STORE_FLAG") : null;
			}
			if (params.containsKey("OLD_TRN_NO")) {
				master.OLD_TRN_NO = params.get("OLD_TRN_NO") != null ? ParserUtils.getLong(params, "OLD_TRN_NO") : null;
			}
			if (params.containsKey("NEW_TRN_NO")) {
				master.NEW_TRN_NO = params.get("NEW_TRN_NO") != null ? ParserUtils.getLong(params, "NEW_TRN_NO") : null;
			}
			if (params.containsKey("ORIG_SQL_STATE")) {
				master.ORIG_SQL_STATE = params.get("ORIG_SQL_STATE") != null
						? ParserUtils.getLong(params, "ORIG_SQL_STATE")
						: null;
			}
			if (params.containsKey("POST_TRN_NO")) {
				master.POST_TRN_NO = params.get("POST_TRN_NO") != null ? ParserUtils.getLong(params, "POST_TRN_NO")
						: null;
			}
			if (params.containsKey("MASTER_P_NO")) {
				master.MASTER_P_NO = params.get("MASTER_P_NO") != null ? ParserUtils.getLong(params, "MASTER_P_NO")
						: null;
			}
			if (params.containsKey("COST_PP_FLAG")) {
				master.COST_PP_FLAG = params.get("COST_PP_FLAG") != null ? ParserUtils.getLong(params, "COST_PP_FLAG")
						: null;
			}
			if (params.containsKey("SRL_FLAG")) {
				master.SRL_FLAG = params.get("SRL_FLAG") != null ? ParserUtils.getLong(params, "SRL_FLAG") : null;
			}
			if (params.containsKey("PP_FLAG")) {
				master.PP_FLAG = params.get("PP_FLAG") != null ? ParserUtils.getLong(params, "PP_FLAG") : null;
			}
			if (params.containsKey("PUR_CON_NO")) {
				master.PUR_CON_NO = params.get("PUR_CON_NO") != null ? ParserUtils.getLong(params, "PUR_CON_NO") : null;
			}
			if (params.containsKey("WO_NO_AV")) {
				master.WO_NO_AV = params.get("WO_NO_AV") != null ? ParserUtils.getLong(params, "WO_NO_AV") : null;
			}
			if (params.containsKey("PREQ_NO")) {
				master.PREQ_NO = params.get("PREQ_NO") != null ? ParserUtils.getLong(params, "PREQ_NO") : null;
			}
			if (params.containsKey("SUPPOFFER_NO")) {
				master.SUPPOFFER_NO = params.get("SUPPOFFER_NO") != null ? ParserUtils.getLong(params, "SUPPOFFER_NO")
						: null;
			}
			if (params.containsKey("BU_NO")) {
				master.BU_NO = params.get("BU_NO") != null ? ParserUtils.getLong(params, "BU_NO") : null;
			}
			if (params.containsKey("CUR_NO")) {
				master.CUR_NO = params.get("CUR_NO") != null ? ParserUtils.getLong(params, "CUR_NO") : null;
			}
			if (params.containsKey("SL_CONTRACT_NO")) {
				master.SL_CONTRACT_NO = params.get("SL_CONTRACT_NO") != null
						? ParserUtils.getLong(params, "SL_CONTRACT_NO")
						: null;
			}
			if (params.containsKey("START_NO")) {
				master.START_NO = params.get("START_NO") != null ? ParserUtils.getLong(params, "START_NO") : null;
			}
			if (params.containsKey("SRL_RANGE_FLAG")) {
				master.SRL_RANGE_FLAG = params.get("SRL_RANGE_FLAG") != null
						? ParserUtils.getLong(params, "SRL_RANGE_FLAG")
						: null;
			}
			if (params.containsKey("BATCH_NO")) {
				master.BATCH_NO = params.get("BATCH_NO") != null ? ParserUtils.getLong(params, "BATCH_NO") : null;
			}
			if (params.containsKey("ITEM_NO")) {
				master.ITEM_NO = params.get("ITEM_NO") != null ? ParserUtils.getLong(params, "ITEM_NO") : null;
			}
			if (params.containsKey("ISU_ITEMSRL_NO")) {
				master.ISU_ITEMSRL_NO = params.get("ISU_ITEMSRL_NO") != null
						? ParserUtils.getLong(params, "ISU_ITEMSRL_NO")
						: null;
			}
			if (params.containsKey("SL_NO")) {
				master.SL_NO = params.get("SL_NO") != null ? ParserUtils.getLong(params, "SL_NO") : null;
			}
			if (params.containsKey("ITEMSRL_NO")) {
				master.ITEMSRL_NO = params.get("ITEMSRL_NO") != null ? ParserUtils.getLong(params, "ITEMSRL_NO") : null;
			}
			if (params.containsKey("END_NO")) {
				master.END_NO = params.get("END_NO") != null ? ParserUtils.getLong(params, "END_NO") : null;
			}
			if (params.containsKey("REQ_DATE")) {
				master.REQ_DATE = params.get("REQ_DATE") != null ? ParserUtils.getDate(params, "REQ_DATE") : null;
			}
			if (params.containsKey("REF_TRN_DATE")) {
				master.REF_TRN_DATE = params.get("REF_TRN_DATE") != null ? ParserUtils.getDate(params, "REF_TRN_DATE")
						: null;
			}
			if (params.containsKey("RCV_QTY")) {
				master.RCV_QTY = params.get("RCV_QTY") != null ? ParserUtils.getDouble(params, "RCV_QTY") : null;
			}
			if (params.containsKey("LOC_NAME")) {
				master.LOC_NAME = params.get("LOC_NAME") != null ? ParserUtils.getString(params, "LOC_NAME") : null;
			}
			if (params.containsKey("STORE_NAME")) {
				master.STORE_NAME = params.get("STORE_NAME") != null ? ParserUtils.getString(params, "STORE_NAME")
						: null;
			}
			if (params.containsKey("CUSTOMER_NAME")) {
				master.CUSTOMER_NAME = params.get("CUSTOMER_NAME") != null
						? ParserUtils.getString(params, "CUSTOMER_NAME")
						: null;
			}
			if (params.containsKey("COST_NAME")) {
				master.COST_NAME = params.get("COST_NAME") != null ? ParserUtils.getString(params, "COST_NAME") : null;
			}
			if (params.containsKey("CURRENCY")) {
				master.CURRENCY = params.get("CURRENCY") != null ? ParserUtils.getString(params, "CURRENCY") : null;
			}
			if (params.containsKey("WO_TYPE")) {
				master.WO_TYPE = params.get("WO_TYPE") != null ? ParserUtils.getString(params, "WO_TYPE") : null;
			}
			if (params.containsKey("DESCRIPTION")) {
				master.DESCRIPTION = params.get("DESCRIPTION") != null ? ParserUtils.getString(params, "DESCRIPTION")
						: null;
			}
			if (params.containsKey("DML_TYPE")) {
				master.DML_TYPE = params.get("DML_TYPE") != null ? ParserUtils.getString(params, "DML_TYPE") : null;
			}
			if (params.containsKey("ITEM")) {
				master.ITEM = params.get("ITEM") != null ? ParserUtils.getString(params, "ITEM") : null;
			}
			if (params.containsKey("V_TRN_ID")) {
				master.V_TRN_ID = params.get("V_TRN_ID") != null ? ParserUtils.getString(params, "V_TRN_ID") : null;
			}
			if (params.containsKey("TRN_LIST")) {
				master.TRN_LIST = params.get("TRN_LIST") != null ? ParserUtils.getString(params, "TRN_LIST") : null;
			}
			if (params.containsKey("ERROR")) {
				master.ERROR = params.get("ERROR") != null ? ParserUtils.getString(params, "ERROR") : null;
			}
			if (params.containsKey("REF_TRN_ID")) {
				master.REF_TRN_ID = params.get("REF_TRN_ID") != null ? ParserUtils.getString(params, "REF_TRN_ID")
						: null;
			}
			if (params.containsKey("GENGATEPASSIN_ID")) {
				master.GENGATEPASSIN_ID = params.get("GENGATEPASSIN_ID") != null
						? ParserUtils.getString(params, "GENGATEPASSIN_ID")
						: null;
			}
			if (params.containsKey("SUPPLIER")) {
				master.SUPPLIER = params.get("SUPPLIER") != null ? ParserUtils.getString(params, "SUPPLIER") : null;
			}
			if (params.containsKey("WO_ID")) {
				master.WO_ID = params.get("WO_ID") != null ? ParserUtils.getString(params, "WO_ID") : null;
			}
			if (params.containsKey("REF_ID")) {
				master.REF_ID = params.get("REF_ID") != null ? ParserUtils.getString(params, "REF_ID") : null;
			}
			if (params.containsKey("PURDOCUMENT_ID")) {
				master.PURDOCUMENT_ID = params.get("PURDOCUMENT_ID") != null
						? ParserUtils.getString(params, "PURDOCUMENT_ID")
						: null;
			}
			if (params.containsKey("BILL_DATE")) {
				master.BILL_DATE = params.get("BILL_DATE") != null ? ParserUtils.getString(params, "BILL_DATE") : null;
			}
			if (params.containsKey("WO_DATE")) {
				master.WO_DATE = params.get("WO_DATE") != null ? ParserUtils.getString(params, "WO_DATE") : null;
			}
			if (params.containsKey("FLOOR_NAME")) {
				master.FLOOR_NAME = params.get("FLOOR_NAME") != null ? ParserUtils.getString(params, "FLOOR_NAME")
						: null;
			}
			if (params.containsKey("LINE_NAME")) {
				master.LINE_NAME = params.get("LINE_NAME") != null ? ParserUtils.getString(params, "LINE_NAME") : null;
			}
			if (params.containsKey("COMMENT")) {
				master.COMMENT = params.get("COMMENT") != null ? ParserUtils.getString(params, "COMMENT") : null;
			}
			if (params.containsKey("BEARER_NAME")) {
				master.BEARER_NAME = params.get("BEARER_NAME") != null ? ParserUtils.getString(params, "BEARER_NAME")
						: null;
			}
			if (params.containsKey("BEARER_PHONE")) {
				master.BEARER_PHONE = params.get("BEARER_PHONE") != null ? ParserUtils.getString(params, "BEARER_PHONE")
						: null;
			}
			if (params.containsKey("TRN_NAME")) {
				master.TRN_NAME = params.get("TRN_NAME") != null ? ParserUtils.getString(params, "TRN_NAME") : null;
			}
		}
		if (params.containsKey("DTL_LIST")) {

			master.DTL_LIST = new ArrayList<>();
			ObjectMapper mapper = new ObjectMapper();
			mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

			for (Map<String, Object> dtl : dtl_list) {

				InTrndtl masterDtl = null;

				if (ParserUtils.getLong(dtl, "TRND_NO") != null && ParserUtils.getLong(dtl, "SQL_STATE") == 2) {
					Optional<InTrndtl> dtlOpt = dtlRepo.findById(ParserUtils.getLong(dtl, "TRND_NO"));
					{
						if (dtlOpt.isPresent()) {
							masterDtl = dtlOpt.get();
						}

						if (dtl.containsKey("SQL_STATE")) {
							masterDtl.SQL_STATE = dtl.get("SQL_STATE") != null ? ParserUtils.getLong(dtl, "SQL_STATE")
									: null;
							System.out.println("masterDtl.SQL_STATE::: " + masterDtl.SQL_STATE);
						}
						if (dtl.containsKey("ACTUAL_DC_QTY")) {
							masterDtl.ACTUAL_DC_QTY = dtl.get("ACTUAL_DC_QTY") != null
									? ParserUtils.getLong(dtl, "ACTUAL_DC_QTY")
									: null;
							System.out.println("masterDtl.ACTUAL_DC_QTY::: " + masterDtl.ACTUAL_DC_QTY);
						}
						if (dtl.containsKey("ACT_UNIT_PRICE")) {
							masterDtl.ACT_UNIT_PRICE = dtl.get("ACT_UNIT_PRICE") != null
									? ParserUtils.getDouble(dtl, "ACT_UNIT_PRICE")
									: null;
						}
						if (dtl.containsKey("ADJ_DEC_RATE")) {
							masterDtl.ADJ_DEC_RATE = dtl.get("ADJ_DEC_RATE") != null
									? ParserUtils.getDouble(dtl, "ADJ_DEC_RATE")
									: null;
						}
						if (dtl.containsKey("ADJ_INC_RATE")) {
							masterDtl.ADJ_INC_RATE = dtl.get("ADJ_INC_RATE") != null
									? ParserUtils.getDouble(dtl, "ADJ_INC_RATE")
									: null;
						}
						if (dtl.containsKey("ASSET_ACC_NO")) {
							masterDtl.ASSET_ACC_NO = dtl.get("ASSET_ACC_NO") != null
									? ParserUtils.getLong(dtl, "ASSET_ACC_NO")
									: null;
						}
						if (dtl.containsKey("BILLRETDTL_NO")) {
							masterDtl.BILLRETDTL_NO = dtl.get("BILLRETDTL_NO") != null
									? ParserUtils.getLong(dtl, "BILLRETDTL_NO")
									: null;
						}
						if (dtl.containsKey("BILL_DTL_NO")) {
							masterDtl.BILL_DTL_NO = dtl.get("BILL_DTL_NO") != null
									? ParserUtils.getLong(dtl, "BILL_DTL_NO")
									: null;
						}
						if (dtl.containsKey("BL_NO")) {
							masterDtl.BL_NO = dtl.get("BL_NO") != null ? ParserUtils.getString(dtl, "BL_NO") : " ";
						}
						if (dtl.containsKey("BOOKINGACC_NO")) {
							masterDtl.BOOKINGACC_NO = dtl.get("BOOKINGACC_NO") != null
									? ParserUtils.getLong(dtl, "BOOKINGACC_NO")
									: null;
						}
						if (dtl.containsKey("BOOKINGFAB_NO")) {
							masterDtl.BOOKINGFAB_NO = dtl.get("BOOKINGFAB_NO") != null
									? ParserUtils.getLong(dtl, "BOOKINGFAB_NO")
									: null;
						}
						if (dtl.containsKey("BOOKINGMANUAL_NO")) {
							masterDtl.BOOKINGMANUAL_NO = dtl.get("BOOKINGMANUAL_NO") != null
									? ParserUtils.getLong(dtl, "BOOKINGMANUAL_NO")
									: null;
						}
						if (dtl.containsKey("BOOKING_NO")) {
							masterDtl.BOOKING_NO = dtl.get("BOOKING_NO") != null
									? ParserUtils.getLong(dtl, "BOOKING_NO")
									: null;
						}
						if (dtl.containsKey("BOOK_QTY")) {
							masterDtl.BOOK_QTY = dtl.get("BOOK_QTY") != null ? ParserUtils.getDouble(dtl, "BOOK_QTY")
									: null;
						}
						if (dtl.containsKey("BOOK_UNIT_PRICE")) {
							masterDtl.BOOK_UNIT_PRICE = dtl.get("BOOK_UNIT_PRICE") != null
									? ParserUtils.getDouble(dtl, "BOOK_UNIT_PRICE")
									: null;
						}
						if (dtl.containsKey("BOOK_UOM_NO")) {
							masterDtl.BOOK_UOM_NO = dtl.get("BOOK_UOM_NO") != null
									? ParserUtils.getLong(dtl, "BOOK_UOM_NO")
									: null;
						}
						if (dtl.containsKey("BRAND_MFG")) {
							masterDtl.BRAND_MFG = dtl.get("BRAND_MFG") != null ? ParserUtils.getString(dtl, "BRAND_MFG")
									: null;
						}
						if (dtl.containsKey("COMPANY_NO")) {
							masterDtl.COMPANY_NO = dtl.get("COMPANY_NO") != null
									? ParserUtils.getLong(dtl, "COMPANY_NO")
									: null;
						}
						if (dtl.containsKey("CONDTL_NO")) {
							masterDtl.CONDTL_NO = dtl.get("CONDTL_NO") != null ? ParserUtils.getLong(dtl, "CONDTL_NO")
									: null;
						}
						if (dtl.containsKey("CONEDTL_NO")) {
							masterDtl.CONEDTL_NO = dtl.get("CONEDTL_NO") != null
									? ParserUtils.getLong(dtl, "CONEDTL_NO")
									: null;
						}
						if (dtl.containsKey("DESCR")) {
							masterDtl.DESCR = dtl.get("DESCR") != null ? ParserUtils.getString(dtl, "DESCR") : null;
						}
						if (dtl.containsKey("DISCOUNT")) {
							masterDtl.DISCOUNT = dtl.get("DISCOUNT") != null ? ParserUtils.getDouble(dtl, "DISCOUNT")
									: null;
						}
						if (dtl.containsKey("DISCOUNT_AMOUNT")) {
							masterDtl.DISCOUNT_AMOUNT = dtl.get("DISCOUNT_AMOUNT") != null
									? ParserUtils.getDouble(dtl, "DISCOUNT_AMOUNT")
									: null;
						}
						if (dtl.containsKey("DISCOUNT_ON")) {
							masterDtl.DISCOUNT_ON = dtl.get("DISCOUNT_ON") != null
									? ParserUtils.getString(dtl, "DISCOUNT_ON")
									: null;
						}
						if (dtl.containsKey("DISCOUNT_PCT")) {
							masterDtl.DISCOUNT_PCT = dtl.get("DISCOUNT_PCT") != null
									? ParserUtils.getLong(dtl, "DISCOUNT_PCT")
									: null;
						}
						if (dtl.containsKey("DISCOUNT_POLICY")) {
							masterDtl.DISCOUNT_POLICY = dtl.get("DISCOUNT_POLICY") != null
									? ParserUtils.getLong(dtl, "DISCOUNT_POLICY")
									: null;
						}
						if (dtl.containsKey("EXP_DATE")) {
							masterDtl.EXP_DATE = dtl.get("EXP_DATE") != null ? ParserUtils.getDate(dtl, "EXP_DATE")
									: null;
						}
						if (dtl.containsKey("GMTGRADE_NO")) {
							masterDtl.GMTGRADE_NO = dtl.get("GMTGRADE_NO") != null
									? ParserUtils.getLong(dtl, "GMTGRADE_NO")
									: null;
						}
						if (dtl.containsKey("ISSUE_AS")) {
							masterDtl.ISSUE_AS = dtl.get("ISSUE_AS") != null ? ParserUtils.getString(dtl, "ISSUE_AS")
									: null;
						}
						if (dtl.containsKey("ISU_QTY")) {
							masterDtl.ISU_QTY = dtl.get("ISU_QTY") != null ? ParserUtils.getDouble(dtl, "ISU_QTY")
									: null;
						}
						if (dtl.containsKey("ITEMRETURNDTL_NO")) {
							masterDtl.ITEMRETURNDTL_NO = dtl.get("ITEMRETURNDTL_NO") != null
									? ParserUtils.getLong(dtl, "ITEMRETURNDTL_NO")
									: null;
						}
						if (dtl.containsKey("ITEM_CODE_SPEC")) {
							masterDtl.ITEM_CODE_SPEC = dtl.get("ITEM_CODE_SPEC") != null
									? ParserUtils.getString(dtl, "ITEM_CODE_SPEC")
									: null;
						}
						if (dtl.containsKey("ITEM_COLOR")) {
							masterDtl.ITEM_COLOR = dtl.get("ITEM_COLOR") != null
									? ParserUtils.getString(dtl, "ITEM_COLOR")
									: null;
						}
						if (dtl.containsKey("ITEM_DESCRIPTION")) {
							masterDtl.ITEM_DESCRIPTION = dtl.get("ITEM_DESCRIPTION") != null
									? ParserUtils.getString(dtl, "ITEM_DESCRIPTION")
									: null;
						}
						if (dtl.containsKey("ITEM_ID_DISPLAY")) {
							masterDtl.ITEM_ID_DISPLAY = dtl.get("ITEM_ID_DISPLAY") != null
									? ParserUtils.getString(dtl, "ITEM_ID_DISPLAY")
									: null;
						}
						if (dtl.containsKey("ITEM_NAME_DISPLAY")) {
							masterDtl.ITEM_NAME_DISPLAY = dtl.get("ITEM_NAME_DISPLAY") != null
									? ParserUtils.getString(dtl, "ITEM_NAME_DISPLAY")
									: null;
						}
						if (dtl.containsKey("ITEM_NO")) {
							masterDtl.ITEM_NO = dtl.get("ITEM_NO") != null ? ParserUtils.getLong(dtl, "ITEM_NO") : null;
						}
						if (dtl.containsKey("ITEM_QUALITY")) {
							masterDtl.ITEM_QUALITY = dtl.get("ITEM_QUALITY") != null
									? ParserUtils.getString(dtl, "ITEM_QUALITY")
									: null;
						}
						if (dtl.containsKey("ITEM_SIZE")) {
							masterDtl.ITEM_SIZE = dtl.get("ITEM_SIZE") != null ? ParserUtils.getString(dtl, "ITEM_SIZE")
									: null;
						}
						if (dtl.containsKey("LEDGER_NO")) {
							masterDtl.LEDGER_NO = dtl.get("LEDGER_NO") != null ? ParserUtils.getString(dtl, "LEDGER_NO")
									: null;
						}
						if (dtl.containsKey("LOT")) {
							masterDtl.LOT = dtl.get("LOT") != null ? ParserUtils.getLong(dtl, "LOT") : null;
						}
						if (dtl.containsKey("LO_DTL_NO")) {
							masterDtl.LO_DTL_NO = dtl.get("LO_DTL_NO") != null ? ParserUtils.getLong(dtl, "LO_DTL_NO")
									: null;
						}
						if (dtl.containsKey("MODEL_INFO")) {
							masterDtl.MODEL_INFO = dtl.get("MODEL_INFO") != null
									? ParserUtils.getString(dtl, "MODEL_INFO")
									: null;
						}
						if (dtl.containsKey("OFFSET_ACC_NO")) {
							masterDtl.OFFSET_ACC_NO = dtl.get("OFFSET_ACC_NO") != null
									? ParserUtils.getLong(dtl, "OFFSET_ACC_NO")
									: null;
						}
						if (dtl.containsKey("ORDERACC_NO")) {
							masterDtl.ORDERACC_NO = dtl.get("ORDERACC_NO") != null
									? ParserUtils.getLong(dtl, "ORDERACC_NO")
									: null;
						}
						if (dtl.containsKey("ORDERFAB_NO")) {
							masterDtl.ORDERFAB_NO = dtl.get("ORDERFAB_NO") != null
									? ParserUtils.getLong(dtl, "ORDERFAB_NO")
									: null;
						}
						if (dtl.containsKey("OTHER_UNIT_PRICE")) {
							masterDtl.OTHER_UNIT_PRICE = dtl.get("OTHER_UNIT_PRICE") != null
									? ParserUtils.getDouble(dtl, "OTHER_UNIT_PRICE")
									: null;
						}
						if (dtl.containsKey("OUR_REF_NO")) {
							masterDtl.OUR_REF_NO = dtl.get("OUR_REF_NO") != null
									? ParserUtils.getLong(dtl, "OUR_REF_NO")
									: null;
						}
						if (dtl.containsKey("PACK_QTY")) {
							masterDtl.PACK_QTY = dtl.get("PACK_QTY") != null ? ParserUtils.getDouble(dtl, "PACK_QTY")
									: null;
						}
						if (dtl.containsKey("PACK_QTY_MANUAL")) {
							masterDtl.PACK_QTY_MANUAL = dtl.get("PACK_QTY_MANUAL") != null
									? ParserUtils.getLong(dtl, "PACK_QTY_MANUAL")
									: null;
						}
						if (dtl.containsKey("PACK_UNIT_MANUAL")) {
							masterDtl.PACK_UNIT_MANUAL = dtl.get("PACK_UNIT_MANUAL") != null
									? ParserUtils.getLong(dtl, "PACK_UNIT_MANUAL")
									: null;
						}
						if (dtl.containsKey("PACK_UOM_NO")) {
							masterDtl.PACK_UOM_NO = dtl.get("PACK_UOM_NO") != null
									? ParserUtils.getLong(dtl, "PACK_UOM_NO")
									: null;
						}
						if (dtl.containsKey("PAGE_NO")) {
							masterDtl.PAGE_NO = dtl.get("PAGE_NO") != null ? ParserUtils.getString(dtl, "PAGE_NO")
									: null;
						}
						if (dtl.containsKey("PER_PACK_UOC_QNTY")) {
							masterDtl.PER_PACK_UOC_QNTY = dtl.get("PER_PACK_UOC_QNTY") != null
									? ParserUtils.getDouble(dtl, "PER_PACK_UOC_QNTY")
									: null;
						}
						if (dtl.containsKey("PER_UNIT_LCM")) {
							masterDtl.PER_UNIT_LCM = dtl.get("PER_UNIT_LCM") != null
									? ParserUtils.getDouble(dtl, "PER_UNIT_LCM")
									: null;
						}
						if (dtl.containsKey("PHYREASON_NO")) {
							masterDtl.PHYREASON_NO = dtl.get("PHYREASON_NO") != null
									? ParserUtils.getLong(dtl, "PHYREASON_NO")
									: null;
						}
						if (dtl.containsKey("PHY_ADJUSTED_RATE")) {
							masterDtl.PHY_ADJUSTED_RATE = dtl.get("PHY_ADJUSTED_RATE") != null
									? ParserUtils.getDouble(dtl, "PHY_ADJUSTED_RATE")
									: null;
						}
						if (dtl.containsKey("PHY_STOCK_QTY")) {
							masterDtl.PHY_STOCK_QTY = dtl.get("PHY_STOCK_QTY") != null
									? ParserUtils.getDouble(dtl, "PHY_STOCK_QTY")
									: null;
						}
						if (dtl.containsKey("PROCESS_NO")) {
							masterDtl.PROCESS_NO = dtl.get("PROCESS_NO") != null
									? ParserUtils.getLong(dtl, "PROCESS_NO")
									: null;
						}
						if (dtl.containsKey("PR_TYPE")) {
							masterDtl.PR_TYPE = dtl.get("PR_TYPE") != null ? ParserUtils.getString(dtl, "PR_TYPE")
									: null;
						}
						if (dtl.containsKey("QA_QTY")) {
							masterDtl.QA_QTY = dtl.get("QA_QTY") != null ? ParserUtils.getDouble(dtl, "QA_QTY") : null;
						}
						if (dtl.containsKey("QC_FLAG")) {
							masterDtl.QC_FLAG = dtl.get("QC_FLAG") != null ? ParserUtils.getLong(dtl, "QC_FLAG") : null;
						}
						if (dtl.containsKey("QC_NOTES")) {
							masterDtl.QC_NOTES = dtl.get("QC_NOTES") != null ? ParserUtils.getString(dtl, "QC_NOTES")
									: null;
						}
						if (dtl.containsKey("RCV_QTY")) {
							masterDtl.RCV_QTY = dtl.get("RCV_QTY") != null ? ParserUtils.getDouble(dtl, "RCV_QTY")
									: null;
						}
						if (dtl.containsKey("REF_OUR_REF_NO")) {
							masterDtl.REF_OUR_REF_NO = dtl.get("REF_OUR_REF_NO") != null
									? ParserUtils.getLong(dtl, "REF_OUR_REF_NO")
									: null;
						}
						if (dtl.containsKey("REF_TRND_NO")) {
							masterDtl.REF_TRND_NO = dtl.get("REF_TRND_NO") != null
									? ParserUtils.getLong(dtl, "REF_TRND_NO")
									: null;
						}
						if (dtl.containsKey("REJECT_CAUSE_NO")) {
							masterDtl.REJECT_CAUSE_NO = dtl.get("REJECT_CAUSE_NO") != null
									? ParserUtils.getLong(dtl, "REJECT_CAUSE_NO")
									: null;
						}
						if (dtl.containsKey("REJECT_QTY")) {
							masterDtl.REJECT_QTY = dtl.get("REJECT_QTY") != null
									? ParserUtils.getDouble(dtl, "REJECT_QTY")
									: null;
						}
						if (dtl.containsKey("REQDTL_NO")) {
							masterDtl.REQDTL_NO = dtl.get("REQDTL_NO") != null ? ParserUtils.getLong(dtl, "REQDTL_NO")
									: null;
						}
						if (dtl.containsKey("SALE_PRICE")) {
							masterDtl.SALE_PRICE = dtl.get("SALE_PRICE") != null
									? ParserUtils.getDouble(dtl, "SALE_PRICE")
									: null;
						}
						if (dtl.containsKey("SOURCE_NO")) {
							masterDtl.SOURCE_NO = dtl.get("SOURCE_NO") != null ? ParserUtils.getLong(dtl, "SOURCE_NO")
									: null;
						}
						if (dtl.containsKey("SO_DTL_NO")) {
							masterDtl.SO_DTL_NO = dtl.get("SO_DTL_NO") != null ? ParserUtils.getLong(dtl, "SO_DTL_NO")
									: null;
						}
						if (dtl.containsKey("SS_CREATED_ON")) {
							masterDtl.SS_CREATED_ON = dtl.get("SS_CREATED_ON") != null
									? ParserUtils.getString(dtl, "SS_CREATED_ON")
									: null;
						}
						if (dtl.containsKey("SS_CREATOR")) {
							masterDtl.SS_CREATOR = dtl.get("SS_CREATOR") != null
									? ParserUtils.getLong(dtl, "SS_CREATOR")
									: null;
						}
						if (dtl.containsKey("SS_IS_DELETED")) {
							masterDtl.SS_IS_DELETED = dtl.get("SS_IS_DELETED") != null
									? ParserUtils.getLong(dtl, "SS_IS_DELETED")
									: null;
						}
						if (dtl.containsKey("SS_IS_UPLOADED")) {
							masterDtl.SS_IS_UPLOADED = dtl.get("SS_IS_UPLOADED") != null
									? ParserUtils.getLong(dtl, "SS_IS_UPLOADED")
									: null;
						}
						if (dtl.containsKey("SS_MODIFIED_ON")) {
							masterDtl.SS_MODIFIED_ON = dtl.get("SS_MODIFIED_ON") != null
									? ParserUtils.getString(dtl, "SS_MODIFIED_ON")
									: null;
						}
						if (dtl.containsKey("SS_MODIFIER")) {
							masterDtl.SS_MODIFIER = dtl.get("SS_MODIFIER") != null
									? ParserUtils.getLong(dtl, "SS_MODIFIER")
									: null;
						}
						if (dtl.containsKey("SS_OG_NO")) {
							masterDtl.SS_OG_NO = dtl.get("SS_OG_NO") != null ? ParserUtils.getLong(dtl, "SS_OG_NO")
									: null;
						}
						if (dtl.containsKey("SS_UPLOADED_ON")) {
							masterDtl.SS_UPLOADED_ON = dtl.get("SS_UPLOADED_ON") != null
									? ParserUtils.getString(dtl, "SS_UPLOADED_ON")
									: null;
						}
						if (dtl.containsKey("SUBPROCESS_NO")) {
							masterDtl.SUBPROCESS_NO = dtl.get("SUBPROCESS_NO") != null
									? ParserUtils.getLong(dtl, "SUBPROCESS_NO")
									: null;
						}
						if (dtl.containsKey("SUPPLIER_NO")) {
							masterDtl.SUPPLIER_NO = dtl.get("SUPPLIER_NO") != null
									? ParserUtils.getLong(dtl, "SUPPLIER_NO")
									: null;
						}
						if (dtl.containsKey("TAX_PCT")) {
							masterDtl.TAX_PCT = dtl.get("TAX_PCT") != null ? ParserUtils.getLong(dtl, "TAX_PCT") : null;
						}
						if (dtl.containsKey("TEMP_UNIT_RATE")) {
							masterDtl.TEMP_UNIT_RATE = dtl.get("TEMP_UNIT_RATE") != null
									? ParserUtils.getDouble(dtl, "TEMP_UNIT_RATE")
									: null;
						}
						if (dtl.containsKey("TRACK_NO")) {
							masterDtl.TRACK_NO = dtl.get("TRACK_NO") != null ? ParserUtils.getLong(dtl, "TRACK_NO")
									: null;
						}
						if (dtl.containsKey("TRND_NO")) {
							masterDtl.TRND_NO = dtl.get("TRND_NO") != null ? ParserUtils.getLong(dtl, "TRND_NO") : null;
						}
						if (dtl.containsKey("TRN_NO")) {
							masterDtl.TRN_NO = dtl.get("TRN_NO") != null ? ParserUtils.getLong(dtl, "ITEM_NAME_DISPLAY")
									: null;
						}
						if (dtl.containsKey("TRN_POST")) {
							masterDtl.TRN_POST = dtl.get("TRN_POST") != null ? ParserUtils.getLong(dtl, "TRN_POST")
									: null;
						}
						if (dtl.containsKey("UNIT_CONVERSION")) {
							masterDtl.UNIT_CONVERSION = dtl.get("UNIT_CONVERSION") != null
									? ParserUtils.getDouble(dtl, "UNIT_CONVERSION")
									: null;
						}
						if (dtl.containsKey("UNIT_PRICE")) {
							masterDtl.UNIT_PRICE = dtl.get("UNIT_PRICE") != null
									? ParserUtils.getDouble(dtl, "UNIT_PRICE")
									: null;
						}
						if (dtl.containsKey("UOM_NO")) {
							masterDtl.UOM_NO = dtl.get("UOM_NO") != null ? ParserUtils.getLong(dtl, "UOM_NO") : null;
						}
						if (dtl.containsKey("USEDPLACE_NO")) {
							masterDtl.USEDPLACE_NO = dtl.get("USEDPLACE_NO") != null
									? ParserUtils.getLong(dtl, "USEDPLACE_NO")
									: null;
						}
						if (dtl.containsKey("VAT_PCT")) {
							masterDtl.VAT_PCT = dtl.get("VAT_PCT") != null ? ParserUtils.getLong(dtl, "VAT_PCT") : null;
						}
						if (dtl.containsKey("WIDTH")) {
							masterDtl.WIDTH = dtl.get("WIDTH") != null ? ParserUtils.getDouble(dtl, "WIDTH") : null;
						}
						if (dtl.containsKey("WODTL_NO")) {
							masterDtl.WODTL_NO = dtl.get("WODTL_NO") != null ? ParserUtils.getLong(dtl, "WODTL_NO")
									: null;
						}
						if (dtl.containsKey("QC_STATUS")) {
							masterDtl.QC_STATUS = dtl.get("QC_STATUS") != null ? ParserUtils.getString(dtl, "QC_STATUS")
									: null;
						}
						if (dtl.containsKey("QC_REMARKS")) {
							masterDtl.QC_REMARKS = dtl.get("QC_REMARKS") != null
									? ParserUtils.getString(dtl, "QC_REMARKS")
									: null;
						}
						if (dtl.containsKey("TRN_DATE")) {
							masterDtl.TRN_DATE = dtl.get("TRN_DATE") != null ? ParserUtils.getDate(dtl, "TRN_DATE")
									: null;
						}
						if (dtl.containsKey("USER_GROUP_NAME")) {
							masterDtl.USER_GROUP_NAME = dtl.get("USER_GROUP_NAME") != null
									? ParserUtils.getString(dtl, "USER_GROUP_NAME")
									: null;
						}
						if (dtl.containsKey("ITEM_NAME")) {
							masterDtl.ITEM_NAME = dtl.get("ITEM_NAME") != null ? ParserUtils.getString(dtl, "ITEM_NAME")
									: null;
						}

						if (dtl.containsKey("EXPIREABLE")) {
							masterDtl.EXPIREABLE = dtl.get("EXPIREABLE") != null
									? ParserUtils.getString(dtl, "EXPIREABLE")
									: null;
						}

						if (dtl.containsKey("DML_TYPE")) {
							masterDtl.DML_TYPE = dtl.get("DML_TYPE") != null ? ParserUtils.getString(dtl, "DML_TYPE")
									: null;
						}

						if (dtl.containsKey("BATCH_ISSUE_TYPE")) {
							masterDtl.BATCH_ISSUE_TYPE = dtl.get("BATCH_ISSUE_TYPE") != null
									? ParserUtils.getString(dtl, "BATCH_ISSUE_TYPE")
									: null;
						}

						if (dtl.containsKey("OUT_MESSEGE")) {
							masterDtl.OUT_MESSEGE = dtl.get("OUT_MESSEGE") != null
									? ParserUtils.getString(dtl, "OUT_MESSEGE")
									: null;
						}

						if (dtl.containsKey("MESSEGE")) {
							masterDtl.MESSEGE = dtl.get("MESSEGE") != null ? ParserUtils.getString(dtl, "MESSEGE")
									: null;
						}

						if (dtl.containsKey("BATCH")) {
							masterDtl.BATCH = dtl.get("BATCH") != null ? ParserUtils.getString(dtl, "BATCH") : null;
						}

						if (dtl.containsKey("ITEM_ID")) {
							masterDtl.ITEM_ID = dtl.get("ITEM_ID") != null ? ParserUtils.getString(dtl, "ITEM_ID")
									: null;
						}

						if (dtl.containsKey("ITEM_DESC")) {
							masterDtl.ITEM_DESC = dtl.get("ITEM_DESC") != null ? ParserUtils.getString(dtl, "ITEM_DESC")
									: null;
						}

						if (dtl.containsKey("BRAND")) {
							masterDtl.BRAND = dtl.get("BRAND") != null ? ParserUtils.getString(dtl, "BRAND") : null;
						}

						if (dtl.containsKey("MODEL_INFO")) {
							masterDtl.MODEL_INFO = dtl.get("MODEL_INFO") != null
									? ParserUtils.getString(dtl, "MODEL_INFO")
									: null;
						}

						if (dtl.containsKey("ORIGIN")) {
							masterDtl.ORIGIN = dtl.get("ORIGIN") != null ? ParserUtils.getString(dtl, "ORIGIN") : null;
						}

						if (dtl.containsKey("MANUFACTURER_NAME")) {
							masterDtl.MANUFACTURER_NAME = dtl.get("MANUFACTURER_NAME") != null
									? ParserUtils.getString(dtl, "MANUFACTURER_NAME")
									: null;
						}

						if (dtl.containsKey("UOM")) {
							masterDtl.UOM = dtl.get("UOM") != null ? ParserUtils.getString(dtl, "UOM") : null;
						}

						if (dtl.containsKey("UOC")) {
							masterDtl.UOC = dtl.get("UOC") != null ? ParserUtils.getString(dtl, "UOC") : null;
						}

						if (dtl.containsKey("SOURCE_TYPE")) {
							masterDtl.SOURCE_TYPE = dtl.get("SOURCE_TYPE") != null
									? ParserUtils.getString(dtl, "SOURCE_TYPE")
									: null;
						}

						if (dtl.containsKey("STOCK_LIMIT_COLOR")) {
							masterDtl.STOCK_LIMIT_COLOR = dtl.get("STOCK_LIMIT_COLOR") != null
									? ParserUtils.getString(dtl, "STOCK_LIMIT_COLOR")
									: null;
						}

						if (dtl.containsKey("COLOR")) {
							masterDtl.COLOR = dtl.get("COLOR") != null ? ParserUtils.getString(dtl, "COLOR") : null;
						}

						if (dtl.containsKey("PACKING_SHORT")) {
							masterDtl.PACKING_SHORT = dtl.get("PACKING_SHORT") != null
									? ParserUtils.getString(dtl, "PACKING_SHORT")
									: null;
						}

						if (dtl.containsKey("UOM_SHORT")) {
							masterDtl.UOM_SHORT = dtl.get("UOM_SHORT") != null ? ParserUtils.getString(dtl, "UOM_SHORT")
									: null;
						}

						if (dtl.containsKey("BATCH_NO")) {
							masterDtl.BATCH_NO = dtl.get("BATCH_NO") != null ? ParserUtils.getString(dtl, "BATCH_NO")
									: null;
						}

						if (dtl.containsKey("SERIAL_TO")) {
							masterDtl.SERIAL_TO = dtl.get("SERIAL_TO") != null ? ParserUtils.getString(dtl, "SERIAL_TO")
									: null;
						}

						if (dtl.containsKey("REGISTRATION_NO")) {
							masterDtl.REGISTRATION_NO = dtl.get("REGISTRATION_NO") != null
									? ParserUtils.getString(dtl, "REGISTRATION_NO")
									: null;
						}

						if (dtl.containsKey("DISCOUNT_ITEM")) {
							masterDtl.DISCOUNT_ITEM = dtl.get("DISCOUNT_ITEM") != null
									? ParserUtils.getLong(dtl, "DISCOUNT_ITEM")
									: null;
						}

						if (dtl.containsKey("DISCOUNT_INVOICE")) {
							masterDtl.DISCOUNT_INVOICE = dtl.get("DISCOUNT_INVOICE") != null
									? ParserUtils.getLong(dtl, "DISCOUNT_INVOICE")
									: null;
						}

						if (dtl.containsKey("ROUND_DIFF")) {
							masterDtl.ROUND_DIFF = dtl.get("ROUND_DIFF") != null
									? ParserUtils.getLong(dtl, "ROUND_DIFF")
									: null;
						}

						if (dtl.containsKey("P_NO")) {
							masterDtl.P_NO = dtl.get("P_NO") != null ? ParserUtils.getLong(dtl, "P_NO") : null;
						}

						if (dtl.containsKey("CURR_BU")) {
							masterDtl.CURR_BU = dtl.get("CURR_BU") != null ? ParserUtils.getLong(dtl, "CURR_BU") : null;
						}

						if (dtl.containsKey("SRL_FLAG")) {
							masterDtl.SRL_FLAG = dtl.get("SRL_FLAG") != null ? ParserUtils.getLong(dtl, "SRL_FLAG")
									: null;
						}

						if (dtl.containsKey("ORIG_SQL_STATE")) {
							masterDtl.ORIG_SQL_STATE = dtl.get("ORIG_SQL_STATE") != null
									? ParserUtils.getLong(dtl, "ORIG_SQL_STATE")
									: null;
						}

						if (dtl.containsKey("FLAG")) {
							masterDtl.FLAG = dtl.get("FLAG") != null ? ParserUtils.getLong(dtl, "FLAG") : null;
						}

						if (dtl.containsKey("OBI_DELETE_FLAG")) {
							masterDtl.OBI_DELETE_FLAG = dtl.get("OBI_DELETE_FLAG") != null
									? ParserUtils.getLong(dtl, "OBI_DELETE_FLAG")
									: null;
						}

						if (dtl.containsKey("PP_FLAG")) {
							masterDtl.PP_FLAG = dtl.get("PP_FLAG") != null ? ParserUtils.getLong(dtl, "PP_FLAG") : null;
						}

						if (dtl.containsKey("COST_NO")) {
							masterDtl.COST_NO = dtl.get("COST_NO") != null ? ParserUtils.getLong(dtl, "COST_NO") : null;
						}

						if (dtl.containsKey("START_NO")) {
							masterDtl.START_NO = dtl.get("START_NO") != null ? ParserUtils.getLong(dtl, "START_NO")
									: null;
						}

						if (dtl.containsKey("END_NO")) {
							masterDtl.END_NO = dtl.get("END_NO") != null ? ParserUtils.getLong(dtl, "END_NO") : null;
						}

						if (dtl.containsKey("ITEMSRL_NO")) {
							masterDtl.ITEMSRL_NO = dtl.get("ITEMSRL_NO") != null
									? ParserUtils.getLong(dtl, "ITEMSRL_NO")
									: null;
						}

						if (dtl.containsKey("SL_NO")) {
							masterDtl.SL_NO = dtl.get("SL_NO") != null ? ParserUtils.getLong(dtl, "SL_NO") : null;
						}

						if (dtl.containsKey("ISU_ITEMSRL_NO")) {
							masterDtl.ISU_ITEMSRL_NO = dtl.get("ISU_ITEMSRL_NO") != null
									? ParserUtils.getLong(dtl, "ISU_ITEMSRL_NO")
									: null;
						}

						if (dtl.containsKey("REF_TRN_NO")) {
							masterDtl.REF_TRN_NO = dtl.get("REF_TRN_NO") != null
									? ParserUtils.getLong(dtl, "REF_TRN_NO")
									: null;
						}

						if (dtl.containsKey("POST_TRN_NO")) {
							masterDtl.POST_TRN_NO = dtl.get("POST_TRN_NO") != null
									? ParserUtils.getLong(dtl, "POST_TRN_NO")
									: null;
						}

						if (dtl.containsKey("TRN_BU")) {
							masterDtl.TRN_BU = dtl.get("TRN_BU") != null ? ParserUtils.getLong(dtl, "TRN_BU") : null;
						}

						if (dtl.containsKey("TRNDTL_NO")) {
							masterDtl.TRNDTL_NO = dtl.get("TRNDTL_NO") != null ? ParserUtils.getLong(dtl, "TRNDTL_NO")
									: null;
						}

						if (dtl.containsKey("PACK_COUNT")) {
							masterDtl.PACK_COUNT = dtl.get("PACK_COUNT") != null
									? ParserUtils.getLong(dtl, "PACK_COUNT")
									: null;
						}

						if (dtl.containsKey("V_SRL_NO")) {
							masterDtl.V_SRL_NO = dtl.get("V_SRL_NO") != null ? ParserUtils.getLong(dtl, "V_SRL_NO")
									: null;
						}

						if (dtl.containsKey("TRNTYPE_NO")) {
							masterDtl.TRNTYPE_NO = dtl.get("TRNTYPE_NO") != null
									? ParserUtils.getLong(dtl, "TRNTYPE_NO")
									: null;
						}

						if (dtl.containsKey("REQ_NO")) {
							masterDtl.REQ_NO = dtl.get("REQ_NO") != null ? ParserUtils.getLong(dtl, "REQ_NO") : null;
						}

						if (dtl.containsKey("TEMP_REF_NO")) {
							masterDtl.TEMP_REF_NO = dtl.get("TEMP_REF_NO") != null
									? ParserUtils.getLong(dtl, "TEMP_REF_NO")
									: null;
						}

						if (dtl.containsKey("PROGRAM_NO")) {
							masterDtl.PROGRAM_NO = dtl.get("PROGRAM_NO") != null
									? ParserUtils.getLong(dtl, "PROGRAM_NO")
									: null;
						}

						if (dtl.containsKey("NEW_TRN_NO")) {
							masterDtl.NEW_TRN_NO = dtl.get("NEW_TRN_NO") != null
									? ParserUtils.getLong(dtl, "NEW_TRN_NO")
									: null;
						}

						if (dtl.containsKey("PER_UNIT_LCM_FORMULA")) {
							masterDtl.PER_UNIT_LCM_FORMULA = dtl.get("PER_UNIT_LCM_FORMULA") != null
									? ParserUtils.getDouble(dtl, "PER_UNIT_LCM_FORMULA")
									: null;
						}

						if (dtl.containsKey("OUT_ITEM_NO")) {
							masterDtl.OUT_ITEM_NO = dtl.get("OUT_ITEM_NO") != null
									? ParserUtils.getLong(dtl, "OUT_ITEM_NO")
									: null;
						}

						if (dtl.containsKey("SERIAL_NO")) {
							masterDtl.SERIAL_NO = dtl.get("SERIAL_NO") != null ? ParserUtils.getLong(dtl, "SERIAL_NO")
									: null;
						}

						if (dtl.containsKey("CTRL_ISU_QTY")) {
							masterDtl.CTRL_ISU_QTY = dtl.get("CTRL_ISU_QTY") != null
									? ParserUtils.getLong(dtl, "CTRL_ISU_QTY")
									: null;
						}

						if (dtl.containsKey("MRR_QTY")) {
							masterDtl.MRR_QTY = dtl.get("MRR_QTY") != null ? ParserUtils.getLong(dtl, "MRR_QTY") : null;
						}

						if (dtl.containsKey("GROUP_STOCK_QTY")) {
							masterDtl.GROUP_STOCK_QTY = dtl.get("GROUP_STOCK_QTY") != null
									? ParserUtils.getLong(dtl, "GROUP_STOCK_QTY")
									: null;
						}

						if (dtl.containsKey("REQ_APPROVED_QTY")) {
							masterDtl.REQ_APPROVED_QTY = dtl.get("REQ_APPROVED_QTY") != null
									? ParserUtils.getDouble(dtl, "REQ_APPROVED_QTY")
									: null;
						}

						if (dtl.containsKey("PENDING_QTY")) {
							masterDtl.PENDING_QTY = dtl.get("PENDING_QTY") != null
									? ParserUtils.getDouble(dtl, "PENDING_QTY")
									: null;
						}

						if (dtl.containsKey("I_QTY")) {
							masterDtl.I_QTY = dtl.get("I_QTY") != null ? ParserUtils.getDouble(dtl, "I_QTY") : null;
						}

						if (dtl.containsKey("PER_PACK_UNIT")) {
							masterDtl.PER_PACK_UNIT = dtl.get("PER_PACK_UNIT") != null
									? ParserUtils.getDouble(dtl, "PER_PACK_UNIT")
									: null;
						}

						if (dtl.containsKey("STOCK_QTY")) {
							masterDtl.STOCK_QTY = dtl.get("STOCK_QTY") != null ? ParserUtils.getDouble(dtl, "STOCK_QTY")
									: null;
						}

						if (dtl.containsKey("SOURCE_REQUIRED")) {
							masterDtl.SOURCE_REQUIRED = dtl.get("SOURCE_REQUIRED") != null
									? ParserUtils.getDouble(dtl, "SOURCE_REQUIRED")
									: null;
						}

						if (dtl.containsKey("INITIAL_PRICE")) {
							masterDtl.INITIAL_PRICE = dtl.get("INITIAL_PRICE") != null
									? ParserUtils.getDouble(dtl, "INITIAL_PRICE")
									: null;
						}

						if (dtl.containsKey("DISCOUNT_TOTAL")) {
							masterDtl.DISCOUNT_TOTAL = dtl.get("DISCOUNT_TOTAL") != null
									? ParserUtils.getDouble(dtl, "DISCOUNT_TOTAL")
									: null;
						}

						if (dtl.containsKey("GRAND_TOTAL")) {
							masterDtl.GRAND_TOTAL = dtl.get("GRAND_TOTAL") != null
									? ParserUtils.getDouble(dtl, "GRAND_TOTAL")
									: null;
						}

						if (dtl.containsKey("SALES_TOTAL")) {
							masterDtl.SALES_TOTAL = dtl.get("SALES_TOTAL") != null
									? ParserUtils.getDouble(dtl, "SALES_TOTAL")
									: null;
						}

						if (dtl.containsKey("QTY")) {
							masterDtl.QTY = dtl.get("QTY") != null ? ParserUtils.getDouble(dtl, "QTY") : null;
						}

						if (dtl.containsKey("BASE_RELATION")) {
							masterDtl.BASE_RELATION = dtl.get("BASE_RELATION") != null
									? ParserUtils.getDouble(dtl, "BASE_RELATION")
									: null;
						}

						if (dtl.containsKey("STOCK_LIMIT")) {
							masterDtl.STOCK_LIMIT = dtl.get("STOCK_LIMIT") != null
									? ParserUtils.getDouble(dtl, "STOCK_LIMIT")
									: null;
						}

						if (dtl.containsKey("REQ_LIMIT")) {
							masterDtl.REQ_LIMIT = dtl.get("REQ_LIMIT") != null ? ParserUtils.getDouble(dtl, "REQ_LIMIT")
									: null;
						}

						if (dtl.containsKey("ACT_UNIT_PRICE_FORMULA")) {
							masterDtl.ACT_UNIT_PRICE_FORMULA = dtl.get("ACT_UNIT_PRICE_FORMULA") != null
									? ParserUtils.getDouble(dtl, "ACT_UNIT_PRICE_FORMULA")
									: null;
						}

						if (dtl.containsKey("TOTAL_TAKA")) {
							masterDtl.TOTAL_TAKA = dtl.get("TOTAL_TAKA") != null
									? ParserUtils.getDouble(dtl, "TOTAL_TAKA")
									: null;
						}

						if (dtl.containsKey("TOTAL")) {
							masterDtl.TOTAL = dtl.get("TOTAL") != null ? ParserUtils.getDouble(dtl, "TOTAL") : null;
						}

						if (dtl.containsKey("REF_ISU_QTY")) {
							masterDtl.REF_ISU_QTY = dtl.get("REF_ISU_QTY") != null
									? ParserUtils.getDouble(dtl, "REF_ISU_QTY")
									: null;
						}

						if (dtl.containsKey("VALUE")) {
							masterDtl.VALUE = dtl.get("VALUE") != null ? ParserUtils.getDouble(dtl, "VALUE") : null;
						}

						if (dtl.containsKey("TOTAL_IN_TK")) {
							masterDtl.TOTAL_IN_TK = dtl.get("TOTAL_IN_TK") != null
									? ParserUtils.getDouble(dtl, "TOTAL_IN_TK")
									: null;
						}

						if (dtl.containsKey("ORDER_QTY")) {
							masterDtl.ORDER_QTY = dtl.get("ORDER_QTY") != null ? ParserUtils.getDouble(dtl, "ORDER_QTY")
									: null;
						}

						if (dtl.containsKey("WO_QTY_PENDING")) {
							masterDtl.WO_QTY_PENDING = dtl.get("WO_QTY_PENDING") != null
									? ParserUtils.getDouble(dtl, "WO_QTY_PENDING")
									: null;
						}

						if (dtl.containsKey("BATCH_QTY")) {
							masterDtl.BATCH_QTY = dtl.get("BATCH_QTY") != null ? ParserUtils.getDouble(dtl, "BATCH_QTY")
									: null;
						}

						if (dtl.containsKey("SOURCE_STOCK_QTY")) {
							masterDtl.SOURCE_STOCK_QTY = dtl.get("SOURCE_STOCK_QTY") != null
									? ParserUtils.getDouble(dtl, "SOURCE_STOCK_QTY")
									: null;
						}

						if (dtl.containsKey("QC_STATUS")) {
							masterDtl.QC_STATUS = dtl.get("QC_STATUS") != null ? ParserUtils.getString(dtl, "QC_STATUS")
									: null;
						}
					}
				} else {
					masterDtl = mapper.convertValue(dtl, InTrndtl.class);
				}

				master.DTL_LIST.add(masterDtl);
			}

		}

		if (params.containsKey("DTL_LIST_ITEM_SRL")) {

			master.DTL_LIST_ITEM_SRL = new ArrayList<>();
			ObjectMapper mapper = new ObjectMapper();
			mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

			for (Map<String, Object> dtl_srl : dtl_list_item_srl) {

				InItemsrl itemSrl = null;
				if (ParserUtils.getLong(dtl_srl, "ITEMSRL_NO") != null
						&& ParserUtils.getLong(dtl_srl, "SQL_STATE") == 2) {
					Optional<InItemsrl> dtlSrlOpt = dtlItemsrlRepo.findById(ParserUtils.getLong(dtl_srl, "ITEMSRL_NO"));
					if (dtlSrlOpt.isPresent()) {
						itemSrl = dtlSrlOpt.get();
					}

					if (dtl_srl.containsKey("ADJ_BATCH_DEC_RATE")) {
						itemSrl.ADJ_BATCH_DEC_RATE = dtl_srl.get("ADJ_BATCH_DEC_RATE") != null
								? ParserUtils.getDouble(dtl_srl, "ADJ_BATCH_DEC_RATE")
								: null;
					}
					if (dtl_srl.containsKey("ADJ_BATCH_INC_RATE")) {
						itemSrl.ADJ_BATCH_INC_RATE = dtl_srl.get("ADJ_BATCH_INC_RATE") != null
								? ParserUtils.getDouble(dtl_srl, "ADJ_BATCH_INC_RATE")
								: null;
					}
					if (dtl_srl.containsKey("BATCHGROUP_NO")) {
						itemSrl.BATCHGROUP_NO = dtl_srl.get("BATCHGROUP_NO") != null
								? ParserUtils.getLong(dtl_srl, "BATCHGROUP_NO")
								: null;
					}
					if (dtl_srl.containsKey("BATCH_EXPIRY_DATE")) {
						itemSrl.BATCH_EXPIRY_DATE = dtl_srl.get("BATCH_EXPIRY_DATE") != null
								? ParserUtils.getDate(dtl_srl, "BATCH_EXPIRY_DATE")
								: null;
					}
					if (dtl_srl.containsKey("BATCH_NO")) {
						itemSrl.BATCH_NO = dtl_srl.get("BATCH_NO") != null ? ParserUtils.getString(dtl_srl, "BATCH_NO")
								: null;
					}
					if (dtl_srl.containsKey("BATCH_QTY")) {
						itemSrl.BATCH_QTY = dtl_srl.get("BATCH_QTY") != null
								? ParserUtils.getDouble(dtl_srl, "BATCH_QTY")
								: null;
					}
					if (dtl_srl.containsKey("BATCH_RCV_DATE")) {
						itemSrl.BATCH_RCV_DATE = dtl_srl.get("BATCH_RCV_DATE") != null
								? ParserUtils.getDate(dtl_srl, "BATCH_RCV_DATE")
								: null;
					}
					if (dtl_srl.containsKey("BOX_NO")) {
						itemSrl.BOX_NO = dtl_srl.get("BOX_NO") != null ? ParserUtils.getString(dtl_srl, "BOX_NO")
								: null;
					}
					if (dtl_srl.containsKey("BRAND")) {
						itemSrl.BRAND = dtl_srl.get("BRAND") != null ? ParserUtils.getString(dtl_srl, "BRAND") : null;
					}
					if (dtl_srl.containsKey("CATEGORY")) {
						itemSrl.CATEGORY = dtl_srl.get("CATEGORY") != null ? ParserUtils.getString(dtl_srl, "CATEGORY")
								: null;
					}
					if (dtl_srl.containsKey("COL1")) {
						itemSrl.COL1 = dtl_srl.get("COL1") != null ? ParserUtils.getString(dtl_srl, "COL1") : null;
					}
					if (dtl_srl.containsKey("COL10")) {
						itemSrl.COL10 = dtl_srl.get("COL10") != null ? ParserUtils.getString(dtl_srl, "COL10") : null;
					}
					if (dtl_srl.containsKey("COL2")) {
						itemSrl.COL2 = dtl_srl.get("COL2") != null ? ParserUtils.getString(dtl_srl, "COL2") : null;
					}
					if (dtl_srl.containsKey("COL3")) {
						itemSrl.COL3 = dtl_srl.get("COL3") != null ? ParserUtils.getString(dtl_srl, "COL3") : null;
					}
					if (dtl_srl.containsKey("COL4")) {
						itemSrl.COL4 = dtl_srl.get("COL4") != null ? ParserUtils.getString(dtl_srl, "COL4") : null;
					}
					if (dtl_srl.containsKey("COL5")) {
						itemSrl.COL5 = dtl_srl.get("COL5") != null ? ParserUtils.getString(dtl_srl, "COL5") : null;
					}
					if (dtl_srl.containsKey("COL6")) {
						itemSrl.COL6 = dtl_srl.get("COL6") != null ? ParserUtils.getString(dtl_srl, "COL6") : null;
					}
					if (dtl_srl.containsKey("COL7")) {
						itemSrl.COL7 = dtl_srl.get("COL7") != null ? ParserUtils.getString(dtl_srl, "COL7") : null;
					}
					if (dtl_srl.containsKey("COL8")) {
						itemSrl.COL8 = dtl_srl.get("COL8") != null ? ParserUtils.getString(dtl_srl, "COL8") : null;
					}
					if (dtl_srl.containsKey("COL9")) {
						itemSrl.COL9 = dtl_srl.get("COL9") != null ? ParserUtils.getString(dtl_srl, "COL9") : null;
					}
					if (dtl_srl.containsKey("COMPANY_NO")) {
						itemSrl.COMPANY_NO = dtl_srl.get("COMPANY_NO") != null
								? ParserUtils.getLong(dtl_srl, "COMPANY_NO")
								: null;
					}
					if (dtl_srl.containsKey("CURR_BU")) {
						itemSrl.CURR_BU = dtl_srl.get("CURR_BU") != null ? ParserUtils.getLong(dtl_srl, "CURR_BU")
								: null;
					}
					if (dtl_srl.containsKey("FALL_POINT")) {
						itemSrl.FALL_POINT = dtl_srl.get("FALL_POINT") != null
								? ParserUtils.getString(dtl_srl, "FALL_POINT")
								: null;
					}
					if (dtl_srl.containsKey("GSM")) {
						itemSrl.GSM = dtl_srl.get("GSM") != null ? ParserUtils.getLong(dtl_srl, "GSM") : null;
					}
					if (dtl_srl.containsKey("GSM_AFTER_WASH")) {
						itemSrl.GSM_AFTER_WASH = dtl_srl.get("GSM_AFTER_WASH") != null
								? ParserUtils.getLong(dtl_srl, "GSM_AFTER_WASH")
								: null;
					}
					if (dtl_srl.containsKey("ITEMSRL_NO")) {
						itemSrl.ITEMSRL_NO = dtl_srl.get("ITEMSRL_NO") != null
								? ParserUtils.getLong(dtl_srl, "ITEMSRL_NO")
								: null;
					}
					if (dtl_srl.containsKey("ITEM_NO")) {
						itemSrl.ITEM_NO = dtl_srl.get("ITEM_NO") != null ? ParserUtils.getLong(dtl_srl, "ITEM_NO")
								: null;
					}
					if (dtl_srl.containsKey("LC_NO")) {
						itemSrl.LC_NO = dtl_srl.get("LC_NO") != null ? ParserUtils.getString(dtl_srl, "LC_NO") : null;
					}
					if (dtl_srl.containsKey("LOCATION_DESCRIPTION")) {
						itemSrl.LOCATION_DESCRIPTION = dtl_srl.get("LOCATION_DESCRIPTION") != null
								? ParserUtils.getString(dtl_srl, "LOCATION_DESCRIPTION")
								: null;
					}
					if (dtl_srl.containsKey("LOCATION_NO")) {
						itemSrl.LOCATION_NO = dtl_srl.get("LOCATION_NO") != null
								? ParserUtils.getLong(dtl_srl, "LOCATION_NO")
								: null;
					}
					if (dtl_srl.containsKey("MFG_DATE")) {
						itemSrl.MFG_DATE = dtl_srl.get("MFG_DATE") != null ? ParserUtils.getDate(dtl_srl, "MFG_DATE")
								: null;
					}
					if (dtl_srl.containsKey("NOTE")) {
						itemSrl.NOTE = dtl_srl.get("NOTE") != null ? ParserUtils.getString(dtl_srl, "NOTE") : null;
					}
					if (dtl_srl.containsKey("PACK_QTY_MANUAL")) {
						itemSrl.PACK_QTY_MANUAL = dtl_srl.get("PACK_QTY_MANUAL") != null
								? ParserUtils.getLong(dtl_srl, "PACK_QTY_MANUAL")
								: null;
					}
					if (dtl_srl.containsKey("PACK_UNIT_MANUAL")) {
						itemSrl.PACK_UNIT_MANUAL = dtl_srl.get("PACK_UNIT_MANUAL") != null
								? ParserUtils.getLong(dtl_srl, "PACK_UNIT_MANUAL")
								: null;
					}
					if (dtl_srl.containsKey("PATTERN")) {
						itemSrl.PATTERN = dtl_srl.get("PATTERN") != null ? ParserUtils.getLong(dtl_srl, "PATTERN")
								: null;
					}
					if (dtl_srl.containsKey("PHONE_NO")) {
						itemSrl.PHONE_NO = dtl_srl.get("PHONE_NO") != null ? ParserUtils.getString(dtl_srl, "PHONE_NO")
								: null;
					}
					if (dtl_srl.containsKey("PHYREASON_NO")) {
						itemSrl.PHYREASON_NO = dtl_srl.get("PHYREASON_NO") != null
								? ParserUtils.getLong(dtl_srl, "PHYREASON_NO")
								: null;
					}
					if (dtl_srl.containsKey("PHY_ADJUSTED_RATE")) {
						itemSrl.PHY_ADJUSTED_RATE = dtl_srl.get("PHY_ADJUSTED_RATE") != null
								? ParserUtils.getDouble(dtl_srl, "PHY_ADJUSTED_RATE")
								: null;
					}
					if (dtl_srl.containsKey("PHY_BATCH_QTY")) {
						itemSrl.PHY_BATCH_QTY = dtl_srl.get("PHY_BATCH_QTY") != null
								? ParserUtils.getDouble(dtl_srl, "PHY_BATCH_QTY")
								: null;
					}
					if (dtl_srl.containsKey("PKG_COUNT")) {
						itemSrl.PKG_COUNT = dtl_srl.get("PKG_COUNT") != null ? ParserUtils.getLong(dtl_srl, "PKG_COUNT")
								: null;
					}
					if (dtl_srl.containsKey("PROD_NO")) {
						itemSrl.PROD_NO = dtl_srl.get("PROD_NO") != null ? ParserUtils.getLong(dtl_srl, "PROD_NO")
								: null;
					}
					if (dtl_srl.containsKey("PROGRAM_NO")) {
						itemSrl.PROGRAM_NO = dtl_srl.get("PROGRAM_NO") != null
								? ParserUtils.getLong(dtl_srl, "PROGRAM_NO")
								: null;
					}
					if (dtl_srl.containsKey("P_SHADE")) {
						itemSrl.P_SHADE = dtl_srl.get("P_SHADE") != null ? ParserUtils.getString(dtl_srl, "P_SHADE")
								: null;
					}
					if (dtl_srl.containsKey("REF_ITEMSRL_NO")) {
						itemSrl.REF_ITEMSRL_NO = dtl_srl.get("REF_ITEMSRL_NO") != null
								? ParserUtils.getLong(dtl_srl, "REF_ITEMSRL_NO")
								: null;
					}
					if (dtl_srl.containsKey("REF_PATTERN")) {
						itemSrl.REF_PATTERN = dtl_srl.get("REF_PATTERN") != null
								? ParserUtils.getLong(dtl_srl, "REF_PATTERN")
								: null;
					}
					if (dtl_srl.containsKey("REF_ROLL_NO")) {
						itemSrl.REF_ROLL_NO = dtl_srl.get("REF_ROLL_NO") != null
								? ParserUtils.getString(dtl_srl, "REF_ROLL_NO")
								: null;
					}
					if (dtl_srl.containsKey("REF_SHADE")) {
						itemSrl.REF_SHADE = dtl_srl.get("REF_SHADE") != null
								? ParserUtils.getString(dtl_srl, "REF_SHADE")
								: null;
					}
					if (dtl_srl.containsKey("REF_SHRINKAGE")) {
						itemSrl.REF_SHRINKAGE = dtl_srl.get("REF_SHRINKAGE") != null
								? ParserUtils.getString(dtl_srl, "REF_SHRINKAGE")
								: null;
					}
					if (dtl_srl.containsKey("REF_WIDTH")) {
						itemSrl.REF_WIDTH = dtl_srl.get("REF_WIDTH") != null ? ParserUtils.getLong(dtl_srl, "REF_WIDTH")
								: null;
					}
					if (dtl_srl.containsKey("REQD_SRL_NO")) {
						itemSrl.REQD_SRL_NO = dtl_srl.get("REQD_SRL_NO") != null
								? ParserUtils.getLong(dtl_srl, "REQD_SRL_NO")
								: null;
					}
					if (dtl_srl.containsKey("ROLE")) {
						itemSrl.ROLE = dtl_srl.get("ROLE") != null ? ParserUtils.getString(dtl_srl, "ROLE") : null;
					}
					if (dtl_srl.containsKey("SERIAL_NO")) {
						itemSrl.SERIAL_NO = dtl_srl.get("SERIAL_NO") != null
								? ParserUtils.getString(dtl_srl, "SERIAL_NO")
								: null;
					}
					if (dtl_srl.containsKey("SERIAL_RANGE")) {
						itemSrl.SERIAL_RANGE = dtl_srl.get("SERIAL_RANGE") != null
								? ParserUtils.getString(dtl_srl, "SERIAL_RANGE")
								: null;
					}
					if (dtl_srl.containsKey("SERIAL_TO")) {
						itemSrl.SERIAL_TO = dtl_srl.get("SERIAL_TO") != null
								? ParserUtils.getString(dtl_srl, "SERIAL_TO")
								: null;
					}
					if (dtl_srl.containsKey("SERIES_NO")) {
						itemSrl.SERIES_NO = dtl_srl.get("SERIES_NO") != null ? ParserUtils.getLong(dtl_srl, "SERIES_NO")
								: null;
					}
					if (dtl_srl.containsKey("SHADE")) {
						itemSrl.SHADE = dtl_srl.get("SHADE") != null ? ParserUtils.getString(dtl_srl, "SHADE") : null;
					}
					if (dtl_srl.containsKey("SHRINKAGE")) {
						itemSrl.SHRINKAGE = dtl_srl.get("SHRINKAGE") != null
								? ParserUtils.getString(dtl_srl, "SHRINKAGE")
								: null;
					}
					if (dtl_srl.containsKey("SS_CREATED_ON")) {
						itemSrl.SS_CREATED_ON = dtl_srl.get("SS_CREATED_ON") != null
								? ParserUtils.getString(dtl_srl, "SS_CREATED_ON")
								: null;
					}
					if (dtl_srl.containsKey("SS_CREATOR")) {
						itemSrl.SS_CREATOR = dtl_srl.get("SS_CREATOR") != null
								? ParserUtils.getLong(dtl_srl, "SS_CREATOR")
								: null;
					}
					if (dtl_srl.containsKey("SS_IS_DELETED")) {
						itemSrl.SS_IS_DELETED = dtl_srl.get("SS_IS_DELETED") != null
								? ParserUtils.getLong(dtl_srl, "SS_IS_DELETED")
								: null;
					}
					if (dtl_srl.containsKey("SS_IS_UPLOADED")) {
						itemSrl.SS_IS_UPLOADED = dtl_srl.get("SS_IS_UPLOADED") != null
								? ParserUtils.getLong(dtl_srl, "SS_IS_UPLOADED")
								: null;
					}
					if (dtl_srl.containsKey("SS_MODIFIED_ON")) {
						itemSrl.SS_MODIFIED_ON = dtl_srl.get("SS_MODIFIED_ON") != null
								? ParserUtils.getString(dtl_srl, "SS_MODIFIED_ON")
								: null;
					}
					if (dtl_srl.containsKey("SS_MODIFIER")) {
						itemSrl.SS_MODIFIER = dtl_srl.get("SS_MODIFIER") != null
								? ParserUtils.getLong(dtl_srl, "SS_MODIFIER")
								: null;
					}
					if (dtl_srl.containsKey("SS_OG_NO")) {
						itemSrl.SS_OG_NO = dtl_srl.get("SS_OG_NO") != null ? ParserUtils.getLong(dtl_srl, "SS_OG_NO")
								: null;
					}
					if (dtl_srl.containsKey("SS_UPLOADED_ON")) {
						itemSrl.SS_UPLOADED_ON = dtl_srl.get("SS_UPLOADED_ON") != null
								? ParserUtils.getString(dtl_srl, "SS_UPLOADED_ON")
								: null;
					}
					if (dtl_srl.containsKey("SUPPLIER_BATCH_NO")) {
						itemSrl.SUPPLIER_BATCH_NO = dtl_srl.get("SUPPLIER_BATCH_NO") != null
								? ParserUtils.getString(dtl_srl, "SUPPLIER_BATCH_NO")
								: null;
					}
					if (dtl_srl.containsKey("SUPPLIER_ROLL_NO")) {
						itemSrl.SUPPLIER_ROLL_NO = dtl_srl.get("SUPPLIER_ROLL_NO") != null
								? ParserUtils.getString(dtl_srl, "SUPPLIER_ROLL_NO")
								: null;
					}
					if (dtl_srl.containsKey("TO_LOCATION_DESCRIPTION")) {
						itemSrl.TO_LOCATION_DESCRIPTION = dtl_srl.get("TO_LOCATION_DESCRIPTION") != null
								? ParserUtils.getString(dtl_srl, "TO_LOCATION_DESCRIPTION")
								: null;
					}
					if (dtl_srl.containsKey("TO_LOCATION_NO")) {
						itemSrl.TO_LOCATION_NO = dtl_srl.get("TO_LOCATION_NO") != null
								? ParserUtils.getLong(dtl_srl, "TO_LOCATION_NO")
								: null;
					}
					if (dtl_srl.containsKey("TRND_NO")) {
						itemSrl.TRND_NO = dtl_srl.get("TRND_NO") != null ? ParserUtils.getLong(dtl_srl, "TRND_NO")
								: null;
					}
					if (dtl_srl.containsKey("TRNMACHINEDTL_NO")) {
						itemSrl.TRNMACHINEDTL_NO = dtl_srl.get("TRNMACHINEDTL_NO") != null
								? ParserUtils.getLong(dtl_srl, "TRNMACHINEDTL_NO")
								: null;
					}
					if (dtl_srl.containsKey("TRNTYPE_FLAG")) {
						itemSrl.TRNTYPE_FLAG = dtl_srl.get("TRNTYPE_FLAG") != null
								? ParserUtils.getString(dtl_srl, "TRNTYPE_FLAG")
								: null;
					}
					if (dtl_srl.containsKey("TRN_TYPE")) {
						itemSrl.TRN_TYPE = dtl_srl.get("TRN_TYPE") != null ? ParserUtils.getString(dtl_srl, "TRN_TYPE")
								: null;
					}
					if (dtl_srl.containsKey("WIDTH")) {
						itemSrl.WIDTH = dtl_srl.get("WIDTH") != null ? ParserUtils.getLong(dtl_srl, "WIDTH") : null;
					}
					// transient
					if (dtl_srl.containsKey("SRL_ROLE")) {
						itemSrl.SRL_ROLE = dtl_srl.get("SRL_ROLE") != null ? ParserUtils.getString(dtl_srl, "SRL_ROLE")
								: null;
					}
					if (dtl_srl.containsKey("SRL_BATCH_NO")) {
						itemSrl.SRL_BATCH_NO = dtl_srl.get("SRL_BATCH_NO") != null
								? ParserUtils.getString(dtl_srl, "SRL_BATCH_NO")
								: null;
					}
					if (dtl_srl.containsKey("MSG_ITM_SRL")) {
						itemSrl.MSG_ITM_SRL = dtl_srl.get("MSG_ITM_SRL") != null
								? ParserUtils.getString(dtl_srl, "MSG_ITM_SRL")
								: null;
					}
					if (dtl_srl.containsKey("QTY")) {
						itemSrl.QTY = dtl_srl.get("QTY") != null ? ParserUtils.getDouble(dtl_srl, "QTY") : null;
					}
					if (dtl_srl.containsKey("ISU_QTY")) {
						itemSrl.ISU_QTY = dtl_srl.get("ISU_QTY") != null ? ParserUtils.getDouble(dtl_srl, "ISU_QTY")
								: null;
					}
					if (dtl_srl.containsKey("TRN_DATE")) {
						itemSrl.TRN_DATE = dtl_srl.get("TRN_DATE") != null ? ParserUtils.getDate(dtl_srl, "TRN_DATE")
								: null;
					}
					if (dtl_srl.containsKey("SRL_RANGE_FLAG")) {
						itemSrl.SRL_RANGE_FLAG = dtl_srl.get("SRL_RANGE_FLAG") != null
								? ParserUtils.getLong(dtl_srl, "SRL_RANGE_FLAG")
								: null;
					}
					if (dtl_srl.containsKey("TRNDTL_NO")) {
						itemSrl.TRNDTL_NO = dtl_srl.get("TRNDTL_NO") != null ? ParserUtils.getLong(dtl_srl, "TRNDTL_NO")
								: null;
					}
					if (dtl_srl.containsKey("TRN_BU")) {
						itemSrl.TRN_BU = dtl_srl.get("TRN_BU") != null ? ParserUtils.getLong(dtl_srl, "TRN_BU") : null;
					}
					if (dtl_srl.containsKey("POST_ITEMSRL_NO")) {
						itemSrl.POST_ITEMSRL_NO = dtl_srl.get("POST_ITEMSRL_NO") != null
								? ParserUtils.getLong(dtl_srl, "POST_ITEMSRL_NO")
								: null;
					}
					if (dtl_srl.containsKey("ORIG_SQL_STATE")) {
						itemSrl.ORIG_SQL_STATE = dtl_srl.get("ORIG_SQL_STATE") != null
								? ParserUtils.getLong(dtl_srl, "ORIG_SQL_STATE")
								: null;
					}
					if (dtl_srl.containsKey("ISU_START_NO")) {
						itemSrl.ISU_START_NO = dtl_srl.get("ISU_START_NO") != null
								? ParserUtils.getLong(dtl_srl, "ISU_START_NO")
								: null;
					}
					if (dtl_srl.containsKey("ISU_END_NO")) {
						itemSrl.ISU_END_NO = dtl_srl.get("ISU_END_NO") != null
								? ParserUtils.getLong(dtl_srl, "ISU_END_NO")
								: null;
					}
					if (dtl_srl.containsKey("TRN_NO")) {
						itemSrl.TRN_NO = dtl_srl.get("TRN_NO") != null ? ParserUtils.getLong(dtl_srl, "TRN_NO") : null;
					}
					if (dtl_srl.containsKey("P_NO")) {
						itemSrl.P_NO = dtl_srl.get("P_NO") != null ? ParserUtils.getLong(dtl_srl, "P_NO") : null;
					}
					if (dtl_srl.containsKey("LOC_NO")) {
						itemSrl.LOC_NO = dtl_srl.get("LOC_NO") != null ? ParserUtils.getLong(dtl_srl, "LOC_NO") : null;
					}
					if (dtl_srl.containsKey("SOURCE_NO")) {
						itemSrl.SOURCE_NO = dtl_srl.get("SOURCE_NO") != null ? ParserUtils.getLong(dtl_srl, "SOURCE_NO")
								: null;
					}
					if (dtl_srl.containsKey("V_SRL_NO")) {
						itemSrl.V_SRL_NO = dtl_srl.get("V_SRL_NO") != null ? ParserUtils.getLong(dtl_srl, "V_SRL_NO")
								: null;
					}
					if (dtl_srl.containsKey("SO_DTL_NO")) {
						itemSrl.SO_DTL_NO = dtl_srl.get("SO_DTL_NO") != null ? ParserUtils.getLong(dtl_srl, "SO_DTL_NO")
								: null;
					}
					if (dtl_srl.containsKey("SRL_CURR_BU")) {
						itemSrl.SRL_CURR_BU = dtl_srl.get("SRL_CURR_BU") != null
								? ParserUtils.getLong(dtl_srl, "SRL_CURR_BU")
								: null;
					}
					if (dtl_srl.containsKey("SRL_ITEM_NO")) {
						itemSrl.SRL_ITEM_NO = dtl_srl.get("SRL_ITEM_NO") != null
								? ParserUtils.getLong(dtl_srl, "SRL_ITEM_NO")
								: null;
					}
					if (dtl_srl.containsKey("TRNTYPE_NO")) {
						itemSrl.TRNTYPE_NO = dtl_srl.get("TRNTYPE_NO") != null
								? ParserUtils.getLong(dtl_srl, "TRNTYPE_NO")
								: null;
					}
					if (dtl_srl.containsKey("TEMP_REF_NO")) {
						itemSrl.TEMP_REF_NO = dtl_srl.get("TEMP_REF_NO") != null
								? ParserUtils.getLong(dtl_srl, "TEMP_REF_NO")
								: null;
					}
					if (dtl_srl.containsKey("REF_TRND_NO")) {
						itemSrl.REF_TRND_NO = dtl_srl.get("REF_TRND_NO") != null
								? ParserUtils.getLong(dtl_srl, "REF_TRND_NO")
								: null;
					}
					if (dtl_srl.containsKey("SRL_FLAG")) {
						itemSrl.SRL_FLAG = dtl_srl.get("SRL_FLAG") != null ? ParserUtils.getLong(dtl_srl, "SRL_FLAG")
								: null;
					}

				} else {
					itemSrl = mapper.convertValue(dtl_srl, InItemsrl.class);
				}

				master.DTL_LIST_ITEM_SRL.add(itemSrl);
			}
		}

		if (params.containsKey("DTL_LIST_LOCATION")) {

			master.DTL_LIST_LOCATION = new ArrayList<>();
			ObjectMapper mapper = new ObjectMapper();
			mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

			for (Map<String, Object> dtl_location : dtl_list_location) {
				InLocation itemLocation = null;
				if (ParserUtils.getLong(dtl_location, "LOCLATIONDTL_NO") != null
						&& ParserUtils.getLong(dtl_location, "SQL_STATE") == 2) {
					Optional<InLocation> dtlLocationOpt = dtlLocationRepo
							.findById(ParserUtils.getLong(dtl_location, "LOCLATIONDTL_NO"));

					if (dtlLocationOpt.isPresent()) {
						itemLocation = dtlLocationOpt.get();
					}
					if (dtl_location.containsKey("TRN_DATE")) {
						itemLocation.TRN_DATE = dtl_location.get("TRN_DATE") != null
								? ParserUtils.getDate(dtl_location, "TRN_DATE")
								: null;
					}
					if (dtl_location.containsKey("CHK_QTY")) {
						itemLocation.CHK_QTY = dtl_location.get("CHK_QTY") != null
								? ParserUtils.getLong(dtl_location, "CHK_QTY")
								: null;
					}
					if (dtl_location.containsKey("COMPANY_NO")) {
						itemLocation.COMPANY_NO = dtl_location.get("COMPANY_NO") != null
								? ParserUtils.getLong(dtl_location, "COMPANY_NO")
								: null;
					}
					if (dtl_location.containsKey("CURR_BU")) {
						itemLocation.CURR_BU = dtl_location.get("CURR_BU") != null
								? ParserUtils.getLong(dtl_location, "CURR_BU")
								: null;
					}
					if (dtl_location.containsKey("ITEM_NO")) {
						itemLocation.ITEM_NO = dtl_location.get("ITEM_NO") != null
								? ParserUtils.getLong(dtl_location, "ITEM_NO")
								: null;
					}
					if (dtl_location.containsKey("LOCATION_DESC")) {
						itemLocation.LOCATION_DESC = dtl_location.get("LOCATION_DESC") != null
								? ParserUtils.getString(dtl_location, "LOCATION_DESC")
								: null;
					}
					if (dtl_location.containsKey("LOCATION_NAME")) {
						itemLocation.LOCATION_NAME = dtl_location.get("LOCATION_NAME") != null
								? ParserUtils.getString(dtl_location, "LOCATION_NAME")
								: null;
					}
					if (dtl_location.containsKey("LOCATION_NO")) {
						itemLocation.LOCATION_NO = dtl_location.get("LOCATION_NO") != null
								? ParserUtils.getLong(dtl_location, "LOCATION_NO")
								: null;
					}
					if (dtl_location.containsKey("LOCLATIONDTL_NO")) {
						itemLocation.LOCLATIONDTL_NO = dtl_location.get("LOCLATIONDTL_NO") != null
								? ParserUtils.getLong(dtl_location, "LOCLATIONDTL_NO")
								: null;
					}
					if (dtl_location.containsKey("LOC_QTY")) {
						itemLocation.LOC_QTY = dtl_location.get("LOC_QTY") != null
								? ParserUtils.getDouble(dtl_location, "LOC_QTY")
								: null;
					}
					if (dtl_location.containsKey("RACK_NO")) {
						itemLocation.RACK_NO = dtl_location.get("RACK_NO") != null
								? ParserUtils.getString(dtl_location, "RACK_NO")
								: null;
					}
					if (dtl_location.containsKey("REF_LOCLATIONDTL_NO")) {
						itemLocation.REF_LOCLATIONDTL_NO = dtl_location.get("REF_LOCLATIONDTL_NO") != null
								? ParserUtils.getLong(dtl_location, "REF_LOCLATIONDTL_NO")
								: null;
					}
					if (dtl_location.containsKey("SHELF_NO")) {
						itemLocation.SHELF_NO = dtl_location.get("SHELF_NO") != null
								? ParserUtils.getString(dtl_location, "SHELF_NO")
								: null;
					}
					if (dtl_location.containsKey("SS_CREATED_ON")) {
						itemLocation.SS_CREATED_ON = dtl_location.get("SS_CREATED_ON") != null
								? ParserUtils.getString(dtl_location, "SS_CREATED_ON")
								: null;
					}
					if (dtl_location.containsKey("SS_CREATOR")) {
						itemLocation.SS_CREATOR = dtl_location.get("SS_CREATOR") != null
								? ParserUtils.getLong(dtl_location, "SS_CREATOR")
								: null;
					}
					if (dtl_location.containsKey("SS_IS_DELETED")) {
						itemLocation.SS_IS_DELETED = dtl_location.get("SS_IS_DELETED") != null
								? ParserUtils.getLong(dtl_location, "SS_IS_DELETED")
								: null;
					}
					if (dtl_location.containsKey("SS_IS_UPLOADED")) {
						itemLocation.SS_IS_UPLOADED = dtl_location.get("SS_IS_UPLOADED") != null
								? ParserUtils.getLong(dtl_location, "SS_IS_UPLOADED")
								: null;
					}
					if (dtl_location.containsKey("SS_MODIFIED_ON")) {
						itemLocation.SS_MODIFIED_ON = dtl_location.get("SS_MODIFIED_ON") != null
								? ParserUtils.getString(dtl_location, "SS_MODIFIED_ON")
								: null;
					}
					if (dtl_location.containsKey("SS_MODIFIER")) {
						itemLocation.SS_MODIFIER = dtl_location.get("SS_MODIFIER") != null
								? ParserUtils.getLong(dtl_location, "SS_MODIFIER")
								: null;
					}
					if (dtl_location.containsKey("SS_OG_NO")) {
						itemLocation.SS_OG_NO = dtl_location.get("SS_OG_NO") != null
								? ParserUtils.getLong(dtl_location, "SS_OG_NO")
								: null;
					}
					if (dtl_location.containsKey("SS_UPLOADED_ON")) {
						itemLocation.SS_UPLOADED_ON = dtl_location.get("SS_UPLOADED_ON") != null
								? ParserUtils.getString(dtl_location, "SS_UPLOADED_ON")
								: null;
					}
					if (dtl_location.containsKey("TO_LOCATION_NAME")) {
						itemLocation.TO_LOCATION_NAME = dtl_location.get("TO_LOCATION_NAME") != null
								? ParserUtils.getString(dtl_location, "TO_LOCATION_NAME")
								: null;
					}
					if (dtl_location.containsKey("TO_LOCATION_NO")) {
						itemLocation.TO_LOCATION_NO = dtl_location.get("TO_LOCATION_NO") != null
								? ParserUtils.getLong(dtl_location, "TO_LOCATION_NO")
								: null;
					}
					if (dtl_location.containsKey("TRND_NO")) {
						itemLocation.TRND_NO = dtl_location.get("TRND_NO") != null
								? ParserUtils.getLong(dtl_location, "TRND_NO")
								: null;
					}
					if (dtl_location.containsKey("TRNTYPE_FLAG")) {
						itemLocation.TRNTYPE_FLAG = dtl_location.get("TRNTYPE_FLAG") != null
								? ParserUtils.getString(dtl_location, "TRNTYPE_FLAG")
								: null;
					}
					if (dtl_location.containsKey("TRN_DATE")) {
						itemLocation.TRN_DATE = dtl_location.get("TRN_DATE") != null
								? ParserUtils.getDate(dtl_location, "TRN_DATE")
								: null;
					}
					if (dtl_location.containsKey("QTY")) {
						itemLocation.QTY = dtl_location.get("QTY") != null ? ParserUtils.getDouble(dtl_location, "QTY")
								: null;
					}
					if (dtl_location.containsKey("ORIG_SQL_STATE")) {
						itemLocation.ORIG_SQL_STATE = dtl_location.get("ORIG_SQL_STATE") != null
								? ParserUtils.getLong(dtl_location, "ORIG_SQL_STATE")
								: null;
					}
					if (dtl_location.containsKey("LOC_NO")) {
						itemLocation.LOC_NO = dtl_location.get("LOC_NO") != null
								? ParserUtils.getLong(dtl_location, "LOC_NO")
								: null;
					}
					if (dtl_location.containsKey("SOURCE_NO")) {
						itemLocation.SOURCE_NO = dtl_location.get("SOURCE_NO") != null
								? ParserUtils.getLong(dtl_location, "SOURCE_NO")
								: null;
					}
					if (dtl_location.containsKey("TRN_NO")) {
						itemLocation.TRN_NO = dtl_location.get("TRN_NO") != null
								? ParserUtils.getLong(dtl_location, "TRN_NO")
								: null;
					}
					if (dtl_location.containsKey("P_NO")) {
						itemLocation.P_NO = dtl_location.get("P_NO") != null ? ParserUtils.getLong(dtl_location, "P_NO")
								: null;
					}
					if (dtl_location.containsKey("FLAG")) {
						itemLocation.FLAG = dtl_location.get("FLAG") != null ? ParserUtils.getLong(dtl_location, "FLAG")
								: null;
					}

				} else {
					itemLocation = mapper.convertValue(dtl_location, InLocation.class);
				}

				master.DTL_LIST_LOCATION.add(itemLocation);
			}
		}

		modelService.bindAccessInfoWithNoWhenInsert(master);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master.TRN_ID = keyDao.getId("IN_TRN", "TRN_ID", master.TRNTYPE_NO, master.TRN_DATE, null, null);
			master.QC_ID = keyDao.getId("IN_TRN", "QC_ID", master.TRNTYPE_NO, master.TRN_DATE, null, null);
		}

		master = modelService.save(masterRepo, master);

		if (master.DTL_LIST != null) {

			for (InTrndtl dtlTrn : master.DTL_LIST) {

				if (dtlTrn.SQL_STATE == Model.SQL_STATE_DELETE || dtlTrn.SQL_STATE == Model.SQL_STATE_UPDATE) {

					if (dtlTrn.SQL_STATE == Model.SQL_STATE_DELETE) {
						dtlTrn.FLAG = 0L;
						dtlTrn.CURR_BU = master.BU_NO;
						dtlTrn.QTY = dtlTrn.RCV_QTY;
						dtlTrn.TRN_DATE = master.TRN_DATE;
						Map result = dao.procDataDelete(dtlTrn);
						dtlTrn.P_NO = ParserUtils.getLong(result, "P_NO");
						if (dtlTrn.P_NO >= 0) {
							dtlLocationRepo.delete(dtlTrn.TRND_NO);
							dtlItemsrlRepo.delete(dtlTrn.TRND_NO);
							dtlRepo.delete(dtlTrn.TRND_NO);
							dtlTrn.MESSEGE = " Successfully Deleted";
							System.out.println("Successfully Deleted");
						} else {
							dtlTrn.MESSEGE = " Successfully Updated";
							System.out.println("Successfully Updated");

						}

					} else {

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

						dtlTrn.FLAG = 1L;

						dtlTrn.CURR_BU = master.BU_NO;
						dtlTrn.QTY = dtlTrn.RCV_QTY;

						dtlTrn.TRN_DATE = master.TRN_DATE;

						Map result = dao.procDataDelete(dtlTrn);
						dtlTrn.P_NO = ParserUtils.getLong(result, "P_NO");

						if (dtlTrn.P_NO >= 0) {
							dtlTrn.TRN_NO = master.pickNo();
							modelService.bindAccessInfoWithNoWhenInsert(dtlTrn);
							dtlTrn = modelService.save(dtlRepo, dtlTrn);
							// dtlTrn.MESSEGE = " Not a Valid Data for Update";
						} else {

							dtlTrn.MESSEGE = " Not a Valid Data for Update";
						}

//                         modelService.bindAccessInfoWithNoWhenInsert(dtlTrn);
//                              dtlTrn = modelService.save(dtlRepo, dtlTrn);
					}

				} else if (dtlTrn.SQL_STATE == Model.SQL_STATE_INSERT) {
					// dtlTrn.UNIT_PRICE =
					// ((dtlTrn.ACT_UNIT_PRICE,0)+(dtlTrn.PER_UNIT_LCM,0))*(master.EXCHANGE_RATE,0));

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
					dtlTrn.QC_STATUS = "A";
					modelService.bindAccessInfoWithNoWhenInsert(dtlTrn);
					dtlTrn = modelService.save(dtlRepo, dtlTrn);

				}

				if (master.DTL_LIST_ITEM_SRL != null) {

					for (InItemsrl dtlSrl : master.DTL_LIST_ITEM_SRL) {

						dtlSrl.TRND_NO = dtlTrn.TRND_NO;
						modelService.bindAccessInfoWithNoWhenInsert(dtlSrl);
						dtlSrl.ORIG_SQL_STATE = dtlSrl.SQL_STATE;

						if (dtlSrl.ORIG_SQL_STATE == Model.SQL_STATE_INSERT) {
							// dtlSrl.TRND_NO = dtlTrn.TRND_NO;
							dtlSrl = modelService.save(dtlItemsrlRepo, dtlSrl);
						} else if (dtlSrl.ORIG_SQL_STATE == Model.SQL_STATE_UPDATE) {

							dtlSrl.TRN_NO = master.TRN_NO;
							dtlSrl.CURR_BU = master.CURR_BU;
							dtlSrl.ITEM_NO = dtlTrn.ITEM_NO;

							if (dtlTrn.SRL_FLAG != null) {
								if (dtlTrn.SRL_FLAG == 3) {
									if (dtlSrl.SERIAL_NO == null) {
										dtlSrl.MSG_ITM_SRL = "Serial No cannot be blank!";
										return null;
									}
									// EXECUTE QUERY15;
									dao.procFabSrl3DataDelete(dtlSrl);
									if (dtlSrl.P_NO < 0) {

										// dtlSrl = modelService.save(dtlItemsrlRepo, dtlSrl);
									} else {

										dtlSrl = modelService.save(dtlItemsrlRepo, dtlSrl);
									}

								} else if (dtlTrn.SRL_FLAG == 2) {
									// //QUERY16
									dao.procFabSrl2DataDelete(dtlSrl);
									if (dtlSrl.BATCH_QTY == null) {
										dtlSrl.BATCH_QTY = 0.00;
									}
									if (dtlSrl.BATCH_QTY < 0.00) {
										dtlSrl.MSG_ITM_SRL = "Serial Qty cannot be blank/zero";
										return null;
									}
									if (dtlSrl.P_NO < 0) {

										// dtlSrl = modelService.save(dtlItemsrlRepo, dtlSrl);
									} else {
										dtlSrl = modelService.save(dtlItemsrlRepo, dtlSrl);
									}

								}

							}

							/////
						} else if (dtlSrl.ORIG_SQL_STATE == Model.SQL_STATE_DELETE) {
							if (dtlTrn.SRL_FLAG != null) {

								if (dtlTrn.SRL_FLAG == 3) {
									dtlSrl.CURR_BU = master.CURR_BU;
									dtlSrl.ITEM_NO = dtlTrn.ITEM_NO;
									dtlSrl.SO_DTL_NO = dtlTrn.SO_DTL_NO;
									// EXECUTE QUERY 12
									dao.procfabSrl3DataDelete(dtlSrl);
									if (dtlSrl.P_NO < 0) {

										// SHOW MESSAGE ('System found negative roll stock .
										// You can not delete this transaction');
									} else {
										dtlItemsrlRepo.deleteById(dtlSrl.pickNo());
									}
								} else if (dtlTrn.SRL_FLAG == 2) {
									dtlSrl.CURR_BU = master.CURR_BU;
									dtlSrl.ITEM_NO = dtlTrn.ITEM_NO;
									dtlSrl.SO_DTL_NO = dtlTrn.SO_DTL_NO;
									// EXECUTE QUERY 13
									dao.procfabSrl2DataDelete(dtlSrl);
									if (dtlSrl.P_NO < 0) {

										System.out.println("P_NO is negative");

									} else {
										dtlItemsrlRepo.deleteById(dtlSrl.pickNo());
									}
								}
							}

						}

					}

				}

				if (master.DTL_LIST_LOCATION != null) {

					for (InLocation dtlLoc : master.DTL_LIST_LOCATION) {
						dtlLoc.TRND_NO = dtlTrn.TRND_NO;
						modelService.bindAccessInfoWithNoWhenInsert(dtlLoc);

						dtlLoc.ORIG_SQL_STATE = dtlLoc.SQL_STATE;
						if (dtlLoc.ORIG_SQL_STATE == Model.SQL_STATE_INSERT) {

							dtlLoc = modelService.save(dtlLocationRepo, dtlLoc);
						} else if (dtlLoc.ORIG_SQL_STATE == Model.SQL_STATE_UPDATE) {
							dtlLoc.ITEM_NO = dtlTrn.ITEM_NO;
							dtlLoc.CURR_BU = master.CURR_BU;
							dtlLoc.SOURCE_NO = dtlTrn.ITEM_NO;
							dtlLoc.TRN_DATE = master.TRN_DATE;

							// EXECUTE QUERY 17
							dao.procLocSrl1DataDelete(dtlLoc);
							// dao.procLocDataDelete(dtlLoc);
							if (dtlLoc.P_NO < 0) {

								// 'System found negative stock .You can not update or delete this transaction'
							} else {
								dtlLoc = modelService.save(dtlLocationRepo, dtlLoc);

							}

						} else if (dtlLoc.ORIG_SQL_STATE == Model.SQL_STATE_DELETE) {

							dtlLoc.ITEM_NO = dtlTrn.ITEM_NO;
							dtlLoc.CURR_BU = master.CURR_BU;
							dtlLoc.SOURCE_NO = dtlTrn.ITEM_NO;
							dtlLoc.TRN_DATE = master.TRN_DATE;

							// EXECUTE QUERY 17
							dao.procLocSrl0DataDelete(dtlLoc);
							if (dtlLoc.P_NO < 0) {

								// 'System found negative stock .You can not update or delete this transaction'
							} else {
								// dtlLoc = modelService.save(dtlLocationRepo, dtlLoc);
								dtlLocationRepo.deleteById(dtlLoc.pickNo());
							}

						}

					}

				}

			}
		}

		return master;

	}

	@Transactional
	public InTrndtl deletedtl(InTrndtl master) {
		master.FLAG = 0L;
		Map result = dao.procDataDelete(master);
		master.P_NO = ParserUtils.getLong(result, "P_NO");

		if (master.P_NO > 0) {
			dtlLocationRepo.delete(master.TRND_NO);
			dtlItemsrlRepo.delete(master.TRND_NO);
			dtlRepo.delete(master.TRND_NO);
		}

		return master;
	}

	@Transactional
	public InTrn delete(InTrn master) {

		boolean negativeFound = false;

		if (master.DTL_LIST != null) {

			for (InTrndtl dtlTrn : master.DTL_LIST) {

//                dtlTrn.FLAG = 0L;
				Map result = dao.procDataDelete(dtlTrn);
				dtlTrn.P_NO = ParserUtils.getLong(result, "P_NO");

				if (dtlTrn.P_NO < 0) {
					negativeFound = true;
					break;
				}
			}
		}

		if (master.DTL_LIST != null && !negativeFound) {

			for (InTrndtl dtlTrn : master.DTL_LIST) {

				dtlLocationRepo.delete(dtlTrn.TRND_NO);
				dtlItemsrlRepo.delete(dtlTrn.TRND_NO);
				dtlRepo.delete(dtlTrn.TRND_NO);
			}
		}

		if (negativeFound) {
			master.MASTER_P_NO = -1L;
			return master;
		} else {
			masterRepo.deleteById(master.TRN_NO);
		}

		return master;
	}

	@Transactional
	public Map processItemSrlRangeChk(InTrn master) {

		Map result = dao.processItemSrlRangeChk(master);
		return result;

	}

	@Transactional
	public Map procDataDelete(InTrndtl master) {

		Map result = dao.procDataDelete(master);
		long pNO = ParserUtils.getLong(result, "P_NO");
		return result;

	}

	@Transactional
	public Map processItemSrlLocationChk(InLocation master) {

		return dao.procLocDataDelete(master);

	}

	@Transactional
	public List<InTrnLabtestEmp> saveLabtest(List<InTrnLabtestEmp> masterList) {

		return modelService.saveDtls(labtestRepo, masterList);
	}

	@Transactional
	public Map processDefaultLocQtySave(Map<String, Object> data) {
		Map result = dao.processDefaultLocQtySave(data);
		return result;
	}

	@Transactional
	public List<InTrndtlitems> saveTrnDtlItems(List<InTrndtlitems> data) {
		return modelService.saveDtls(inTrndtlitemsRepo, data);
	}

	@Transactional
	public String saveAsset(List<IN1027AssetDto> dataList) {
		Map result = new HashMap();

		for (IN1027AssetDto asset : dataList) {
			if (asset.SQL_STATE == Model.SQL_STATE_INSERT) {
				result = dao.procInsertAsset(asset);
			} else if (asset.SQL_STATE == Model.SQL_STATE_UPDATE) {
				result = dao.procUpdateAsset(asset);
			} else if (asset.SQL_STATE == Model.SQL_STATE_DELETE) {
				result = dao.procDeleteAsset(asset);
			}
			System.out.println("Procedure result ==>> " + ParserUtils.getString(result, "P_OUT_MSG"));
		}

//        Map result = dao.procDataDelete(master);
//        long pNO = ParserUtils.getLong(result, "P_NO");
		return ParserUtils.getString(result, "P_OUT_MSG");
	}

	@Transactional
	public String deleteAsset(IN1027AssetDto asset) {
		dao.procDeleteAsset(asset);
		return "OK";
	}

	public List<InItemBarcode> saveInItemBarcode(List<InItemBarcode> dataList) {
		dataList = modelService.saveDtls(inItemBarcodeRepo, dataList);
		return dataList;
	}

	public List<InTrnlcm> saveInTrnlcm(List<InTrnlcm> dataList) {
		dataList = modelService.saveDtls(inTrnlcmRepo, dataList);
		return dataList;
	}

	@Transactional
	public List<InItemcost> saveItemCost(List<InItemcost> itemCostList) {

		for (InItemcost itemCost : itemCostList) {
			if (itemCost.SQL_STATE == Model.SQL_STATE_INSERT) {
				itemCost.ITEMCOST_NO = keyDao.getPk("IN_ITEMCOST_NO", "ITEMCOST_NO", null);
				modelService.bindAccessInfo(itemCost);
				itemCost = modelService.save(dtlIInItemcostRepo, itemCost);
			} else if (itemCost.SQL_STATE == Model.SQL_STATE_UPDATE) {
				itemCost = modelService.save(dtlIInItemcostRepo, itemCost);
			} else if (itemCost.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlIInItemcostRepo.delete(itemCost);
			}

		}

		return itemCostList;
	}

	@Transactional
	public List<InLocation> saveInLocation(List<InLocation> dataList) {

		Double locQty = 0D;
		Long trndNo = 0L;
		for (InLocation location : dataList) {
			if (location.SQL_STATE != Model.SQL_STATE_DELETE && location.LOC_QTY != null) {
				locQty = locQty + location.LOC_QTY;
			}

			if (trndNo == 0L && location.TRND_NO != null) {
				trndNo = location.TRND_NO;
			}
		}

		dataList = modelService.saveDtls(dtlLocationRepo, dataList);

		dao.locRcvQtyUpdate(trndNo, locQty);

		return dataList;
	}

	@Transactional
	public List<InItemsrl> saveInItemsrl(List<InItemsrl> dataList) {

		Double batchQty = 0D;
		Long trndNo = 0L;
		for (InItemsrl srl : dataList) {
			if (srl.SQL_STATE != Model.SQL_STATE_DELETE && srl.BATCH_QTY != null) {
				batchQty = batchQty + srl.BATCH_QTY;
			}

			if (trndNo == 0L && srl.TRND_NO != null) {
				trndNo = srl.TRND_NO;
			}
		}

		dataList = modelService.saveDtls(dtlItemsrlRepo, dataList);

		dao.srlRcvQtyUpdate(trndNo, batchQty);

		return dataList;
	}

	public InFaAsset saveFixedAsset(InFaAsset master) {
		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(assetRepo, master);
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			master = modelService.save(assetRepo, master);
		}

		if (master.FA_ASSETDTL != null) {
			master.FA_ASSETDTL = modelService.saveDtls(assetdtlRepo, master, master.FA_ASSETDTL);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			assetRepo.delete(master);
		}
		return master;

	}

	@Transactional
	public Map<String, Object> savePurchaseReceive(Map<String, Object> request) {

		ObjectMapper objectMapper = new ObjectMapper();
		Map<String, Object> masterData = modelService.filterByEntity(request, InTrn.class);
		masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", InTrndtl.class));

		InTrn master = objectMapper.convertValue(masterData, InTrn.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);

			Map<String, Object> trnIdAndTrnType = dao.getTrnIdAndTrnType(master);

			if (trnIdAndTrnType != null && trnIdAndTrnType.get("P_OUT_TRN_ID") != null) {
				master.TRN_ID = trnIdAndTrnType.get("P_OUT_TRN_ID").toString();
			} else {
				throw new IllegalArgumentException("TRN_ID not found from stored procedure PG_SL1042_GENERATE_TRNID!");
			}

			master = modelService.save(masterRepo, master);
			
			request.put("TRN_ID", master.TRN_ID);
			request.put(commonService.getPkName(InTrn.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrn.class, masterData);
		}

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InTrndtl.class);
			
			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
		}
		return request;

	}

	public List<InTrndtl> saveInTrndtl(InTrn master) {

		List<InTrndtl> dtlList = new ArrayList<>();

		for (InTrndtl dtl : master.DTL_LIST) {

			Double unitPrice = dtl.UNIT_PRICE != null ? dtl.UNIT_PRICE : 0D;
			Double unitLcm = dtl.PER_UNIT_LCM != null ? dtl.PER_UNIT_LCM : 0D;
			Double exchageRate = master.EXCHANGE_RATE != null ? master.EXCHANGE_RATE : 0D;

			dtl.UNIT_PRICE = (unitPrice + unitLcm) * exchageRate;

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl.TRN_NO = master.TRN_NO;
				dtl = modelService.save(dtlRepo, dtl);
				dtlList.add(dtl);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				dtl = modelService.save(dtlRepo, dtl);
				dtlList.add(dtl);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.delete(dtl);
			}
		}

		return dtlList;

	}

}
