package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.DateUtils;
import com.pridesyserp.core.utils.ParserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import javax.servlet.http.HttpServletRequest;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.gr.jpa.repo.GrOrderdtlRepo;
import com.pridesyserp.gr.jpa.repo.GrOrderinstructionRepo;
import com.pridesyserp.gr.jpa.repo.GrOrderprocessRepo;
import com.pridesyserp.gr.dao.GR1303Dao;
import com.pridesyserp.gr.dto.GrHrOrderdtlDto;
import com.pridesyserp.gr.jpa.entity.GrHmArticles;
import com.pridesyserp.gr.jpa.entity.GrHmArticlesDeliveries;
import com.pridesyserp.gr.jpa.entity.GrHmConfig;
import com.pridesyserp.gr.jpa.entity.GrHmDeliveries;
import com.pridesyserp.gr.jpa.entity.GrHmOrderDetails;
import com.pridesyserp.gr.jpa.entity.GrHmOrderListTemp;
import com.pridesyserp.gr.jpa.entity.GrHmVariants;
import com.pridesyserp.gr.jpa.entity.GrOrder;
import com.pridesyserp.gr.jpa.repo.GrHmArticlesDeliveriesRepo;
import com.pridesyserp.gr.jpa.repo.GrHmArticlesRepo;
import com.pridesyserp.gr.jpa.repo.GrHmConfigRepo;
import com.pridesyserp.gr.jpa.repo.GrHmDeliveriesRepo;
import com.pridesyserp.gr.jpa.repo.GrHmOrderDetailsRepo;
import com.pridesyserp.gr.jpa.repo.GrHmOrderListRepo;
import com.pridesyserp.gr.jpa.repo.GrHmVariantsRepo;
import com.pridesyserp.gr.jpa.repo.GrOrderRepo;
import com.pridesyserp.gr.jpa.entity.GrOrdersize;
import com.pridesyserp.gr.jpa.entity.GrOrdersizedtl;
import com.pridesyserp.gr.jpa.repo.GrOrdersizeRepo;
import com.pridesyserp.gr.jpa.repo.GrOrdersizedtlRepo;
import com.pridesyserp.gr.jpa.entity.GrOrderWashprocessTp;
import com.pridesyserp.gr.jpa.entity.GrOrderWashsupplier;
import com.pridesyserp.gr.jpa.repo.GrOrderWashprocessTpRepo;
import com.pridesyserp.gr.jpa.repo.GrOrderWashprocessTpdtlRepo;
import com.pridesyserp.gr.jpa.repo.GrOrderWashsupplierRepo;
import com.pridesyserp.gr.jpa.entity.GrOrderprocesstemplate;
import com.pridesyserp.gr.jpa.repo.GrOrderprocesstemplateRepo;
import com.pridesyserp.gr.jpa.repo.GrOrderprocesstemplatedtlRepo;
import com.pridesyserp.gr.jpa.entity.GrOrdercolor;
import com.pridesyserp.gr.jpa.entity.GrOrdercolorsize;
import com.pridesyserp.gr.jpa.repo.GrOrdercolorRepo;
import com.pridesyserp.gr.jpa.repo.GrOrdercolorsizeRepo;
import com.pridesyserp.gr.jpa.entity.GrOrderWashprocess;
import com.pridesyserp.gr.jpa.entity.GrOrderdtl;
import com.pridesyserp.gr.jpa.entity.GrOrderinstruction;
import com.pridesyserp.gr.jpa.entity.GrOrderprocess;
import com.pridesyserp.gr.jpa.repo.GrOrderWashprocessRepo;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import io.jsonwebtoken.ExpiredJwtException;

@Service
public class GR1303Service {

	static final Logger logger = LoggerFactory.getLogger(GR1303Service.class);

	@Autowired
	ModelService modelService;

	@Autowired
	GrOrderRepo grOrderRepo;

	@Autowired
	GrOrderdtlRepo grOrderdtlRepo;

	@Autowired
	GrOrderinstructionRepo grOrderinstructionRepo;

	@Autowired
	GrOrderprocessRepo grOrderprocessRepo;

	@Autowired
	GrOrderWashprocessTpRepo grOrderWashprocessTpRepo;

	@Autowired
	GrOrderWashprocessTpdtlRepo grOrderWashprocessTpdtlRepo;

	@Autowired
	GrOrdercolorRepo grOrdercolorRepo;

	@Autowired
	GrOrderWashprocessRepo grOrderWashprocessRepo;

	@Autowired
	GrOrdersizeRepo grOrdersizeRepo;

	@Autowired
	GrOrdercolorsizeRepo grOrdercolorsizeRepo;

	@Autowired
	GrOrderWashsupplierRepo grOrderWashsupplierRepo;

	@Autowired
	GrOrdersizedtlRepo ordersizedtlRepo;

	@Autowired
	CommonService commonService;

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	HttpServletRequest request;

	@Autowired
	ObjectMapper objectMapper;

	@Autowired
	GrHmOrderDetailsRepo orderDetailsRepo;

	@Autowired
	GrHmArticlesRepo articlesRepo;

	@Autowired
	GrHmDeliveriesRepo deliveriesRepo;

	@Autowired
	GrHmArticlesDeliveriesRepo articlesDeliveriesRepo;

	@Autowired
	GrHmVariantsRepo variantsRepo;

	@Autowired
	GrHmConfigRepo configRepo;

	@Autowired
	GrOrderprocesstemplateRepo grOrderprocesstemplateRepo;

	@Autowired
	GrOrderprocesstemplatedtlRepo grOrderprocesstemplatedtlRepo;

	@Autowired
	GR1303Dao dao;

	@Autowired
	GrHmOrderListRepo hmOrderListRepo;

	@Autowired
	AuthService auth;

	@Transactional
	public GrOrder save(GrOrder data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grOrderRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(grOrderRepo, data);
		}
		if (data.GR_ORDERDTL != null) {
			data.GR_ORDERDTL = modelService.saveDtls(grOrderdtlRepo, data, data.GR_ORDERDTL);
		}
		if (data.GR_ORDERPROCESS != null) {
			data.GR_ORDERPROCESS = modelService.saveDtls(grOrderprocessRepo, data, data.GR_ORDERPROCESS);
		}
		if (data.GR_ORDERINSTRUCTION != null) {
			data.GR_ORDERINSTRUCTION = modelService.saveDtls(grOrderinstructionRepo, data, data.GR_ORDERINSTRUCTION);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grOrderRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public GrOrder update(Map<String, Object> params) {

		if (ParserUtils.getLong(params, "ORDER_NO") == null) {
			ObjectMapper mapper = new ObjectMapper();
			mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
			GrOrder reqEntity = mapper.convertValue(params, GrOrder.class);

			return save(reqEntity);
		}

		Optional<GrOrder> masterOpt = grOrderRepo.findById(ParserUtils.getLong(params, "ORDER_NO"));
		GrOrder master = null;
		if (masterOpt.isPresent()) {
			master = masterOpt.get();
		}

		master.SQL_STATE = ParserUtils.getLong(params, "SQL_STATE");
//        master.DTL_LIST = (ArrayList<InTrndtl>) params.get("DTL_LIST");
		List<Map<String, Object>> grOrderDtls = (ArrayList) params.get("GR_ORDERDTL");

		List<Map<String, Object>> grOrderProcess = (ArrayList) params.get("GR_ORDERPROCESS");
		List<Map<String, Object>> grOrderInstructions = (ArrayList) params.get("GR_ORDERINSTRUCTION");

		if (params.containsKey("ACC_COST")) {
			master.ACC_COST = params.get("ACC_COST") != null ? ParserUtils.getDouble(params, "ACC_COST") : null;
		}
		if (params.containsKey("ACC_HOLDER_NO")) {
			master.ACC_HOLDER_NO = params.get("ACC_HOLDER_NO") != null ? ParserUtils.getLong(params, "ACC_HOLDER_NO")
					: null;
		}
		if (params.containsKey("ACC_QUOTED")) {
			master.ACC_QUOTED = params.get("ACC_QUOTED") != null ? ParserUtils.getDouble(params, "ACC_QUOTED") : null;
		}
		if (params.containsKey("ACTIVE_FLAG")) {
			master.ACTIVE_FLAG = params.get("ACTIVE_FLAG") != null ? ParserUtils.getLong(params, "ACTIVE_FLAG") : null;
		}
		if (params.containsKey("AGENT_F_COMM_AMT")) {
			master.AGENT_F_COMM_AMT = params.get("AGENT_F_COMM_AMT") != null
					? ParserUtils.getDouble(params, "AGENT_F_COMM_AMT")
					: null;
		}
		if (params.containsKey("AGENT_F_COMM_PC")) {
			master.AGENT_F_COMM_PC = params.get("AGENT_F_COMM_PC") != null
					? ParserUtils.getDouble(params, "AGENT_F_COMM_PC")
					: null;
		}
		if (params.containsKey("AGENT_L_COMM_AMT")) {
			master.AGENT_L_COMM_AMT = params.get("AGENT_L_COMM_AMT") != null
					? ParserUtils.getDouble(params, "AGENT_L_COMM_AMT")
					: null;
		}
		if (params.containsKey("AGENT_L_COMM_PC")) {
			master.AGENT_L_COMM_PC = params.get("AGENT_L_COMM_PC") != null
					? ParserUtils.getDouble(params, "AGENT_L_COMM_PC")
					: null;
		}
		if (params.containsKey("AMENDMENT_NO")) {
			master.AMENDMENT_NO = params.get("AMENDMENT_NO") != null ? ParserUtils.getLong(params, "AMENDMENT_NO")
					: null;
		}
		if (params.containsKey("BUDGETED_MP")) {
			master.BUDGETED_MP = params.get("BUDGETED_MP") != null ? ParserUtils.getLong(params, "BUDGETED_MP") : null;
		}
		if (params.containsKey("BUYERAGENTDEPT_NO")) {
			master.BUYERAGENTDEPT_NO = params.get("BUYERAGENTDEPT_NO") != null
					? ParserUtils.getLong(params, "BUYERAGENTDEPT_NO")
					: null;
		}
		if (params.containsKey("BUYERDEPT_NO")) {
			master.BUYERDEPT_NO = params.get("BUYERDEPT_NO") != null ? ParserUtils.getLong(params, "BUYERDEPT_NO")
					: null;
		}
		if (params.containsKey("BUYERSEASON_NO")) {
			master.BUYERSEASON_NO = params.get("BUYERSEASON_NO") != null ? ParserUtils.getLong(params, "BUYERSEASON_NO")
					: null;
		}
		if (params.containsKey("BUYERSTYLE_CATEGORY_NO")) {
			master.BUYERSTYLE_CATEGORY_NO = params.get("BUYERSTYLE_CATEGORY_NO") != null
					? ParserUtils.getLong(params, "BUYERSTYLE_CATEGORY_NO")
					: null;
		}
		if (params.containsKey("BUYERSTYLE_NO")) {
			master.BUYERSTYLE_NO = params.get("BUYERSTYLE_NO") != null ? ParserUtils.getLong(params, "BUYERSTYLE_NO")
					: null;
		}
		if (params.containsKey("BUYERSUBDEPT_NO")) {
			master.BUYERSUBDEPT_NO = params.get("BUYERSUBDEPT_NO") != null
					? ParserUtils.getLong(params, "BUYERSUBDEPT_NO")
					: null;
		}
		if (params.containsKey("BUYER_NO")) {
			master.BUYER_NO = params.get("BUYER_NO") != null ? ParserUtils.getLong(params, "BUYER_NO") : null;
		}
		if (params.containsKey("BUYING_CASH_PCT")) {
			master.BUYING_CASH_PCT = params.get("BUYING_CASH_PCT") != null
					? ParserUtils.getLong(params, "BUYING_CASH_PCT")
					: null;
		}
		if (params.containsKey("BUYING_LC_PCT")) {
			master.BUYING_LC_PCT = params.get("BUYING_LC_PCT") != null ? ParserUtils.getLong(params, "BUYING_LC_PCT")
					: null;
		}
		if (params.containsKey("CANDF_RATE")) {
			master.CANDF_RATE = params.get("CANDF_RATE") != null ? ParserUtils.getDouble(params, "CANDF_RATE") : null;
		}
		if (params.containsKey("CLOSE_BY")) {
			master.CLOSE_BY = params.get("CLOSE_BY") != null ? ParserUtils.getLong(params, "CLOSE_BY") : null;
		}
		if (params.containsKey("CLOSE_DATE")) {
			master.CLOSE_DATE = params.get("CLOSE_DATE") != null ? ParserUtils.getDate(params, "CLOSE_DATE") : null;
		}
		if (params.containsKey("CM_ESTIMATION")) {
			master.CM_ESTIMATION = params.get("CM_ESTIMATION") != null ? ParserUtils.getDouble(params, "CM_ESTIMATION")
					: null;
		}
		if (params.containsKey("CM_QUATED")) {
			master.CM_QUATED = params.get("CM_QUATED") != null ? ParserUtils.getDouble(params, "CM_QUATED") : null;
		}
		if (params.containsKey("CM_UOM")) {
			master.CM_UOM = params.get("CM_UOM") != null ? ParserUtils.getLong(params, "CM_UOM") : null;
		}
		if (params.containsKey("COMM_COST_PCT")) {
			master.COMM_COST_PCT = params.get("COMM_COST_PCT") != null ? ParserUtils.getLong(params, "COMM_COST_PCT")
					: null;
		}
		if (params.containsKey("COMPANY_NO")) {
			master.COMPANY_NO = params.get("COMPANY_NO") != null ? ParserUtils.getLong(params, "COMPANY_NO") : null;
		}
		if (params.containsKey("CONSUM_UOM")) {
			master.CONSUM_UOM = params.get("CONSUM_UOM") != null ? ParserUtils.getLong(params, "CONSUM_UOM") : null;
		}
		if (params.containsKey("CTN_ROUND_OPT")) {
			master.CTN_ROUND_OPT = params.get("CTN_ROUND_OPT") != null ? ParserUtils.getString(params, "CTN_ROUND_OPT")
					: null;
		}
		if (params.containsKey("CUFF_PCT")) {
			master.CUFF_PCT = params.get("CUFF_PCT") != null ? ParserUtils.getLong(params, "CUFF_PCT") : null;
		}
		if (params.containsKey("CURRENCY_NO")) {
			master.CURRENCY_NO = params.get("CURRENCY_NO") != null ? ParserUtils.getLong(params, "CURRENCY_NO") : null;
		}
		if (params.containsKey("EXCHANGE_RATE")) {
			master.EXCHANGE_RATE = params.get("EXCHANGE_RATE") != null ? ParserUtils.getDouble(params, "EXCHANGE_RATE")
					: null;
		}
		if (params.containsKey("EXCHANGE_RATE_USD")) {
			master.EXCHANGE_RATE_USD = params.get("EXCHANGE_RATE_USD") != null
					? ParserUtils.getLong(params, "EXCHANGE_RATE_USD")
					: null;
		}
		if (params.containsKey("EXTRA_CUT_PCT")) {
			master.EXTRA_CUT_PCT = params.get("EXTRA_CUT_PCT") != null ? ParserUtils.getLong(params, "EXTRA_CUT_PCT")
					: null;
		}
		if (params.containsKey("FAB_QUOTED")) {
			master.FAB_QUOTED = params.get("FAB_QUOTED") != null ? ParserUtils.getDouble(params, "FAB_QUOTED") : null;
		}
		if (params.containsKey("FIRST_DEL_DATE")) {
			master.FIRST_DEL_DATE = params.get("FIRST_DEL_DATE") != null ? ParserUtils.getDate(params, "FIRST_DEL_DATE")
					: null;
		}
		if (params.containsKey("FOB_RATE")) {
			master.FOB_RATE = params.get("FOB_RATE") != null ? ParserUtils.getDouble(params, "FOB_RATE") : null;
		}
		if (params.containsKey("FREIGHT_CHARGE")) {
			master.FREIGHT_CHARGE = params.get("FREIGHT_CHARGE") != null
					? ParserUtils.getDouble(params, "FREIGHT_CHARGE")
					: null;
		}
		if (params.containsKey("FREIGHT_STATUS")) {
			master.FREIGHT_STATUS = params.get("FREIGHT_STATUS") != null
					? ParserUtils.getString(params, "FREIGHT_STATUS")
					: null;
		}
		if (params.containsKey("GMTTYPE_NO")) {
			master.GMTTYPE_NO = params.get("GMTTYPE_NO") != null ? ParserUtils.getLong(params, "GMTTYPE_NO") : null;
		}
		if (params.containsKey("GMT_ITEM_NO")) {
			master.GMT_ITEM_NO = params.get("GMT_ITEM_NO") != null ? ParserUtils.getLong(params, "GMT_ITEM_NO") : null;
		}
		if (params.containsKey("GMT_TYPE")) {
			master.GMT_TYPE = params.get("GMT_TYPE") != null ? ParserUtils.getString(params, "GMT_TYPE") : null;
		}
		if (params.containsKey("HOURLY_PROD")) {
			master.HOURLY_PROD = params.get("HOURLY_PROD") != null ? ParserUtils.getLong(params, "HOURLY_PROD") : null;
		}
		if (params.containsKey("IF_NOT_SYNC")) {
			master.IF_NOT_SYNC = params.get("IF_NOT_SYNC") != null ? ParserUtils.getLong(params, "IF_NOT_SYNC") : null;
		}
		if (params.containsKey("LC_BASIS")) {
			master.LC_BASIS = params.get("LC_BASIS") != null ? ParserUtils.getString(params, "LC_BASIS") : null;
		}
		if (params.containsKey("LC_UNIT_PRICE")) {
			master.LC_UNIT_PRICE = params.get("LC_UNIT_PRICE") != null ? ParserUtils.getDouble(params, "LC_UNIT_PRICE")
					: null;
		}
		if (params.containsKey("LC_UNIT_PRICE_TYPE")) {
			master.LC_UNIT_PRICE_TYPE = params.get("LC_UNIT_PRICE_TYPE") != null
					? ParserUtils.getString(params, "LC_UNIT_PRICE_TYPE")
					: null;
		}
		if (params.containsKey("LOCALAGENT_NO")) {
			master.LOCALAGENT_NO = params.get("LOCALAGENT_NO") != null ? ParserUtils.getLong(params, "LOCALAGENT_NO")
					: null;
		}
		if (params.containsKey("MERCHAN_USER_NO")) {
			master.MERCHAN_USER_NO = params.get("MERCHAN_USER_NO") != null
					? ParserUtils.getLong(params, "MERCHAN_USER_NO")
					: null;
		}
		if (params.containsKey("MIN_QTY_PER_CARTON")) {
			master.MIN_QTY_PER_CARTON = params.get("MIN_QTY_PER_CARTON") != null
					? ParserUtils.getLong(params, "MIN_QTY_PER_CARTON")
					: null;
		}
		if (params.containsKey("ORDERGROUP_NO")) {
			master.ORDERGROUP_NO = params.get("ORDERGROUP_NO") != null ? ParserUtils.getLong(params, "ORDERGROUP_NO")
					: null;
		}
//        if (params.containsKey("ORDERPI_NO")) {
//            master.ORDERPI_NO = params.get("ORDERPI_NO") != null ? ParserUtils.getLong(params, "ORDERPI_NO") : null;
//        }
		if (params.containsKey("ORDER_BASIS")) {
			master.ORDER_BASIS = params.get("ORDER_BASIS") != null ? ParserUtils.getString(params, "ORDER_BASIS")
					: null;
		}
		if (params.containsKey("ORDER_DATE")) {
			master.ORDER_DATE = params.get("ORDER_DATE") != null ? ParserUtils.getDate(params, "ORDER_DATE") : null;
		}
		if (params.containsKey("ORDER_NO")) {
			master.ORDER_NO = params.get("ORDER_NO") != null ? ParserUtils.getLong(params, "ORDER_NO") : null;
		}
		if (params.containsKey("ORDER_SOURCE_TYPE")) {
			master.ORDER_SOURCE_TYPE = params.get("ORDER_SOURCE_TYPE") != null
					? ParserUtils.getLong(params, "ORDER_SOURCE_TYPE")
					: null;
		}
		if (params.containsKey("ORDER_TYPE")) {
			master.ORDER_TYPE = params.get("ORDER_TYPE") != null ? ParserUtils.getString(params, "ORDER_TYPE") : null;
		}
		if (params.containsKey("OUR_REF_NO")) {
			master.OUR_REF_NO = params.get("OUR_REF_NO") != null ? ParserUtils.getLong(params, "OUR_REF_NO") : null;
		}
		if (params.containsKey("PACK_NO")) {
			master.PACK_NO = params.get("PACK_NO") != null ? ParserUtils.getLong(params, "PACK_NO") : null;
		}
		if (params.containsKey("PAYMENTTERM_NO")) {
			master.PAYMENTTERM_NO = params.get("PAYMENTTERM_NO") != null ? ParserUtils.getLong(params, "PAYMENTTERM_NO")
					: null;
		}
		if (params.containsKey("PER_CTN_YARN_QTY")) {
			master.PER_CTN_YARN_QTY = params.get("PER_CTN_YARN_QTY") != null
					? ParserUtils.getLong(params, "PER_CTN_YARN_QTY")
					: null;
		}
		if (params.containsKey("PROCESS_TYPE")) {
			master.PROCESS_TYPE = params.get("PROCESS_TYPE") != null ? ParserUtils.getString(params, "PROCESS_TYPE")
					: null;
		}
		if (params.containsKey("PROD_COST_LINE_PCT")) {
			master.PROD_COST_LINE_PCT = params.get("PROD_COST_LINE_PCT") != null
					? ParserUtils.getLong(params, "PROD_COST_LINE_PCT")
					: null;
		}
		if (params.containsKey("PROD_EFFICIENCY")) {
			master.PROD_EFFICIENCY = params.get("PROD_EFFICIENCY") != null
					? ParserUtils.getDouble(params, "PROD_EFFICIENCY")
					: null;
		}
		if (params.containsKey("PROD_LEAD_DAY")) {
			master.PROD_LEAD_DAY = params.get("PROD_LEAD_DAY") != null ? ParserUtils.getLong(params, "PROD_LEAD_DAY")
					: null;
		}
		if (params.containsKey("QTN_NO")) {
			master.QTN_NO = params.get("QTN_NO") != null ? ParserUtils.getLong(params, "QTN_NO") : null;
		}
		if (params.containsKey("QTY_UNIT")) {
			master.QTY_UNIT = params.get("QTY_UNIT") != null ? ParserUtils.getLong(params, "QTY_UNIT") : null;
		}
		if (params.containsKey("QUANTITY")) {
			master.QUANTITY = params.get("QUANTITY") != null ? ParserUtils.getLong(params, "QUANTITY") : null;
		}
		if (params.containsKey("RATE")) {
			master.RATE = params.get("RATE") != null ? ParserUtils.getDouble(params, "RATE") : null;
		}
		if (params.containsKey("RATE_TYPE")) {
			master.RATE_TYPE = params.get("RATE_TYPE") != null ? ParserUtils.getString(params, "RATE_TYPE") : null;
		}
		if (params.containsKey("RATE_UNIT")) {
			master.RATE_UNIT = params.get("RATE_UNIT") != null ? ParserUtils.getLong(params, "RATE_UNIT") : null;
		}
		if (params.containsKey("RATIO_TYPE")) {
			master.RATIO_TYPE = params.get("RATIO_TYPE") != null ? ParserUtils.getString(params, "RATIO_TYPE") : null;
		}
		if (params.containsKey("REF_ORDER_NO")) {
			master.REF_ORDER_NO = params.get("REF_ORDER_NO") != null ? ParserUtils.getLong(params, "REF_ORDER_NO")
					: null;
		}
		if (params.containsKey("SAM")) {
			master.SAM = params.get("SAM") != null ? ParserUtils.getDouble(params, "SAM") : null;
		}
		if (params.containsKey("SEASON_CODE")) {
			master.SEASON_CODE = params.get("SEASON_CODE") != null ? ParserUtils.getString(params, "SEASON_CODE")
					: null;
		}
		if (params.containsKey("SPECAL_COMM_AMT")) {
			master.SPECAL_COMM_AMT = params.get("SPECAL_COMM_AMT") != null
					? ParserUtils.getDouble(params, "SPECAL_COMM_AMT")
					: null;
		}
		if (params.containsKey("SPECAL_COMM_PC")) {
			master.SPECAL_COMM_PC = params.get("SPECAL_COMM_PC") != null
					? ParserUtils.getDouble(params, "SPECAL_COMM_PC")
					: null;
		}
		if (params.containsKey("SPECIAL_NOTE")) {
			master.SPECIAL_NOTE = params.get("SPECIAL_NOTE") != null ? ParserUtils.getString(params, "SPECIAL_NOTE")
					: null;
		}
		if (params.containsKey("SS_CREATED_ON")) {
			master.SS_CREATED_ON = params.get("SS_CREATED_ON") != null ? ParserUtils.getString(params, "SS_CREATED_ON")
					: null;
		}
		if (params.containsKey("SS_CREATOR")) {
			master.SS_CREATOR = params.get("SS_CREATOR") != null ? ParserUtils.getLong(params, "SS_CREATOR") : null;
		}
//        if (params.containsKey("SS_IS_DELETED")) {
//            master.SS_IS_DELETED = params.get("SS_IS_DELETED") != null ? ParserUtils.getLong(params, "SS_IS_DELETED") : null;
//        }
//        if (params.containsKey("SS_IS_UPLOADED")) {
//            master.SS_IS_UPLOADED = params.get("SS_IS_UPLOADED") != null ? ParserUtils.getLong(params, "SS_IS_UPLOADED") : null;
//        }
		if (params.containsKey("SS_MODIFIED_ON")) {
			master.SS_MODIFIED_ON = params.get("SS_MODIFIED_ON") != null
					? ParserUtils.getString(params, "SS_MODIFIED_ON")
					: null;
		}
		if (params.containsKey("SS_MODIFIER")) {
			master.SS_MODIFIER = params.get("SS_MODIFIER") != null ? ParserUtils.getLong(params, "SS_MODIFIER") : null;
		}
		if (params.containsKey("SS_OG_NO")) {
			master.SS_OG_NO = params.get("SS_OG_NO") != null ? ParserUtils.getLong(params, "SS_OG_NO") : null;
		}
//        if (params.containsKey("SS_UPLOADED_ON")) {
//            master.SS_UPLOADED_ON = params.get("SS_UPLOADED_ON") != null ? ParserUtils.getString(params, "SS_UPLOADED_ON") : null;
//        }

		if (params.containsKey("ORDERPI_NO")) {
			master.ORDERPI_NO = params.get("ORDERPI_NO") != null ? ParserUtils.getLong(params, "ORDERPI_NO") : null;
		}

		if (params.containsKey("STYLEVERSION_NO")) {
			master.STYLEVERSION_NO = params.get("STYLEVERSION_NO") != null
					? ParserUtils.getLong(params, "STYLEVERSION_NO")
					: null;
		}
		if (params.containsKey("TOP_BOTTOM")) {
			master.TOP_BOTTOM = params.get("TOP_BOTTOM") != null ? ParserUtils.getString(params, "TOP_BOTTOM") : null;
		}
		if (params.containsKey("YARN_CONSUM_OPT")) {
			master.YARN_CONSUM_OPT = params.get("YARN_CONSUM_OPT") != null
					? ParserUtils.getString(params, "YARN_CONSUM_OPT")
					: null;
		}
		if (params.containsKey("YEAR")) {
			master.YEAR = params.get("YEAR") != null ? ParserUtils.getLong(params, "YEAR") : null;
		}

		if (params.containsKey("GR_ORDERDTL")) {

			master.GR_ORDERDTL = new ArrayList<>();
			ObjectMapper mapper = new ObjectMapper();
			mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

			for (Map<String, Object> grOrderDtl : grOrderDtls) {
				GrOrderdtl orderdtl = null;
				if (ParserUtils.getLong(grOrderDtl, "ORDERDTL_NO") != null
						&& ParserUtils.getLong(grOrderDtl, "SQL_STATE") == 2) {
					Optional<GrOrderdtl> dtlLocationOpt = grOrderdtlRepo
							.findById(ParserUtils.getLong(grOrderDtl, "ORDERDTL_NO"));
					if (dtlLocationOpt.isPresent()) {
						orderdtl = dtlLocationOpt.get();
					}

					if (grOrderDtl.containsKey("ASSORT_STATUS")) {
						orderdtl.ASSORT_STATUS = grOrderDtl.get("ASSORT_STATUS") != null
								? ParserUtils.getString(grOrderDtl, "ASSORT_STATUS")
								: null;
					}
					if (grOrderDtl.containsKey("BUYER_LOT")) {
						orderdtl.BUYER_LOT = grOrderDtl.get("BUYER_LOT") != null
								? ParserUtils.getString(grOrderDtl, "BUYER_LOT")
								: null;
					}
					if (grOrderDtl.containsKey("CENTER_PLAN_DATE")) {
						orderdtl.CENTER_PLAN_DATE = grOrderDtl.get("CENTER_PLAN_DATE") != null
								? ParserUtils.getDate(grOrderDtl, "CENTER_PLAN_DATE")
								: null;
					}
					if (grOrderDtl.containsKey("COMPANY_NO")) {
						orderdtl.COMPANY_NO = grOrderDtl.get("COMPANY_NO") != null
								? ParserUtils.getLong(grOrderDtl, "COMPANY_NO")
								: null;
					}
					if (grOrderDtl.containsKey("CONTRACT_NO")) {
						orderdtl.CONTRACT_NO = grOrderDtl.get("CONTRACT_NO") != null
								? ParserUtils.getLong(grOrderDtl, "CONTRACT_NO")
								: null;
					}
					if (grOrderDtl.containsKey("DELMODE_NO")) {
						orderdtl.DELMODE_NO = grOrderDtl.get("DELMODE_NO") != null
								? ParserUtils.getLong(grOrderDtl, "DELMODE_NO")
								: null;
					}
					if (grOrderDtl.containsKey("DEL_DATE")) {
						orderdtl.DEL_DATE = grOrderDtl.get("DEL_DATE") != null
								? ParserUtils.getDate(grOrderDtl, "DEL_DATE")
								: null;
					}
					if (grOrderDtl.containsKey("DEST_COUNTRY_NO")) {
						orderdtl.DEST_COUNTRY_NO = grOrderDtl.get("DEST_COUNTRY_NO") != null
								? ParserUtils.getString(grOrderDtl, "DEST_COUNTRY_NO")
								: null;
					}
					if (grOrderDtl.containsKey("FAB_OPT")) {
						orderdtl.FAB_OPT = grOrderDtl.get("FAB_OPT") != null
								? ParserUtils.getLong(grOrderDtl, "FAB_OPT")
								: null;
					}
					if (grOrderDtl.containsKey("LOT")) {
						orderdtl.LOT = grOrderDtl.get("LOT") != null ? ParserUtils.getLong(grOrderDtl, "LOT") : null;
					}
					if (grOrderDtl.containsKey("MFG_SUPPLIER_NO")) {
						orderdtl.MFG_SUPPLIER_NO = grOrderDtl.get("MFG_SUPPLIER_NO") != null
								? ParserUtils.getLong(grOrderDtl, "MFG_SUPPLIER_NO")
								: null;
					}
					if (grOrderDtl.containsKey("NOTE")) {
						orderdtl.NOTE = grOrderDtl.get("NOTE") != null ? ParserUtils.getString(grOrderDtl, "NOTE")
								: null;
					}
					if (grOrderDtl.containsKey("NO_OF_COLOR")) {
						orderdtl.NO_OF_COLOR = grOrderDtl.get("NO_OF_COLOR") != null
								? ParserUtils.getLong(grOrderDtl, "NO_OF_COLOR")
								: null;
					}
					if (grOrderDtl.containsKey("ORDERDTL_NO")) {
						orderdtl.ORDERDTL_NO = grOrderDtl.get("ORDERDTL_NO") != null
								? ParserUtils.getLong(grOrderDtl, "ORDERDTL_NO")
								: null;
					}
//                    if (grOrderDtl.containsKey("ORDERPO_NO")) {
//                        orderdtl.ORDERPO_NO = grOrderDtl.get("ORDERPO_NO") != null ? ParserUtils.getLong(grOrderDtl, "ORDERPO_NO") : null;
//                    }
					if (grOrderDtl.containsKey("ORDER_NO")) {
						orderdtl.ORDER_NO = grOrderDtl.get("ORDER_NO") != null
								? ParserUtils.getLong(grOrderDtl, "ORDER_NO")
								: null;
					}
					if (grOrderDtl.containsKey("PCD")) {
						orderdtl.PCD = grOrderDtl.get("PCD") != null ? ParserUtils.getDate(grOrderDtl, "PCD") : null;
					}
					if (grOrderDtl.containsKey("PLAN_COMPANY_NO")) {
						orderdtl.PLAN_COMPANY_NO = grOrderDtl.get("PLAN_COMPANY_NO") != null
								? ParserUtils.getLong(grOrderDtl, "PLAN_COMPANY_NO")
								: null;
					}
					if (grOrderDtl.containsKey("PORT_NO")) {
						orderdtl.PORT_NO = grOrderDtl.get("PORT_NO") != null
								? ParserUtils.getLong(grOrderDtl, "PORT_NO")
								: null;
					}
					if (grOrderDtl.containsKey("PO_DESC")) {
						orderdtl.PO_DESC = grOrderDtl.get("PO_DESC") != null
								? ParserUtils.getString(grOrderDtl, "PO_DESC")
								: null;
					}
					if (grOrderDtl.containsKey("PO_NO")) {
						orderdtl.PO_NO = grOrderDtl.get("PO_NO") != null ? ParserUtils.getString(grOrderDtl, "PO_NO")
								: null;
					}
					if (grOrderDtl.containsKey("PO_QTY")) {
						orderdtl.PO_QTY = grOrderDtl.get("PO_QTY") != null ? ParserUtils.getLong(grOrderDtl, "PO_QTY")
								: null;
					}
					if (grOrderDtl.containsKey("PO_RATE")) {
						orderdtl.PO_RATE = grOrderDtl.get("PO_RATE") != null
								? ParserUtils.getDouble(grOrderDtl, "PO_RATE")
								: null;
					}
					if (grOrderDtl.containsKey("PO_RECEIVED_DATE")) {
						orderdtl.PO_RECEIVED_DATE = grOrderDtl.get("PO_RECEIVED_DATE") != null
								? ParserUtils.getDate(grOrderDtl, "PO_RECEIVED_DATE")
								: null;
					}
					if (grOrderDtl.containsKey("PO_STATUS")) {
						orderdtl.PO_STATUS = grOrderDtl.get("PO_STATUS") != null
								? ParserUtils.getLong(grOrderDtl, "PO_STATUS")
								: null;
					}
					if (grOrderDtl.containsKey("PO_VALUE")) {
						orderdtl.PO_VALUE = grOrderDtl.get("PO_VALUE") != null
								? ParserUtils.getLong(grOrderDtl, "PO_VALUE")
								: null;
					}
					if (grOrderDtl.containsKey("PROJECTIONDTL_NO")) {
						orderdtl.PROJECTIONDTL_NO = grOrderDtl.get("PROJECTIONDTL_NO") != null
								? ParserUtils.getLong(grOrderDtl, "PROJECTIONDTL_NO")
								: null;
					}
					if (grOrderDtl.containsKey("QTY_UNIT")) {
						orderdtl.QTY_UNIT = grOrderDtl.get("QTY_UNIT") != null
								? ParserUtils.getLong(grOrderDtl, "QTY_UNIT")
								: null;
					}
					if (grOrderDtl.containsKey("REF_ORDERDTL_NO")) {
						orderdtl.REF_ORDERDTL_NO = grOrderDtl.get("REF_ORDERDTL_NO") != null
								? ParserUtils.getLong(grOrderDtl, "REF_ORDERDTL_NO")
								: null;
					}
					if (grOrderDtl.containsKey("R_1")) {
						orderdtl.R_1 = grOrderDtl.get("R_1") != null ? ParserUtils.getString(grOrderDtl, "R_1") : null;
					}
					if (grOrderDtl.containsKey("R_10")) {
						orderdtl.R_10 = grOrderDtl.get("R_10") != null ? ParserUtils.getString(grOrderDtl, "R_10")
								: null;
					}
					if (grOrderDtl.containsKey("R_100")) {
						orderdtl.R_100 = grOrderDtl.get("R_100") != null ? ParserUtils.getString(grOrderDtl, "R_100")
								: null;
					}
					if (grOrderDtl.containsKey("R_101")) {
						orderdtl.R_101 = grOrderDtl.get("R_101") != null ? ParserUtils.getString(grOrderDtl, "R_101")
								: null;
					}
					if (grOrderDtl.containsKey("R_102")) {
						orderdtl.R_102 = grOrderDtl.get("R_102") != null ? ParserUtils.getString(grOrderDtl, "R_102")
								: null;
					}
					if (grOrderDtl.containsKey("R_103")) {
						orderdtl.R_103 = grOrderDtl.get("R_103") != null ? ParserUtils.getString(grOrderDtl, "R_103")
								: null;
					}
					if (grOrderDtl.containsKey("R_104")) {
						orderdtl.R_104 = grOrderDtl.get("R_104") != null ? ParserUtils.getString(grOrderDtl, "R_104")
								: null;
					}
					if (grOrderDtl.containsKey("R_105")) {
						orderdtl.R_105 = grOrderDtl.get("R_105") != null ? ParserUtils.getString(grOrderDtl, "R_105")
								: null;
					}
					if (grOrderDtl.containsKey("R_106")) {
						orderdtl.R_106 = grOrderDtl.get("R_106") != null ? ParserUtils.getString(grOrderDtl, "R_106")
								: null;
					}
					if (grOrderDtl.containsKey("R_107")) {
						orderdtl.R_107 = grOrderDtl.get("R_107") != null ? ParserUtils.getString(grOrderDtl, "R_107")
								: null;
					}
					if (grOrderDtl.containsKey("R_108")) {
						orderdtl.R_108 = grOrderDtl.get("R_108") != null ? ParserUtils.getString(grOrderDtl, "R_108")
								: null;
					}
					if (grOrderDtl.containsKey("R_109")) {
						orderdtl.R_109 = grOrderDtl.get("R_109") != null ? ParserUtils.getString(grOrderDtl, "R_109")
								: null;
					}
					if (grOrderDtl.containsKey("R_11")) {
						orderdtl.R_11 = grOrderDtl.get("R_11") != null ? ParserUtils.getString(grOrderDtl, "R_11")
								: null;
					}
					if (grOrderDtl.containsKey("R_110")) {
						orderdtl.R_110 = grOrderDtl.get("R_110") != null ? ParserUtils.getString(grOrderDtl, "R_110")
								: null;
					}
					if (grOrderDtl.containsKey("R_111")) {
						orderdtl.R_111 = grOrderDtl.get("R_111") != null ? ParserUtils.getString(grOrderDtl, "R_111")
								: null;
					}
					if (grOrderDtl.containsKey("R_112")) {
						orderdtl.R_112 = grOrderDtl.get("R_112") != null ? ParserUtils.getString(grOrderDtl, "R_112")
								: null;
					}
					if (grOrderDtl.containsKey("R_113")) {
						orderdtl.R_113 = grOrderDtl.get("R_113") != null ? ParserUtils.getString(grOrderDtl, "R_113")
								: null;
					}
					if (grOrderDtl.containsKey("R_114")) {
						orderdtl.R_114 = grOrderDtl.get("R_114") != null ? ParserUtils.getString(grOrderDtl, "R_114")
								: null;
					}
					if (grOrderDtl.containsKey("R_115")) {
						orderdtl.R_115 = grOrderDtl.get("R_115") != null ? ParserUtils.getString(grOrderDtl, "R_115")
								: null;
					}
					if (grOrderDtl.containsKey("R_116")) {
						orderdtl.R_116 = grOrderDtl.get("R_116") != null ? ParserUtils.getString(grOrderDtl, "R_116")
								: null;
					}
					if (grOrderDtl.containsKey("R_117")) {
						orderdtl.R_117 = grOrderDtl.get("R_117") != null ? ParserUtils.getString(grOrderDtl, "R_117")
								: null;
					}
					if (grOrderDtl.containsKey("R_118")) {
						orderdtl.R_118 = grOrderDtl.get("R_118") != null ? ParserUtils.getString(grOrderDtl, "R_118")
								: null;
					}
					if (grOrderDtl.containsKey("R_119")) {
						orderdtl.R_119 = grOrderDtl.get("R_119") != null ? ParserUtils.getString(grOrderDtl, "R_119")
								: null;
					}
					if (grOrderDtl.containsKey("R_12")) {
						orderdtl.R_12 = grOrderDtl.get("R_12") != null ? ParserUtils.getString(grOrderDtl, "R_12")
								: null;
					}
					if (grOrderDtl.containsKey("R_120")) {
						orderdtl.R_120 = grOrderDtl.get("R_120") != null ? ParserUtils.getString(grOrderDtl, "R_120")
								: null;
					}
					if (grOrderDtl.containsKey("R_121")) {
						orderdtl.R_121 = grOrderDtl.get("R_121") != null ? ParserUtils.getString(grOrderDtl, "R_121")
								: null;
					}
					if (grOrderDtl.containsKey("R_122")) {
						orderdtl.R_122 = grOrderDtl.get("R_122") != null ? ParserUtils.getString(grOrderDtl, "R_122")
								: null;
					}
					if (grOrderDtl.containsKey("R_123")) {
						orderdtl.R_123 = grOrderDtl.get("R_123") != null ? ParserUtils.getString(grOrderDtl, "R_123")
								: null;
					}
					if (grOrderDtl.containsKey("R_124")) {
						orderdtl.R_124 = grOrderDtl.get("R_124") != null ? ParserUtils.getString(grOrderDtl, "R_124")
								: null;
					}
					if (grOrderDtl.containsKey("R_125")) {
						orderdtl.R_125 = grOrderDtl.get("R_125") != null ? ParserUtils.getString(grOrderDtl, "R_125")
								: null;
					}
					if (grOrderDtl.containsKey("R_126")) {
						orderdtl.R_126 = grOrderDtl.get("R_126") != null ? ParserUtils.getString(grOrderDtl, "R_126")
								: null;
					}
					if (grOrderDtl.containsKey("R_127")) {
						orderdtl.R_127 = grOrderDtl.get("R_127") != null ? ParserUtils.getString(grOrderDtl, "R_127")
								: null;
					}
					if (grOrderDtl.containsKey("R_128")) {
						orderdtl.R_128 = grOrderDtl.get("R_128") != null ? ParserUtils.getString(grOrderDtl, "R_128")
								: null;
					}
					if (grOrderDtl.containsKey("R_129")) {
						orderdtl.R_129 = grOrderDtl.get("R_129") != null ? ParserUtils.getString(grOrderDtl, "R_129")
								: null;
					}
					if (grOrderDtl.containsKey("R_13")) {
						orderdtl.R_13 = grOrderDtl.get("R_13") != null ? ParserUtils.getString(grOrderDtl, "R_13")
								: null;
					}
					if (grOrderDtl.containsKey("R_130")) {
						orderdtl.R_130 = grOrderDtl.get("R_130") != null ? ParserUtils.getString(grOrderDtl, "R_130")
								: null;
					}
					if (grOrderDtl.containsKey("R_131")) {
						orderdtl.R_131 = grOrderDtl.get("R_131") != null ? ParserUtils.getString(grOrderDtl, "R_131")
								: null;
					}
					if (grOrderDtl.containsKey("R_132")) {
						orderdtl.R_132 = grOrderDtl.get("R_132") != null ? ParserUtils.getString(grOrderDtl, "R_132")
								: null;
					}
					if (grOrderDtl.containsKey("R_133")) {
						orderdtl.R_133 = grOrderDtl.get("R_133") != null ? ParserUtils.getString(grOrderDtl, "R_133")
								: null;
					}
					if (grOrderDtl.containsKey("R_134")) {
						orderdtl.R_134 = grOrderDtl.get("R_134") != null ? ParserUtils.getString(grOrderDtl, "R_134")
								: null;
					}
					if (grOrderDtl.containsKey("R_135")) {
						orderdtl.R_135 = grOrderDtl.get("R_135") != null ? ParserUtils.getString(grOrderDtl, "R_135")
								: null;
					}
					if (grOrderDtl.containsKey("R_136")) {
						orderdtl.R_136 = grOrderDtl.get("R_136") != null ? ParserUtils.getString(grOrderDtl, "R_136")
								: null;
					}
					if (grOrderDtl.containsKey("R_137")) {
						orderdtl.R_137 = grOrderDtl.get("R_137") != null ? ParserUtils.getString(grOrderDtl, "R_137")
								: null;
					}
					if (grOrderDtl.containsKey("R_138")) {
						orderdtl.R_138 = grOrderDtl.get("R_138") != null ? ParserUtils.getString(grOrderDtl, "R_138")
								: null;
					}
					if (grOrderDtl.containsKey("R_139")) {
						orderdtl.R_139 = grOrderDtl.get("R_139") != null ? ParserUtils.getString(grOrderDtl, "R_139")
								: null;
					}
					if (grOrderDtl.containsKey("R_14")) {
						orderdtl.R_14 = grOrderDtl.get("R_14") != null ? ParserUtils.getString(grOrderDtl, "R_14")
								: null;
					}
					if (grOrderDtl.containsKey("R_140")) {
						orderdtl.R_140 = grOrderDtl.get("R_140") != null ? ParserUtils.getString(grOrderDtl, "R_140")
								: null;
					}
					if (grOrderDtl.containsKey("R_141")) {
						orderdtl.R_141 = grOrderDtl.get("R_141") != null ? ParserUtils.getString(grOrderDtl, "R_141")
								: null;
					}
					if (grOrderDtl.containsKey("R_142")) {
						orderdtl.R_142 = grOrderDtl.get("R_142") != null ? ParserUtils.getString(grOrderDtl, "R_142")
								: null;
					}
					if (grOrderDtl.containsKey("R_143")) {
						orderdtl.R_143 = grOrderDtl.get("R_143") != null ? ParserUtils.getString(grOrderDtl, "R_143")
								: null;
					}
					if (grOrderDtl.containsKey("R_144")) {
						orderdtl.R_144 = grOrderDtl.get("R_144") != null ? ParserUtils.getString(grOrderDtl, "R_144")
								: null;
					}
					if (grOrderDtl.containsKey("R_145")) {
						orderdtl.R_145 = grOrderDtl.get("R_145") != null ? ParserUtils.getString(grOrderDtl, "R_145")
								: null;
					}
					if (grOrderDtl.containsKey("R_146")) {
						orderdtl.R_146 = grOrderDtl.get("R_146") != null ? ParserUtils.getString(grOrderDtl, "R_146")
								: null;
					}
					if (grOrderDtl.containsKey("R_147")) {
						orderdtl.R_147 = grOrderDtl.get("R_147") != null ? ParserUtils.getString(grOrderDtl, "R_147")
								: null;
					}
					if (grOrderDtl.containsKey("R_148")) {
						orderdtl.R_148 = grOrderDtl.get("R_148") != null ? ParserUtils.getString(grOrderDtl, "R_148")
								: null;
					}
					if (grOrderDtl.containsKey("R_149")) {
						orderdtl.R_149 = grOrderDtl.get("R_149") != null ? ParserUtils.getString(grOrderDtl, "R_149")
								: null;
					}
					if (grOrderDtl.containsKey("R_15")) {
						orderdtl.R_15 = grOrderDtl.get("R_15") != null ? ParserUtils.getString(grOrderDtl, "R_15")
								: null;
					}
					if (grOrderDtl.containsKey("R_150")) {
						orderdtl.R_150 = grOrderDtl.get("R_150") != null ? ParserUtils.getString(grOrderDtl, "R_150")
								: null;
					}
					if (grOrderDtl.containsKey("R_151")) {
						orderdtl.R_151 = grOrderDtl.get("R_151") != null ? ParserUtils.getString(grOrderDtl, "R_151")
								: null;
					}
					if (grOrderDtl.containsKey("R_152")) {
						orderdtl.R_152 = grOrderDtl.get("R_152") != null ? ParserUtils.getString(grOrderDtl, "R_152")
								: null;
					}
					if (grOrderDtl.containsKey("R_153")) {
						orderdtl.R_153 = grOrderDtl.get("R_153") != null ? ParserUtils.getString(grOrderDtl, "R_153")
								: null;
					}
					if (grOrderDtl.containsKey("R_154")) {
						orderdtl.R_154 = grOrderDtl.get("R_154") != null ? ParserUtils.getString(grOrderDtl, "R_154")
								: null;
					}
					if (grOrderDtl.containsKey("R_155")) {
						orderdtl.R_155 = grOrderDtl.get("R_155") != null ? ParserUtils.getString(grOrderDtl, "R_155")
								: null;
					}
					if (grOrderDtl.containsKey("R_156")) {
						orderdtl.R_156 = grOrderDtl.get("R_156") != null ? ParserUtils.getString(grOrderDtl, "R_156")
								: null;
					}
					if (grOrderDtl.containsKey("R_157")) {
						orderdtl.R_157 = grOrderDtl.get("R_157") != null ? ParserUtils.getString(grOrderDtl, "R_157")
								: null;
					}
					if (grOrderDtl.containsKey("R_158")) {
						orderdtl.R_158 = grOrderDtl.get("R_158") != null ? ParserUtils.getString(grOrderDtl, "R_158")
								: null;
					}
					if (grOrderDtl.containsKey("R_159")) {
						orderdtl.R_159 = grOrderDtl.get("R_159") != null ? ParserUtils.getString(grOrderDtl, "R_159")
								: null;
					}
					if (grOrderDtl.containsKey("R_16")) {
						orderdtl.R_16 = grOrderDtl.get("R_16") != null ? ParserUtils.getString(grOrderDtl, "R_16")
								: null;
					}
					if (grOrderDtl.containsKey("R_160")) {
						orderdtl.R_160 = grOrderDtl.get("R_160") != null ? ParserUtils.getString(grOrderDtl, "R_160")
								: null;
					}
					if (grOrderDtl.containsKey("R_161")) {
						orderdtl.R_161 = grOrderDtl.get("R_161") != null ? ParserUtils.getString(grOrderDtl, "R_161")
								: null;
					}
					if (grOrderDtl.containsKey("R_162")) {
						orderdtl.R_162 = grOrderDtl.get("R_162") != null ? ParserUtils.getString(grOrderDtl, "R_162")
								: null;
					}
					if (grOrderDtl.containsKey("R_163")) {
						orderdtl.R_163 = grOrderDtl.get("R_163") != null ? ParserUtils.getString(grOrderDtl, "R_163")
								: null;
					}
					if (grOrderDtl.containsKey("R_164")) {
						orderdtl.R_164 = grOrderDtl.get("R_164") != null ? ParserUtils.getString(grOrderDtl, "R_164")
								: null;
					}
					if (grOrderDtl.containsKey("R_165")) {
						orderdtl.R_165 = grOrderDtl.get("R_165") != null ? ParserUtils.getString(grOrderDtl, "R_165")
								: null;
					}
					if (grOrderDtl.containsKey("R_166")) {
						orderdtl.R_166 = grOrderDtl.get("R_166") != null ? ParserUtils.getString(grOrderDtl, "R_166")
								: null;
					}
					if (grOrderDtl.containsKey("R_167")) {
						orderdtl.R_167 = grOrderDtl.get("R_167") != null ? ParserUtils.getString(grOrderDtl, "R_167")
								: null;
					}
					if (grOrderDtl.containsKey("R_168")) {
						orderdtl.R_168 = grOrderDtl.get("R_168") != null ? ParserUtils.getString(grOrderDtl, "R_168")
								: null;
					}
					if (grOrderDtl.containsKey("R_169")) {
						orderdtl.R_169 = grOrderDtl.get("R_169") != null ? ParserUtils.getString(grOrderDtl, "R_169")
								: null;
					}
					if (grOrderDtl.containsKey("R_17")) {
						orderdtl.R_17 = grOrderDtl.get("R_17") != null ? ParserUtils.getString(grOrderDtl, "R_17")
								: null;
					}
					if (grOrderDtl.containsKey("R_170")) {
						orderdtl.R_170 = grOrderDtl.get("R_170") != null ? ParserUtils.getString(grOrderDtl, "R_170")
								: null;
					}
					if (grOrderDtl.containsKey("R_171")) {
						orderdtl.R_171 = grOrderDtl.get("R_171") != null ? ParserUtils.getString(grOrderDtl, "R_171")
								: null;
					}
					if (grOrderDtl.containsKey("R_172")) {
						orderdtl.R_172 = grOrderDtl.get("R_172") != null ? ParserUtils.getString(grOrderDtl, "R_172")
								: null;
					}
					if (grOrderDtl.containsKey("R_173")) {
						orderdtl.R_173 = grOrderDtl.get("R_173") != null ? ParserUtils.getString(grOrderDtl, "R_173")
								: null;
					}
					if (grOrderDtl.containsKey("R_174")) {
						orderdtl.R_174 = grOrderDtl.get("R_174") != null ? ParserUtils.getString(grOrderDtl, "R_174")
								: null;
					}
					if (grOrderDtl.containsKey("R_175")) {
						orderdtl.R_175 = grOrderDtl.get("R_175") != null ? ParserUtils.getString(grOrderDtl, "R_175")
								: null;
					}
					if (grOrderDtl.containsKey("R_176")) {
						orderdtl.R_176 = grOrderDtl.get("R_176") != null ? ParserUtils.getString(grOrderDtl, "R_176")
								: null;
					}
					if (grOrderDtl.containsKey("R_177")) {
						orderdtl.R_177 = grOrderDtl.get("R_177") != null ? ParserUtils.getString(grOrderDtl, "R_177")
								: null;
					}
					if (grOrderDtl.containsKey("R_178")) {
						orderdtl.R_178 = grOrderDtl.get("R_178") != null ? ParserUtils.getString(grOrderDtl, "R_178")
								: null;
					}
					if (grOrderDtl.containsKey("R_179")) {
						orderdtl.R_179 = grOrderDtl.get("R_179") != null ? ParserUtils.getString(grOrderDtl, "R_179")
								: null;
					}
					if (grOrderDtl.containsKey("R_18")) {
						orderdtl.R_18 = grOrderDtl.get("R_18") != null ? ParserUtils.getString(grOrderDtl, "R_18")
								: null;
					}
					if (grOrderDtl.containsKey("R_180")) {
						orderdtl.R_180 = grOrderDtl.get("R_180") != null ? ParserUtils.getString(grOrderDtl, "R_180")
								: null;
					}
					if (grOrderDtl.containsKey("R_181")) {
						orderdtl.R_181 = grOrderDtl.get("R_181") != null ? ParserUtils.getString(grOrderDtl, "R_181")
								: null;
					}
					if (grOrderDtl.containsKey("R_182")) {
						orderdtl.R_182 = grOrderDtl.get("R_182") != null ? ParserUtils.getString(grOrderDtl, "R_182")
								: null;
					}
					if (grOrderDtl.containsKey("R_183")) {
						orderdtl.R_183 = grOrderDtl.get("R_183") != null ? ParserUtils.getString(grOrderDtl, "R_183")
								: null;
					}
					if (grOrderDtl.containsKey("R_184")) {
						orderdtl.R_184 = grOrderDtl.get("R_184") != null ? ParserUtils.getString(grOrderDtl, "R_184")
								: null;
					}
					if (grOrderDtl.containsKey("R_185")) {
						orderdtl.R_185 = grOrderDtl.get("R_185") != null ? ParserUtils.getString(grOrderDtl, "R_185")
								: null;
					}
					if (grOrderDtl.containsKey("R_186")) {
						orderdtl.R_186 = grOrderDtl.get("R_186") != null ? ParserUtils.getString(grOrderDtl, "R_186")
								: null;
					}
					if (grOrderDtl.containsKey("R_187")) {
						orderdtl.R_187 = grOrderDtl.get("R_187") != null ? ParserUtils.getString(grOrderDtl, "R_187")
								: null;
					}
					if (grOrderDtl.containsKey("R_188")) {
						orderdtl.R_188 = grOrderDtl.get("R_188") != null ? ParserUtils.getString(grOrderDtl, "R_188")
								: null;
					}
					if (grOrderDtl.containsKey("R_189")) {
						orderdtl.R_189 = grOrderDtl.get("R_189") != null ? ParserUtils.getString(grOrderDtl, "R_189")
								: null;
					}
					if (grOrderDtl.containsKey("R_19")) {
						orderdtl.R_19 = grOrderDtl.get("R_19") != null ? ParserUtils.getString(grOrderDtl, "R_19")
								: null;
					}
					if (grOrderDtl.containsKey("R_190")) {
						orderdtl.R_190 = grOrderDtl.get("R_190") != null ? ParserUtils.getString(grOrderDtl, "R_190")
								: null;
					}
					if (grOrderDtl.containsKey("R_191")) {
						orderdtl.R_191 = grOrderDtl.get("R_191") != null ? ParserUtils.getString(grOrderDtl, "R_191")
								: null;
					}
					if (grOrderDtl.containsKey("R_192")) {
						orderdtl.R_192 = grOrderDtl.get("R_192") != null ? ParserUtils.getString(grOrderDtl, "R_192")
								: null;
					}
					if (grOrderDtl.containsKey("R_193")) {
						orderdtl.R_193 = grOrderDtl.get("R_193") != null ? ParserUtils.getString(grOrderDtl, "R_193")
								: null;
					}
					if (grOrderDtl.containsKey("R_194")) {
						orderdtl.R_194 = grOrderDtl.get("R_194") != null ? ParserUtils.getString(grOrderDtl, "R_194")
								: null;
					}
					if (grOrderDtl.containsKey("R_195")) {
						orderdtl.R_195 = grOrderDtl.get("R_195") != null ? ParserUtils.getString(grOrderDtl, "R_195")
								: null;
					}
					if (grOrderDtl.containsKey("R_196")) {
						orderdtl.R_196 = grOrderDtl.get("R_196") != null ? ParserUtils.getString(grOrderDtl, "R_196")
								: null;
					}
					if (grOrderDtl.containsKey("R_197")) {
						orderdtl.R_197 = grOrderDtl.get("R_197") != null ? ParserUtils.getString(grOrderDtl, "R_197")
								: null;
					}
					if (grOrderDtl.containsKey("R_198")) {
						orderdtl.R_198 = grOrderDtl.get("R_198") != null ? ParserUtils.getString(grOrderDtl, "R_198")
								: null;
					}
					if (grOrderDtl.containsKey("R_199")) {
						orderdtl.R_199 = grOrderDtl.get("R_199") != null ? ParserUtils.getString(grOrderDtl, "R_199")
								: null;
					}
					if (grOrderDtl.containsKey("R_2")) {
						orderdtl.R_2 = grOrderDtl.get("R_2") != null ? ParserUtils.getString(grOrderDtl, "R_2") : null;
					}
					if (grOrderDtl.containsKey("R_20")) {
						orderdtl.R_20 = grOrderDtl.get("R_20") != null ? ParserUtils.getString(grOrderDtl, "R_20")
								: null;
					}
					if (grOrderDtl.containsKey("R_200")) {
						orderdtl.R_200 = grOrderDtl.get("R_200") != null ? ParserUtils.getString(grOrderDtl, "R_200")
								: null;
					}
					if (grOrderDtl.containsKey("R_21")) {
						orderdtl.R_21 = grOrderDtl.get("R_21") != null ? ParserUtils.getString(grOrderDtl, "R_21")
								: null;
					}
					if (grOrderDtl.containsKey("R_22")) {
						orderdtl.R_22 = grOrderDtl.get("R_22") != null ? ParserUtils.getString(grOrderDtl, "R_22")
								: null;
					}
					if (grOrderDtl.containsKey("R_23")) {
						orderdtl.R_23 = grOrderDtl.get("R_23") != null ? ParserUtils.getString(grOrderDtl, "R_23")
								: null;
					}
					if (grOrderDtl.containsKey("R_24")) {
						orderdtl.R_24 = grOrderDtl.get("R_24") != null ? ParserUtils.getString(grOrderDtl, "R_24")
								: null;
					}
					if (grOrderDtl.containsKey("R_25")) {
						orderdtl.R_25 = grOrderDtl.get("R_25") != null ? ParserUtils.getString(grOrderDtl, "R_25")
								: null;
					}
					if (grOrderDtl.containsKey("R_26")) {
						orderdtl.R_26 = grOrderDtl.get("R_26") != null ? ParserUtils.getString(grOrderDtl, "R_26")
								: null;
					}
					if (grOrderDtl.containsKey("R_27")) {
						orderdtl.R_27 = grOrderDtl.get("R_27") != null ? ParserUtils.getString(grOrderDtl, "R_27")
								: null;
					}
					if (grOrderDtl.containsKey("R_28")) {
						orderdtl.R_28 = grOrderDtl.get("R_28") != null ? ParserUtils.getString(grOrderDtl, "R_28")
								: null;
					}
					if (grOrderDtl.containsKey("R_29")) {
						orderdtl.R_29 = grOrderDtl.get("R_29") != null ? ParserUtils.getString(grOrderDtl, "R_29")
								: null;
					}
					if (grOrderDtl.containsKey("R_3")) {
						orderdtl.R_3 = grOrderDtl.get("R_3") != null ? ParserUtils.getString(grOrderDtl, "R_3") : null;
					}
					if (grOrderDtl.containsKey("R_30")) {
						orderdtl.R_30 = grOrderDtl.get("R_30") != null ? ParserUtils.getString(grOrderDtl, "R_30")
								: null;
					}
					if (grOrderDtl.containsKey("R_31")) {
						orderdtl.R_31 = grOrderDtl.get("R_31") != null ? ParserUtils.getString(grOrderDtl, "R_31")
								: null;
					}
					if (grOrderDtl.containsKey("R_32")) {
						orderdtl.R_32 = grOrderDtl.get("R_32") != null ? ParserUtils.getString(grOrderDtl, "R_32")
								: null;
					}
					if (grOrderDtl.containsKey("R_33")) {
						orderdtl.R_33 = grOrderDtl.get("R_33") != null ? ParserUtils.getString(grOrderDtl, "R_33")
								: null;
					}
					if (grOrderDtl.containsKey("R_34")) {
						orderdtl.R_34 = grOrderDtl.get("R_34") != null ? ParserUtils.getString(grOrderDtl, "R_34")
								: null;
					}
					if (grOrderDtl.containsKey("R_35")) {
						orderdtl.R_35 = grOrderDtl.get("R_35") != null ? ParserUtils.getString(grOrderDtl, "R_35")
								: null;
					}
					if (grOrderDtl.containsKey("R_36")) {
						orderdtl.R_36 = grOrderDtl.get("R_36") != null ? ParserUtils.getString(grOrderDtl, "R_36")
								: null;
					}
					if (grOrderDtl.containsKey("R_37")) {
						orderdtl.R_37 = grOrderDtl.get("R_37") != null ? ParserUtils.getString(grOrderDtl, "R_37")
								: null;
					}
					if (grOrderDtl.containsKey("R_38")) {
						orderdtl.R_38 = grOrderDtl.get("R_38") != null ? ParserUtils.getString(grOrderDtl, "R_38")
								: null;
					}
					if (grOrderDtl.containsKey("R_39")) {
						orderdtl.R_39 = grOrderDtl.get("R_39") != null ? ParserUtils.getString(grOrderDtl, "R_39")
								: null;
					}
					if (grOrderDtl.containsKey("R_4")) {
						orderdtl.R_4 = grOrderDtl.get("R_4") != null ? ParserUtils.getString(grOrderDtl, "R_4") : null;
					}
					if (grOrderDtl.containsKey("R_40")) {
						orderdtl.R_40 = grOrderDtl.get("R_40") != null ? ParserUtils.getString(grOrderDtl, "R_40")
								: null;
					}
					if (grOrderDtl.containsKey("R_41")) {
						orderdtl.R_41 = grOrderDtl.get("R_41") != null ? ParserUtils.getString(grOrderDtl, "R_41")
								: null;
					}
					if (grOrderDtl.containsKey("R_42")) {
						orderdtl.R_42 = grOrderDtl.get("R_42") != null ? ParserUtils.getString(grOrderDtl, "R_42")
								: null;
					}
					if (grOrderDtl.containsKey("R_43")) {
						orderdtl.R_43 = grOrderDtl.get("R_43") != null ? ParserUtils.getString(grOrderDtl, "R_43")
								: null;
					}
					if (grOrderDtl.containsKey("R_44")) {
						orderdtl.R_44 = grOrderDtl.get("R_44") != null ? ParserUtils.getString(grOrderDtl, "R_44")
								: null;
					}
					if (grOrderDtl.containsKey("R_45")) {
						orderdtl.R_45 = grOrderDtl.get("R_45") != null ? ParserUtils.getString(grOrderDtl, "R_45")
								: null;
					}
					if (grOrderDtl.containsKey("R_46")) {
						orderdtl.R_46 = grOrderDtl.get("R_46") != null ? ParserUtils.getString(grOrderDtl, "R_46")
								: null;
					}
					if (grOrderDtl.containsKey("R_47")) {
						orderdtl.R_47 = grOrderDtl.get("R_47") != null ? ParserUtils.getString(grOrderDtl, "R_47")
								: null;
					}
					if (grOrderDtl.containsKey("R_48")) {
						orderdtl.R_48 = grOrderDtl.get("R_48") != null ? ParserUtils.getString(grOrderDtl, "R_48")
								: null;
					}
					if (grOrderDtl.containsKey("R_49")) {
						orderdtl.R_49 = grOrderDtl.get("R_49") != null ? ParserUtils.getString(grOrderDtl, "R_49")
								: null;
					}
					if (grOrderDtl.containsKey("R_5")) {
						orderdtl.R_5 = grOrderDtl.get("R_5") != null ? ParserUtils.getString(grOrderDtl, "R_5") : null;
					}
					if (grOrderDtl.containsKey("R_50")) {
						orderdtl.R_50 = grOrderDtl.get("R_50") != null ? ParserUtils.getString(grOrderDtl, "R_50")
								: null;
					}
					if (grOrderDtl.containsKey("R_51")) {
						orderdtl.R_51 = grOrderDtl.get("R_51") != null ? ParserUtils.getString(grOrderDtl, "R_51")
								: null;
					}
					if (grOrderDtl.containsKey("R_52")) {
						orderdtl.R_52 = grOrderDtl.get("R_52") != null ? ParserUtils.getString(grOrderDtl, "R_52")
								: null;
					}
					if (grOrderDtl.containsKey("R_53")) {
						orderdtl.R_53 = grOrderDtl.get("R_53") != null ? ParserUtils.getString(grOrderDtl, "R_53")
								: null;
					}
					if (grOrderDtl.containsKey("R_54")) {
						orderdtl.R_54 = grOrderDtl.get("R_54") != null ? ParserUtils.getString(grOrderDtl, "R_54")
								: null;
					}
					if (grOrderDtl.containsKey("R_55")) {
						orderdtl.R_55 = grOrderDtl.get("R_55") != null ? ParserUtils.getString(grOrderDtl, "R_55")
								: null;
					}
					if (grOrderDtl.containsKey("R_56")) {
						orderdtl.R_56 = grOrderDtl.get("R_56") != null ? ParserUtils.getString(grOrderDtl, "R_56")
								: null;
					}
					if (grOrderDtl.containsKey("R_57")) {
						orderdtl.R_57 = grOrderDtl.get("R_57") != null ? ParserUtils.getString(grOrderDtl, "R_57")
								: null;
					}
					if (grOrderDtl.containsKey("R_58")) {
						orderdtl.R_58 = grOrderDtl.get("R_58") != null ? ParserUtils.getString(grOrderDtl, "R_58")
								: null;
					}
					if (grOrderDtl.containsKey("R_59")) {
						orderdtl.R_59 = grOrderDtl.get("R_59") != null ? ParserUtils.getString(grOrderDtl, "R_59")
								: null;
					}
					if (grOrderDtl.containsKey("R_6")) {
						orderdtl.R_6 = grOrderDtl.get("R_6") != null ? ParserUtils.getString(grOrderDtl, "R_6") : null;
					}
					if (grOrderDtl.containsKey("R_60")) {
						orderdtl.R_60 = grOrderDtl.get("R_60") != null ? ParserUtils.getString(grOrderDtl, "R_60")
								: null;
					}
					if (grOrderDtl.containsKey("R_61")) {
						orderdtl.R_61 = grOrderDtl.get("R_61") != null ? ParserUtils.getString(grOrderDtl, "R_61")
								: null;
					}
					if (grOrderDtl.containsKey("R_62")) {
						orderdtl.R_62 = grOrderDtl.get("R_62") != null ? ParserUtils.getString(grOrderDtl, "R_62")
								: null;
					}
					if (grOrderDtl.containsKey("R_63")) {
						orderdtl.R_63 = grOrderDtl.get("R_63") != null ? ParserUtils.getString(grOrderDtl, "R_63")
								: null;
					}
					if (grOrderDtl.containsKey("R_64")) {
						orderdtl.R_64 = grOrderDtl.get("R_64") != null ? ParserUtils.getString(grOrderDtl, "R_64")
								: null;
					}
					if (grOrderDtl.containsKey("R_65")) {
						orderdtl.R_65 = grOrderDtl.get("R_65") != null ? ParserUtils.getString(grOrderDtl, "R_65")
								: null;
					}
					if (grOrderDtl.containsKey("R_66")) {
						orderdtl.R_66 = grOrderDtl.get("R_66") != null ? ParserUtils.getString(grOrderDtl, "R_66")
								: null;
					}
					if (grOrderDtl.containsKey("R_67")) {
						orderdtl.R_67 = grOrderDtl.get("R_67") != null ? ParserUtils.getString(grOrderDtl, "R_67")
								: null;
					}
					if (grOrderDtl.containsKey("R_68")) {
						orderdtl.R_68 = grOrderDtl.get("R_68") != null ? ParserUtils.getString(grOrderDtl, "R_68")
								: null;
					}
					if (grOrderDtl.containsKey("R_69")) {
						orderdtl.R_69 = grOrderDtl.get("R_69") != null ? ParserUtils.getString(grOrderDtl, "R_69")
								: null;
					}
					if (grOrderDtl.containsKey("R_7")) {
						orderdtl.R_7 = grOrderDtl.get("R_7") != null ? ParserUtils.getString(grOrderDtl, "R_7") : null;
					}
					if (grOrderDtl.containsKey("R_70")) {
						orderdtl.R_70 = grOrderDtl.get("R_70") != null ? ParserUtils.getString(grOrderDtl, "R_70")
								: null;
					}
					if (grOrderDtl.containsKey("R_71")) {
						orderdtl.R_71 = grOrderDtl.get("R_71") != null ? ParserUtils.getString(grOrderDtl, "R_71")
								: null;
					}
					if (grOrderDtl.containsKey("R_72")) {
						orderdtl.R_72 = grOrderDtl.get("R_72") != null ? ParserUtils.getString(grOrderDtl, "R_72")
								: null;
					}
					if (grOrderDtl.containsKey("R_73")) {
						orderdtl.R_73 = grOrderDtl.get("R_73") != null ? ParserUtils.getString(grOrderDtl, "R_73")
								: null;
					}
					if (grOrderDtl.containsKey("R_74")) {
						orderdtl.R_74 = grOrderDtl.get("R_74") != null ? ParserUtils.getString(grOrderDtl, "R_74")
								: null;
					}
					if (grOrderDtl.containsKey("R_75")) {
						orderdtl.R_75 = grOrderDtl.get("R_75") != null ? ParserUtils.getString(grOrderDtl, "R_75")
								: null;
					}
					if (grOrderDtl.containsKey("R_76")) {
						orderdtl.R_76 = grOrderDtl.get("R_76") != null ? ParserUtils.getString(grOrderDtl, "R_76")
								: null;
					}
					if (grOrderDtl.containsKey("R_77")) {
						orderdtl.R_77 = grOrderDtl.get("R_77") != null ? ParserUtils.getString(grOrderDtl, "R_77")
								: null;
					}
					if (grOrderDtl.containsKey("R_78")) {
						orderdtl.R_78 = grOrderDtl.get("R_78") != null ? ParserUtils.getString(grOrderDtl, "R_78")
								: null;
					}
					if (grOrderDtl.containsKey("R_79")) {
						orderdtl.R_79 = grOrderDtl.get("R_79") != null ? ParserUtils.getString(grOrderDtl, "R_79")
								: null;
					}
					if (grOrderDtl.containsKey("R_8")) {
						orderdtl.R_8 = grOrderDtl.get("R_8") != null ? ParserUtils.getString(grOrderDtl, "R_8") : null;
					}
					if (grOrderDtl.containsKey("R_80")) {
						orderdtl.R_80 = grOrderDtl.get("R_80") != null ? ParserUtils.getString(grOrderDtl, "R_80")
								: null;
					}
					if (grOrderDtl.containsKey("R_81")) {
						orderdtl.R_81 = grOrderDtl.get("R_81") != null ? ParserUtils.getString(grOrderDtl, "R_81")
								: null;
					}
					if (grOrderDtl.containsKey("R_82")) {
						orderdtl.R_82 = grOrderDtl.get("R_82") != null ? ParserUtils.getString(grOrderDtl, "R_82")
								: null;
					}
					if (grOrderDtl.containsKey("R_83")) {
						orderdtl.R_83 = grOrderDtl.get("R_83") != null ? ParserUtils.getString(grOrderDtl, "R_83")
								: null;
					}
					if (grOrderDtl.containsKey("R_84")) {
						orderdtl.R_84 = grOrderDtl.get("R_84") != null ? ParserUtils.getString(grOrderDtl, "R_84")
								: null;
					}
					if (grOrderDtl.containsKey("R_85")) {
						orderdtl.R_85 = grOrderDtl.get("R_85") != null ? ParserUtils.getString(grOrderDtl, "R_85")
								: null;
					}
					if (grOrderDtl.containsKey("R_86")) {
						orderdtl.R_86 = grOrderDtl.get("R_86") != null ? ParserUtils.getString(grOrderDtl, "R_86")
								: null;
					}
					if (grOrderDtl.containsKey("R_87")) {
						orderdtl.R_87 = grOrderDtl.get("R_87") != null ? ParserUtils.getString(grOrderDtl, "R_87")
								: null;
					}
					if (grOrderDtl.containsKey("R_88")) {
						orderdtl.R_88 = grOrderDtl.get("R_88") != null ? ParserUtils.getString(grOrderDtl, "R_88")
								: null;
					}
					if (grOrderDtl.containsKey("R_89")) {
						orderdtl.R_89 = grOrderDtl.get("R_89") != null ? ParserUtils.getString(grOrderDtl, "R_89")
								: null;
					}
					if (grOrderDtl.containsKey("R_9")) {
						orderdtl.R_9 = grOrderDtl.get("R_9") != null ? ParserUtils.getString(grOrderDtl, "R_9") : null;
					}
					if (grOrderDtl.containsKey("R_90")) {
						orderdtl.R_90 = grOrderDtl.get("R_90") != null ? ParserUtils.getString(grOrderDtl, "R_90")
								: null;
					}
					if (grOrderDtl.containsKey("R_91")) {
						orderdtl.R_91 = grOrderDtl.get("R_91") != null ? ParserUtils.getString(grOrderDtl, "R_91")
								: null;
					}
					if (grOrderDtl.containsKey("R_92")) {
						orderdtl.R_92 = grOrderDtl.get("R_92") != null ? ParserUtils.getString(grOrderDtl, "R_92")
								: null;
					}
					if (grOrderDtl.containsKey("R_93")) {
						orderdtl.R_93 = grOrderDtl.get("R_93") != null ? ParserUtils.getString(grOrderDtl, "R_93")
								: null;
					}
					if (grOrderDtl.containsKey("R_94")) {
						orderdtl.R_94 = grOrderDtl.get("R_94") != null ? ParserUtils.getString(grOrderDtl, "R_94")
								: null;
					}
					if (grOrderDtl.containsKey("R_95")) {
						orderdtl.R_95 = grOrderDtl.get("R_95") != null ? ParserUtils.getString(grOrderDtl, "R_95")
								: null;
					}
					if (grOrderDtl.containsKey("R_96")) {
						orderdtl.R_96 = grOrderDtl.get("R_96") != null ? ParserUtils.getString(grOrderDtl, "R_96")
								: null;
					}
					if (grOrderDtl.containsKey("R_97")) {
						orderdtl.R_97 = grOrderDtl.get("R_97") != null ? ParserUtils.getString(grOrderDtl, "R_97")
								: null;
					}
					if (grOrderDtl.containsKey("R_98")) {
						orderdtl.R_98 = grOrderDtl.get("R_98") != null ? ParserUtils.getString(grOrderDtl, "R_98")
								: null;
					}
					if (grOrderDtl.containsKey("R_99")) {
						orderdtl.R_99 = grOrderDtl.get("R_99") != null ? ParserUtils.getString(grOrderDtl, "R_99")
								: null;
					}
					if (grOrderDtl.containsKey("SIZE_GRP")) {
						orderdtl.SIZE_GRP = grOrderDtl.get("SIZE_GRP") != null
								? ParserUtils.getString(grOrderDtl, "SIZE_GRP")
								: null;
					}
					if (grOrderDtl.containsKey("SS_CREATED_ON")) {
						orderdtl.SS_CREATED_ON = grOrderDtl.get("SS_CREATED_ON") != null
								? ParserUtils.getString(grOrderDtl, "SS_CREATED_ON")
								: null;
					}
					if (grOrderDtl.containsKey("SS_CREATOR")) {
						orderdtl.SS_CREATOR = grOrderDtl.get("SS_CREATOR") != null
								? ParserUtils.getLong(grOrderDtl, "SS_CREATOR")
								: null;
					}
//                    if (grOrderDtl.containsKey("SS_IS_DELETED")) {
//                        orderdtl.SS_IS_DELETED = grOrderDtl.get("SS_IS_DELETED") != null ? ParserUtils.getLong(grOrderDtl, "SS_IS_DELETED")
//                                : null;
//                    }
//                    if (grOrderDtl.containsKey("SS_IS_UPLOADED")) {
//                        orderdtl.SS_IS_UPLOADED = grOrderDtl.get("SS_IS_UPLOADED") != null ? ParserUtils.getLong(grOrderDtl, "SS_IS_UPLOADED")
//                                : null;
//                    }
					if (grOrderDtl.containsKey("SS_MODIFIED_ON")) {
						orderdtl.SS_MODIFIED_ON = grOrderDtl.get("SS_MODIFIED_ON") != null
								? ParserUtils.getString(grOrderDtl, "SS_MODIFIED_ON")
								: null;
					}
					if (grOrderDtl.containsKey("SS_MODIFIER")) {
						orderdtl.SS_MODIFIER = grOrderDtl.get("SS_MODIFIER") != null
								? ParserUtils.getLong(grOrderDtl, "SS_MODIFIER")
								: null;
					}
					if (grOrderDtl.containsKey("SS_OG_NO")) {
						orderdtl.SS_OG_NO = grOrderDtl.get("SS_OG_NO") != null
								? ParserUtils.getLong(grOrderDtl, "SS_OG_NO")
								: null;
					}
//                    if (grOrderDtl.containsKey("SS_UPLOADED_ON")) {
//                        orderdtl.SS_UPLOADED_ON = grOrderDtl.get("SS_UPLOADED_ON") != null ? ParserUtils.getString(grOrderDtl, "SS_UPLOADED_ON")
//                                : null;
//                    }
					if (grOrderDtl.containsKey("S_1")) {
						orderdtl.S_1 = grOrderDtl.get("S_1") != null ? ParserUtils.getString(grOrderDtl, "S_1") : null;
					}
					if (grOrderDtl.containsKey("S_10")) {
						orderdtl.S_10 = grOrderDtl.get("S_10") != null ? ParserUtils.getString(grOrderDtl, "S_10")
								: null;
					}
					if (grOrderDtl.containsKey("S_100")) {
						orderdtl.S_100 = grOrderDtl.get("S_100") != null ? ParserUtils.getString(grOrderDtl, "S_100")
								: null;
					}
					if (grOrderDtl.containsKey("S_100_NO")) {
						orderdtl.S_100_NO = grOrderDtl.get("S_100_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_100_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_101")) {
						orderdtl.S_101 = grOrderDtl.get("S_101") != null ? ParserUtils.getString(grOrderDtl, "S_101")
								: null;
					}
					if (grOrderDtl.containsKey("S_101_NO")) {
						orderdtl.S_101_NO = grOrderDtl.get("S_101_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_101_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_102")) {
						orderdtl.S_102 = grOrderDtl.get("S_102") != null ? ParserUtils.getString(grOrderDtl, "S_102")
								: null;
					}
					if (grOrderDtl.containsKey("S_102_NO")) {
						orderdtl.S_102_NO = grOrderDtl.get("S_102_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_102_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_103")) {
						orderdtl.S_103 = grOrderDtl.get("S_103") != null ? ParserUtils.getString(grOrderDtl, "S_103")
								: null;
					}
					if (grOrderDtl.containsKey("S_103_NO")) {
						orderdtl.S_103_NO = grOrderDtl.get("S_103_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_103_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_104")) {
						orderdtl.S_104 = grOrderDtl.get("S_104") != null ? ParserUtils.getString(grOrderDtl, "S_104")
								: null;
					}
					if (grOrderDtl.containsKey("S_104_NO")) {
						orderdtl.S_104_NO = grOrderDtl.get("S_104_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_104_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_105")) {
						orderdtl.S_105 = grOrderDtl.get("S_105") != null ? ParserUtils.getString(grOrderDtl, "S_105")
								: null;
					}
					if (grOrderDtl.containsKey("S_105_NO")) {
						orderdtl.S_105_NO = grOrderDtl.get("S_105_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_105_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_106")) {
						orderdtl.S_106 = grOrderDtl.get("S_106") != null ? ParserUtils.getString(grOrderDtl, "S_106")
								: null;
					}
					if (grOrderDtl.containsKey("S_106_NO")) {
						orderdtl.S_106_NO = grOrderDtl.get("S_106_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_106_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_107")) {
						orderdtl.S_107 = grOrderDtl.get("S_107") != null ? ParserUtils.getString(grOrderDtl, "S_107")
								: null;
					}
					if (grOrderDtl.containsKey("S_107_NO")) {
						orderdtl.S_107_NO = grOrderDtl.get("S_107_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_107_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_108")) {
						orderdtl.S_108 = grOrderDtl.get("S_108") != null ? ParserUtils.getString(grOrderDtl, "S_108")
								: null;
					}
					if (grOrderDtl.containsKey("S_108_NO")) {
						orderdtl.S_108_NO = grOrderDtl.get("S_108_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_108_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_109")) {
						orderdtl.S_109 = grOrderDtl.get("S_109") != null ? ParserUtils.getString(grOrderDtl, "S_109")
								: null;
					}
					if (grOrderDtl.containsKey("S_109_NO")) {
						orderdtl.S_109_NO = grOrderDtl.get("S_109_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_109_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_10_NO")) {
						orderdtl.S_10_NO = grOrderDtl.get("S_10_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_10_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_11")) {
						orderdtl.S_11 = grOrderDtl.get("S_11") != null ? ParserUtils.getString(grOrderDtl, "S_11")
								: null;
					}
					if (grOrderDtl.containsKey("S_110")) {
						orderdtl.S_110 = grOrderDtl.get("S_110") != null ? ParserUtils.getString(grOrderDtl, "S_110")
								: null;
					}
					if (grOrderDtl.containsKey("S_110_NO")) {
						orderdtl.S_110_NO = grOrderDtl.get("S_110_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_110_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_111")) {
						orderdtl.S_111 = grOrderDtl.get("S_111") != null ? ParserUtils.getString(grOrderDtl, "S_111")
								: null;
					}
					if (grOrderDtl.containsKey("S_111_NO")) {
						orderdtl.S_111_NO = grOrderDtl.get("S_111_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_111_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_112")) {
						orderdtl.S_112 = grOrderDtl.get("S_112") != null ? ParserUtils.getString(grOrderDtl, "S_112")
								: null;
					}
					if (grOrderDtl.containsKey("S_112_NO")) {
						orderdtl.S_112_NO = grOrderDtl.get("S_112_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_112_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_113")) {
						orderdtl.S_113 = grOrderDtl.get("S_113") != null ? ParserUtils.getString(grOrderDtl, "S_113")
								: null;
					}
					if (grOrderDtl.containsKey("S_113_NO")) {
						orderdtl.S_113_NO = grOrderDtl.get("S_113_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_113_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_114")) {
						orderdtl.S_114 = grOrderDtl.get("S_114") != null ? ParserUtils.getString(grOrderDtl, "S_114")
								: null;
					}
					if (grOrderDtl.containsKey("S_114_NO")) {
						orderdtl.S_114_NO = grOrderDtl.get("S_114_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_114_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_115")) {
						orderdtl.S_115 = grOrderDtl.get("S_115") != null ? ParserUtils.getString(grOrderDtl, "S_115")
								: null;
					}
					if (grOrderDtl.containsKey("S_115_NO")) {
						orderdtl.S_115_NO = grOrderDtl.get("S_115_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_115_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_116")) {
						orderdtl.S_116 = grOrderDtl.get("S_116") != null ? ParserUtils.getString(grOrderDtl, "S_116")
								: null;
					}
					if (grOrderDtl.containsKey("S_116_NO")) {
						orderdtl.S_116_NO = grOrderDtl.get("S_116_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_116_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_117")) {
						orderdtl.S_117 = grOrderDtl.get("S_117") != null ? ParserUtils.getString(grOrderDtl, "S_117")
								: null;
					}
					if (grOrderDtl.containsKey("S_117_NO")) {
						orderdtl.S_117_NO = grOrderDtl.get("S_117_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_117_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_118")) {
						orderdtl.S_118 = grOrderDtl.get("S_118") != null ? ParserUtils.getString(grOrderDtl, "S_118")
								: null;
					}
					if (grOrderDtl.containsKey("S_118_NO")) {
						orderdtl.S_118_NO = grOrderDtl.get("S_118_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_118_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_119")) {
						orderdtl.S_119 = grOrderDtl.get("S_119") != null ? ParserUtils.getString(grOrderDtl, "S_119")
								: null;
					}
					if (grOrderDtl.containsKey("S_119_NO")) {
						orderdtl.S_119_NO = grOrderDtl.get("S_119_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_119_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_11_NO")) {
						orderdtl.S_11_NO = grOrderDtl.get("S_11_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_11_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_12")) {
						orderdtl.S_12 = grOrderDtl.get("S_12") != null ? ParserUtils.getString(grOrderDtl, "S_12")
								: null;
					}
					if (grOrderDtl.containsKey("S_120")) {
						orderdtl.S_120 = grOrderDtl.get("S_120") != null ? ParserUtils.getString(grOrderDtl, "S_120")
								: null;
					}
					if (grOrderDtl.containsKey("S_120_NO")) {
						orderdtl.S_120_NO = grOrderDtl.get("S_120_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_120_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_121")) {
						orderdtl.S_121 = grOrderDtl.get("S_121") != null ? ParserUtils.getString(grOrderDtl, "S_121")
								: null;
					}
					if (grOrderDtl.containsKey("S_121_NO")) {
						orderdtl.S_121_NO = grOrderDtl.get("S_121_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_121_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_122")) {
						orderdtl.S_122 = grOrderDtl.get("S_122") != null ? ParserUtils.getString(grOrderDtl, "S_122")
								: null;
					}
					if (grOrderDtl.containsKey("S_122_NO")) {
						orderdtl.S_122_NO = grOrderDtl.get("S_122_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_122_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_123")) {
						orderdtl.S_123 = grOrderDtl.get("S_123") != null ? ParserUtils.getString(grOrderDtl, "S_123")
								: null;
					}
					if (grOrderDtl.containsKey("S_123_NO")) {
						orderdtl.S_123_NO = grOrderDtl.get("S_123_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_123_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_124")) {
						orderdtl.S_124 = grOrderDtl.get("S_124") != null ? ParserUtils.getString(grOrderDtl, "S_124")
								: null;
					}
					if (grOrderDtl.containsKey("S_124_NO")) {
						orderdtl.S_124_NO = grOrderDtl.get("S_124_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_124_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_125")) {
						orderdtl.S_125 = grOrderDtl.get("S_125") != null ? ParserUtils.getString(grOrderDtl, "S_125")
								: null;
					}
					if (grOrderDtl.containsKey("S_125_NO")) {
						orderdtl.S_125_NO = grOrderDtl.get("S_125_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_125_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_126")) {
						orderdtl.S_126 = grOrderDtl.get("S_126") != null ? ParserUtils.getString(grOrderDtl, "S_126")
								: null;
					}
					if (grOrderDtl.containsKey("S_126_NO")) {
						orderdtl.S_126_NO = grOrderDtl.get("S_126_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_126_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_127")) {
						orderdtl.S_127 = grOrderDtl.get("S_127") != null ? ParserUtils.getString(grOrderDtl, "S_127")
								: null;
					}
					if (grOrderDtl.containsKey("S_127_NO")) {
						orderdtl.S_127_NO = grOrderDtl.get("S_127_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_127_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_128")) {
						orderdtl.S_128 = grOrderDtl.get("S_128") != null ? ParserUtils.getString(grOrderDtl, "S_128")
								: null;
					}
					if (grOrderDtl.containsKey("S_128_NO")) {
						orderdtl.S_128_NO = grOrderDtl.get("S_128_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_128_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_129")) {
						orderdtl.S_129 = grOrderDtl.get("S_129") != null ? ParserUtils.getString(grOrderDtl, "S_129")
								: null;
					}
					if (grOrderDtl.containsKey("S_129_NO")) {
						orderdtl.S_129_NO = grOrderDtl.get("S_129_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_129_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_12_NO")) {
						orderdtl.S_12_NO = grOrderDtl.get("S_12_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_12_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_13")) {
						orderdtl.S_13 = grOrderDtl.get("S_13") != null ? ParserUtils.getString(grOrderDtl, "S_13")
								: null;
					}
					if (grOrderDtl.containsKey("S_130")) {
						orderdtl.S_130 = grOrderDtl.get("S_130") != null ? ParserUtils.getString(grOrderDtl, "S_130")
								: null;
					}
					if (grOrderDtl.containsKey("S_130_NO")) {
						orderdtl.S_130_NO = grOrderDtl.get("S_130_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_130_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_131")) {
						orderdtl.S_131 = grOrderDtl.get("S_131") != null ? ParserUtils.getString(grOrderDtl, "S_131")
								: null;
					}
					if (grOrderDtl.containsKey("S_131_NO")) {
						orderdtl.S_131_NO = grOrderDtl.get("S_131_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_131_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_132")) {
						orderdtl.S_132 = grOrderDtl.get("S_132") != null ? ParserUtils.getString(grOrderDtl, "S_132")
								: null;
					}
					if (grOrderDtl.containsKey("S_132_NO")) {
						orderdtl.S_132_NO = grOrderDtl.get("S_132_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_132_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_133")) {
						orderdtl.S_133 = grOrderDtl.get("S_133") != null ? ParserUtils.getString(grOrderDtl, "S_133")
								: null;
					}
					if (grOrderDtl.containsKey("S_133_NO")) {
						orderdtl.S_133_NO = grOrderDtl.get("S_133_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_133_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_134")) {
						orderdtl.S_134 = grOrderDtl.get("S_134") != null ? ParserUtils.getString(grOrderDtl, "S_134")
								: null;
					}
					if (grOrderDtl.containsKey("S_134_NO")) {
						orderdtl.S_134_NO = grOrderDtl.get("S_134_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_134_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_135")) {
						orderdtl.S_135 = grOrderDtl.get("S_135") != null ? ParserUtils.getString(grOrderDtl, "S_135")
								: null;
					}
					if (grOrderDtl.containsKey("S_135_NO")) {
						orderdtl.S_135_NO = grOrderDtl.get("S_135_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_135_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_136")) {
						orderdtl.S_136 = grOrderDtl.get("S_136") != null ? ParserUtils.getString(grOrderDtl, "S_136")
								: null;
					}
					if (grOrderDtl.containsKey("S_136_NO")) {
						orderdtl.S_136_NO = grOrderDtl.get("S_136_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_136_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_137")) {
						orderdtl.S_137 = grOrderDtl.get("S_137") != null ? ParserUtils.getString(grOrderDtl, "S_137")
								: null;
					}
					if (grOrderDtl.containsKey("S_137_NO")) {
						orderdtl.S_137_NO = grOrderDtl.get("S_137_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_137_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_138")) {
						orderdtl.S_138 = grOrderDtl.get("S_138") != null ? ParserUtils.getString(grOrderDtl, "S_138")
								: null;
					}
					if (grOrderDtl.containsKey("S_138_NO")) {
						orderdtl.S_138_NO = grOrderDtl.get("S_138_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_138_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_139")) {
						orderdtl.S_139 = grOrderDtl.get("S_139") != null ? ParserUtils.getString(grOrderDtl, "S_139")
								: null;
					}
					if (grOrderDtl.containsKey("S_139_NO")) {
						orderdtl.S_139_NO = grOrderDtl.get("S_139_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_139_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_13_NO")) {
						orderdtl.S_13_NO = grOrderDtl.get("S_13_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_13_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_14")) {
						orderdtl.S_14 = grOrderDtl.get("S_14") != null ? ParserUtils.getString(grOrderDtl, "S_14")
								: null;
					}
					if (grOrderDtl.containsKey("S_140")) {
						orderdtl.S_140 = grOrderDtl.get("S_140") != null ? ParserUtils.getString(grOrderDtl, "S_140")
								: null;
					}
					if (grOrderDtl.containsKey("S_140_NO")) {
						orderdtl.S_140_NO = grOrderDtl.get("S_140_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_140_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_141")) {
						orderdtl.S_141 = grOrderDtl.get("S_141") != null ? ParserUtils.getString(grOrderDtl, "S_141")
								: null;
					}
					if (grOrderDtl.containsKey("S_141_NO")) {
						orderdtl.S_141_NO = grOrderDtl.get("S_141_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_141_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_142")) {
						orderdtl.S_142 = grOrderDtl.get("S_142") != null ? ParserUtils.getString(grOrderDtl, "S_142")
								: null;
					}
					if (grOrderDtl.containsKey("S_142_NO")) {
						orderdtl.S_142_NO = grOrderDtl.get("S_142_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_142_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_143")) {
						orderdtl.S_143 = grOrderDtl.get("S_143") != null ? ParserUtils.getString(grOrderDtl, "S_143")
								: null;
					}
					if (grOrderDtl.containsKey("S_143_NO")) {
						orderdtl.S_143_NO = grOrderDtl.get("S_143_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_143_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_144")) {
						orderdtl.S_144 = grOrderDtl.get("S_144") != null ? ParserUtils.getString(grOrderDtl, "S_144")
								: null;
					}
					if (grOrderDtl.containsKey("S_144_NO")) {
						orderdtl.S_144_NO = grOrderDtl.get("S_144_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_144_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_145")) {
						orderdtl.S_145 = grOrderDtl.get("S_145") != null ? ParserUtils.getString(grOrderDtl, "S_145")
								: null;
					}
					if (grOrderDtl.containsKey("S_145_NO")) {
						orderdtl.S_145_NO = grOrderDtl.get("S_145_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_145_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_146")) {
						orderdtl.S_146 = grOrderDtl.get("S_146") != null ? ParserUtils.getString(grOrderDtl, "S_146")
								: null;
					}
					if (grOrderDtl.containsKey("S_146_NO")) {
						orderdtl.S_146_NO = grOrderDtl.get("S_146_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_146_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_147")) {
						orderdtl.S_147 = grOrderDtl.get("S_147") != null ? ParserUtils.getString(grOrderDtl, "S_147")
								: null;
					}
					if (grOrderDtl.containsKey("S_147_NO")) {
						orderdtl.S_147_NO = grOrderDtl.get("S_147_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_147_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_148")) {
						orderdtl.S_148 = grOrderDtl.get("S_148") != null ? ParserUtils.getString(grOrderDtl, "S_148")
								: null;
					}
					if (grOrderDtl.containsKey("S_148_NO")) {
						orderdtl.S_148_NO = grOrderDtl.get("S_148_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_148_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_149")) {
						orderdtl.S_149 = grOrderDtl.get("S_149") != null ? ParserUtils.getString(grOrderDtl, "S_149")
								: null;
					}
					if (grOrderDtl.containsKey("S_149_NO")) {
						orderdtl.S_149_NO = grOrderDtl.get("S_149_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_149_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_14_NO")) {
						orderdtl.S_14_NO = grOrderDtl.get("S_14_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_14_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_15")) {
						orderdtl.S_15 = grOrderDtl.get("S_15") != null ? ParserUtils.getString(grOrderDtl, "S_15")
								: null;
					}
					if (grOrderDtl.containsKey("S_150")) {
						orderdtl.S_150 = grOrderDtl.get("S_150") != null ? ParserUtils.getString(grOrderDtl, "S_150")
								: null;
					}
					if (grOrderDtl.containsKey("S_150_NO")) {
						orderdtl.S_150_NO = grOrderDtl.get("S_150_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_150_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_151")) {
						orderdtl.S_151 = grOrderDtl.get("S_151") != null ? ParserUtils.getString(grOrderDtl, "S_151")
								: null;
					}
					if (grOrderDtl.containsKey("S_151_NO")) {
						orderdtl.S_151_NO = grOrderDtl.get("S_151_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_151_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_152")) {
						orderdtl.S_152 = grOrderDtl.get("S_152") != null ? ParserUtils.getString(grOrderDtl, "S_152")
								: null;
					}
					if (grOrderDtl.containsKey("S_152_NO")) {
						orderdtl.S_152_NO = grOrderDtl.get("S_152_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_152_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_153")) {
						orderdtl.S_153 = grOrderDtl.get("S_153") != null ? ParserUtils.getString(grOrderDtl, "S_153")
								: null;
					}
					if (grOrderDtl.containsKey("S_153_NO")) {
						orderdtl.S_153_NO = grOrderDtl.get("S_153_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_153_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_154")) {
						orderdtl.S_154 = grOrderDtl.get("S_154") != null ? ParserUtils.getString(grOrderDtl, "S_154")
								: null;
					}
					if (grOrderDtl.containsKey("S_154_NO")) {
						orderdtl.S_154_NO = grOrderDtl.get("S_154_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_154_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_155")) {
						orderdtl.S_155 = grOrderDtl.get("S_155") != null ? ParserUtils.getString(grOrderDtl, "S_155")
								: null;
					}
					if (grOrderDtl.containsKey("S_155_NO")) {
						orderdtl.S_155_NO = grOrderDtl.get("S_155_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_155_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_156")) {
						orderdtl.S_156 = grOrderDtl.get("S_156") != null ? ParserUtils.getString(grOrderDtl, "S_156")
								: null;
					}
					if (grOrderDtl.containsKey("S_156_NO")) {
						orderdtl.S_156_NO = grOrderDtl.get("S_156_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_156_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_157")) {
						orderdtl.S_157 = grOrderDtl.get("S_157") != null ? ParserUtils.getString(grOrderDtl, "S_157")
								: null;
					}
					if (grOrderDtl.containsKey("S_157_NO")) {
						orderdtl.S_157_NO = grOrderDtl.get("S_157_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_157_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_158")) {
						orderdtl.S_158 = grOrderDtl.get("S_158") != null ? ParserUtils.getString(grOrderDtl, "S_158")
								: null;
					}
					if (grOrderDtl.containsKey("S_158_NO")) {
						orderdtl.S_158_NO = grOrderDtl.get("S_158_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_158_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_159")) {
						orderdtl.S_159 = grOrderDtl.get("S_159") != null ? ParserUtils.getString(grOrderDtl, "S_159")
								: null;
					}
					if (grOrderDtl.containsKey("S_159_NO")) {
						orderdtl.S_159_NO = grOrderDtl.get("S_159_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_159_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_15_NO")) {
						orderdtl.S_15_NO = grOrderDtl.get("S_15_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_15_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_16")) {
						orderdtl.S_16 = grOrderDtl.get("S_16") != null ? ParserUtils.getString(grOrderDtl, "S_16")
								: null;
					}
					if (grOrderDtl.containsKey("S_160")) {
						orderdtl.S_160 = grOrderDtl.get("S_160") != null ? ParserUtils.getString(grOrderDtl, "S_160")
								: null;
					}
					if (grOrderDtl.containsKey("S_160_NO")) {
						orderdtl.S_160_NO = grOrderDtl.get("S_160_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_160_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_161")) {
						orderdtl.S_161 = grOrderDtl.get("S_161") != null ? ParserUtils.getString(grOrderDtl, "S_161")
								: null;
					}
					if (grOrderDtl.containsKey("S_161_NO")) {
						orderdtl.S_161_NO = grOrderDtl.get("S_161_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_161_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_162")) {
						orderdtl.S_162 = grOrderDtl.get("S_162") != null ? ParserUtils.getString(grOrderDtl, "S_162")
								: null;
					}
					if (grOrderDtl.containsKey("S_162_NO")) {
						orderdtl.S_162_NO = grOrderDtl.get("S_162_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_162_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_163")) {
						orderdtl.S_163 = grOrderDtl.get("S_163") != null ? ParserUtils.getString(grOrderDtl, "S_163")
								: null;
					}
					if (grOrderDtl.containsKey("S_163_NO")) {
						orderdtl.S_163_NO = grOrderDtl.get("S_163_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_163_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_164")) {
						orderdtl.S_164 = grOrderDtl.get("S_164") != null ? ParserUtils.getString(grOrderDtl, "S_164")
								: null;
					}
					if (grOrderDtl.containsKey("S_164_NO")) {
						orderdtl.S_164_NO = grOrderDtl.get("S_164_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_164_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_165")) {
						orderdtl.S_165 = grOrderDtl.get("S_165") != null ? ParserUtils.getString(grOrderDtl, "S_165")
								: null;
					}
					if (grOrderDtl.containsKey("S_165_NO")) {
						orderdtl.S_165_NO = grOrderDtl.get("S_165_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_165_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_166")) {
						orderdtl.S_166 = grOrderDtl.get("S_166") != null ? ParserUtils.getString(grOrderDtl, "S_166")
								: null;
					}
					if (grOrderDtl.containsKey("S_166_NO")) {
						orderdtl.S_166_NO = grOrderDtl.get("S_166_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_166_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_167")) {
						orderdtl.S_167 = grOrderDtl.get("S_167") != null ? ParserUtils.getString(grOrderDtl, "S_167")
								: null;
					}
					if (grOrderDtl.containsKey("S_167_NO")) {
						orderdtl.S_167_NO = grOrderDtl.get("S_167_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_167_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_168")) {
						orderdtl.S_168 = grOrderDtl.get("S_168") != null ? ParserUtils.getString(grOrderDtl, "S_168")
								: null;
					}
					if (grOrderDtl.containsKey("S_168_NO")) {
						orderdtl.S_168_NO = grOrderDtl.get("S_168_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_168_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_169")) {
						orderdtl.S_169 = grOrderDtl.get("S_169") != null ? ParserUtils.getString(grOrderDtl, "S_169")
								: null;
					}
					if (grOrderDtl.containsKey("S_169_NO")) {
						orderdtl.S_169_NO = grOrderDtl.get("S_169_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_169_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_16_NO")) {
						orderdtl.S_16_NO = grOrderDtl.get("S_16_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_16_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_17")) {
						orderdtl.S_17 = grOrderDtl.get("S_17") != null ? ParserUtils.getString(grOrderDtl, "S_17")
								: null;
					}
					if (grOrderDtl.containsKey("S_170")) {
						orderdtl.S_170 = grOrderDtl.get("S_170") != null ? ParserUtils.getString(grOrderDtl, "S_170")
								: null;
					}
					if (grOrderDtl.containsKey("S_170_NO")) {
						orderdtl.S_170_NO = grOrderDtl.get("S_170_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_170_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_171")) {
						orderdtl.S_171 = grOrderDtl.get("S_171") != null ? ParserUtils.getString(grOrderDtl, "S_171")
								: null;
					}
					if (grOrderDtl.containsKey("S_171_NO")) {
						orderdtl.S_171_NO = grOrderDtl.get("S_171_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_171_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_172")) {
						orderdtl.S_172 = grOrderDtl.get("S_172") != null ? ParserUtils.getString(grOrderDtl, "S_172")
								: null;
					}
					if (grOrderDtl.containsKey("S_172_NO")) {
						orderdtl.S_172_NO = grOrderDtl.get("S_172_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_172_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_173")) {
						orderdtl.S_173 = grOrderDtl.get("S_173") != null ? ParserUtils.getString(grOrderDtl, "S_173")
								: null;
					}
					if (grOrderDtl.containsKey("S_173_NO")) {
						orderdtl.S_173_NO = grOrderDtl.get("S_173_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_173_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_174")) {
						orderdtl.S_174 = grOrderDtl.get("S_174") != null ? ParserUtils.getString(grOrderDtl, "S_174")
								: null;
					}
					if (grOrderDtl.containsKey("S_174_NO")) {
						orderdtl.S_174_NO = grOrderDtl.get("S_174_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_174_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_175")) {
						orderdtl.S_175 = grOrderDtl.get("S_175") != null ? ParserUtils.getString(grOrderDtl, "S_175")
								: null;
					}
					if (grOrderDtl.containsKey("S_175_NO")) {
						orderdtl.S_175_NO = grOrderDtl.get("S_175_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_175_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_176")) {
						orderdtl.S_176 = grOrderDtl.get("S_176") != null ? ParserUtils.getString(grOrderDtl, "S_176")
								: null;
					}
					if (grOrderDtl.containsKey("S_176_NO")) {
						orderdtl.S_176_NO = grOrderDtl.get("S_176_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_176_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_177")) {
						orderdtl.S_177 = grOrderDtl.get("S_177") != null ? ParserUtils.getString(grOrderDtl, "S_177")
								: null;
					}
					if (grOrderDtl.containsKey("S_177_NO")) {
						orderdtl.S_177_NO = grOrderDtl.get("S_177_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_177_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_178")) {
						orderdtl.S_178 = grOrderDtl.get("S_178") != null ? ParserUtils.getString(grOrderDtl, "S_178")
								: null;
					}
					if (grOrderDtl.containsKey("S_178_NO")) {
						orderdtl.S_178_NO = grOrderDtl.get("S_178_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_178_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_179")) {
						orderdtl.S_179 = grOrderDtl.get("S_179") != null ? ParserUtils.getString(grOrderDtl, "S_179")
								: null;
					}
					if (grOrderDtl.containsKey("S_179_NO")) {
						orderdtl.S_179_NO = grOrderDtl.get("S_179_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_179_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_17_NO")) {
						orderdtl.S_17_NO = grOrderDtl.get("S_17_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_17_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_18")) {
						orderdtl.S_18 = grOrderDtl.get("S_18") != null ? ParserUtils.getString(grOrderDtl, "S_18")
								: null;
					}
					if (grOrderDtl.containsKey("S_180")) {
						orderdtl.S_180 = grOrderDtl.get("S_180") != null ? ParserUtils.getString(grOrderDtl, "S_180")
								: null;
					}
					if (grOrderDtl.containsKey("S_180_NO")) {
						orderdtl.S_180_NO = grOrderDtl.get("S_180_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_180_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_181")) {
						orderdtl.S_181 = grOrderDtl.get("S_181") != null ? ParserUtils.getString(grOrderDtl, "S_181")
								: null;
					}
					if (grOrderDtl.containsKey("S_181_NO")) {
						orderdtl.S_181_NO = grOrderDtl.get("S_181_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_181_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_182")) {
						orderdtl.S_182 = grOrderDtl.get("S_182") != null ? ParserUtils.getString(grOrderDtl, "S_182")
								: null;
					}
					if (grOrderDtl.containsKey("S_182_NO")) {
						orderdtl.S_182_NO = grOrderDtl.get("S_182_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_182_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_183")) {
						orderdtl.S_183 = grOrderDtl.get("S_183") != null ? ParserUtils.getString(grOrderDtl, "S_183")
								: null;
					}
					if (grOrderDtl.containsKey("S_183_NO")) {
						orderdtl.S_183_NO = grOrderDtl.get("S_183_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_183_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_184")) {
						orderdtl.S_184 = grOrderDtl.get("S_184") != null ? ParserUtils.getString(grOrderDtl, "S_184")
								: null;
					}
					if (grOrderDtl.containsKey("S_184_NO")) {
						orderdtl.S_184_NO = grOrderDtl.get("S_184_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_184_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_185")) {
						orderdtl.S_185 = grOrderDtl.get("S_185") != null ? ParserUtils.getString(grOrderDtl, "S_185")
								: null;
					}
					if (grOrderDtl.containsKey("S_185_NO")) {
						orderdtl.S_185_NO = grOrderDtl.get("S_185_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_185_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_186")) {
						orderdtl.S_186 = grOrderDtl.get("S_186") != null ? ParserUtils.getString(grOrderDtl, "S_186")
								: null;
					}
					if (grOrderDtl.containsKey("S_186_NO")) {
						orderdtl.S_186_NO = grOrderDtl.get("S_186_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_186_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_187")) {
						orderdtl.S_187 = grOrderDtl.get("S_187") != null ? ParserUtils.getString(grOrderDtl, "S_187")
								: null;
					}
					if (grOrderDtl.containsKey("S_187_NO")) {
						orderdtl.S_187_NO = grOrderDtl.get("S_187_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_187_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_188")) {
						orderdtl.S_188 = grOrderDtl.get("S_188") != null ? ParserUtils.getString(grOrderDtl, "S_188")
								: null;
					}
					if (grOrderDtl.containsKey("S_188_NO")) {
						orderdtl.S_188_NO = grOrderDtl.get("S_188_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_188_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_189")) {
						orderdtl.S_189 = grOrderDtl.get("S_189") != null ? ParserUtils.getString(grOrderDtl, "S_189")
								: null;
					}
					if (grOrderDtl.containsKey("S_189_NO")) {
						orderdtl.S_189_NO = grOrderDtl.get("S_189_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_189_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_18_NO")) {
						orderdtl.S_18_NO = grOrderDtl.get("S_18_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_18_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_19")) {
						orderdtl.S_19 = grOrderDtl.get("S_19") != null ? ParserUtils.getString(grOrderDtl, "S_19")
								: null;
					}
					if (grOrderDtl.containsKey("S_190")) {
						orderdtl.S_190 = grOrderDtl.get("S_190") != null ? ParserUtils.getString(grOrderDtl, "S_190")
								: null;
					}
					if (grOrderDtl.containsKey("S_190_NO")) {
						orderdtl.S_190_NO = grOrderDtl.get("S_190_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_190_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_191")) {
						orderdtl.S_191 = grOrderDtl.get("S_191") != null ? ParserUtils.getString(grOrderDtl, "S_191")
								: null;
					}
					if (grOrderDtl.containsKey("S_191_NO")) {
						orderdtl.S_191_NO = grOrderDtl.get("S_191_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_191_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_192")) {
						orderdtl.S_192 = grOrderDtl.get("S_192") != null ? ParserUtils.getString(grOrderDtl, "S_192")
								: null;
					}
					if (grOrderDtl.containsKey("S_192_NO")) {
						orderdtl.S_192_NO = grOrderDtl.get("S_192_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_192_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_193")) {
						orderdtl.S_193 = grOrderDtl.get("S_193") != null ? ParserUtils.getString(grOrderDtl, "S_193")
								: null;
					}
					if (grOrderDtl.containsKey("S_193_NO")) {
						orderdtl.S_193_NO = grOrderDtl.get("S_193_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_193_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_194")) {
						orderdtl.S_194 = grOrderDtl.get("S_194") != null ? ParserUtils.getString(grOrderDtl, "S_194")
								: null;
					}
					if (grOrderDtl.containsKey("S_194_NO")) {
						orderdtl.S_194_NO = grOrderDtl.get("S_194_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_194_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_195")) {
						orderdtl.S_195 = grOrderDtl.get("S_195") != null ? ParserUtils.getString(grOrderDtl, "S_195")
								: null;
					}
					if (grOrderDtl.containsKey("S_195_NO")) {
						orderdtl.S_195_NO = grOrderDtl.get("S_195_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_195_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_196")) {
						orderdtl.S_196 = grOrderDtl.get("S_196") != null ? ParserUtils.getString(grOrderDtl, "S_196")
								: null;
					}
					if (grOrderDtl.containsKey("S_196_NO")) {
						orderdtl.S_196_NO = grOrderDtl.get("S_196_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_196_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_197")) {
						orderdtl.S_197 = grOrderDtl.get("S_197") != null ? ParserUtils.getString(grOrderDtl, "S_197")
								: null;
					}
					if (grOrderDtl.containsKey("S_197_NO")) {
						orderdtl.S_197_NO = grOrderDtl.get("S_197_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_197_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_198")) {
						orderdtl.S_198 = grOrderDtl.get("S_198") != null ? ParserUtils.getString(grOrderDtl, "S_198")
								: null;
					}
					if (grOrderDtl.containsKey("S_198_NO")) {
						orderdtl.S_198_NO = grOrderDtl.get("S_198_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_198_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_199")) {
						orderdtl.S_199 = grOrderDtl.get("S_199") != null ? ParserUtils.getString(grOrderDtl, "S_199")
								: null;
					}
					if (grOrderDtl.containsKey("S_199_NO")) {
						orderdtl.S_199_NO = grOrderDtl.get("S_199_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_199_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_19_NO")) {
						orderdtl.S_19_NO = grOrderDtl.get("S_19_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_19_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_1_NO")) {
						orderdtl.S_1_NO = grOrderDtl.get("S_1_NO") != null ? ParserUtils.getLong(grOrderDtl, "S_1_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_2")) {
						orderdtl.S_2 = grOrderDtl.get("S_2") != null ? ParserUtils.getString(grOrderDtl, "S_2") : null;
					}
					if (grOrderDtl.containsKey("S_20")) {
						orderdtl.S_20 = grOrderDtl.get("S_20") != null ? ParserUtils.getString(grOrderDtl, "S_20")
								: null;
					}
					if (grOrderDtl.containsKey("S_200")) {
						orderdtl.S_200 = grOrderDtl.get("S_200") != null ? ParserUtils.getString(grOrderDtl, "S_200")
								: null;
					}
					if (grOrderDtl.containsKey("S_200_NO")) {
						orderdtl.S_200_NO = grOrderDtl.get("S_200_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_200_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_20_NO")) {
						orderdtl.S_20_NO = grOrderDtl.get("S_20_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_20_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_21")) {
						orderdtl.S_21 = grOrderDtl.get("S_21") != null ? ParserUtils.getString(grOrderDtl, "S_21")
								: null;
					}
					if (grOrderDtl.containsKey("S_21_NO")) {
						orderdtl.S_21_NO = grOrderDtl.get("S_21_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_21_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_22")) {
						orderdtl.S_22 = grOrderDtl.get("S_22") != null ? ParserUtils.getString(grOrderDtl, "S_22")
								: null;
					}
					if (grOrderDtl.containsKey("S_22_NO")) {
						orderdtl.S_22_NO = grOrderDtl.get("S_22_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_22_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_23")) {
						orderdtl.S_23 = grOrderDtl.get("S_23") != null ? ParserUtils.getString(grOrderDtl, "S_23")
								: null;
					}
					if (grOrderDtl.containsKey("S_23_NO")) {
						orderdtl.S_23_NO = grOrderDtl.get("S_23_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_23_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_24")) {
						orderdtl.S_24 = grOrderDtl.get("S_24") != null ? ParserUtils.getString(grOrderDtl, "S_24")
								: null;
					}
					if (grOrderDtl.containsKey("S_24_NO")) {
						orderdtl.S_24_NO = grOrderDtl.get("S_24_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_24_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_25")) {
						orderdtl.S_25 = grOrderDtl.get("S_25") != null ? ParserUtils.getString(grOrderDtl, "S_25")
								: null;
					}
					if (grOrderDtl.containsKey("S_25_NO")) {
						orderdtl.S_25_NO = grOrderDtl.get("S_25_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_25_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_26")) {
						orderdtl.S_26 = grOrderDtl.get("S_26") != null ? ParserUtils.getString(grOrderDtl, "S_26")
								: null;
					}
					if (grOrderDtl.containsKey("S_26_NO")) {
						orderdtl.S_26_NO = grOrderDtl.get("S_26_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_26_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_27")) {
						orderdtl.S_27 = grOrderDtl.get("S_27") != null ? ParserUtils.getString(grOrderDtl, "S_27")
								: null;
					}
					if (grOrderDtl.containsKey("S_27_NO")) {
						orderdtl.S_27_NO = grOrderDtl.get("S_27_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_27_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_28")) {
						orderdtl.S_28 = grOrderDtl.get("S_28") != null ? ParserUtils.getString(grOrderDtl, "S_28")
								: null;
					}
					if (grOrderDtl.containsKey("S_28_NO")) {
						orderdtl.S_28_NO = grOrderDtl.get("S_28_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_28_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_29")) {
						orderdtl.S_29 = grOrderDtl.get("S_29") != null ? ParserUtils.getString(grOrderDtl, "S_29")
								: null;
					}
					if (grOrderDtl.containsKey("S_29_NO")) {
						orderdtl.S_29_NO = grOrderDtl.get("S_29_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_29_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_2_NO")) {
						orderdtl.S_2_NO = grOrderDtl.get("S_2_NO") != null ? ParserUtils.getLong(grOrderDtl, "S_2_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_3")) {
						orderdtl.S_3 = grOrderDtl.get("S_3") != null ? ParserUtils.getString(grOrderDtl, "S_3") : null;
					}
					if (grOrderDtl.containsKey("S_30")) {
						orderdtl.S_30 = grOrderDtl.get("S_30") != null ? ParserUtils.getString(grOrderDtl, "S_30")
								: null;
					}
					if (grOrderDtl.containsKey("S_30_NO")) {
						orderdtl.S_30_NO = grOrderDtl.get("S_30_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_30_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_31")) {
						orderdtl.S_31 = grOrderDtl.get("S_31") != null ? ParserUtils.getString(grOrderDtl, "S_31")
								: null;
					}
					if (grOrderDtl.containsKey("S_31_NO")) {
						orderdtl.S_31_NO = grOrderDtl.get("S_31_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_31_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_32")) {
						orderdtl.S_32 = grOrderDtl.get("S_32") != null ? ParserUtils.getString(grOrderDtl, "S_32")
								: null;
					}
					if (grOrderDtl.containsKey("S_32_NO")) {
						orderdtl.S_32_NO = grOrderDtl.get("S_32_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_32_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_33")) {
						orderdtl.S_33 = grOrderDtl.get("S_33") != null ? ParserUtils.getString(grOrderDtl, "S_33")
								: null;
					}
					if (grOrderDtl.containsKey("S_33_NO")) {
						orderdtl.S_33_NO = grOrderDtl.get("S_33_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_33_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_34")) {
						orderdtl.S_34 = grOrderDtl.get("S_34") != null ? ParserUtils.getString(grOrderDtl, "S_34")
								: null;
					}
					if (grOrderDtl.containsKey("S_34_NO")) {
						orderdtl.S_34_NO = grOrderDtl.get("S_34_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_34_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_35")) {
						orderdtl.S_35 = grOrderDtl.get("S_35") != null ? ParserUtils.getString(grOrderDtl, "S_35")
								: null;
					}
					if (grOrderDtl.containsKey("S_35_NO")) {
						orderdtl.S_35_NO = grOrderDtl.get("S_35_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_35_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_36")) {
						orderdtl.S_36 = grOrderDtl.get("S_36") != null ? ParserUtils.getString(grOrderDtl, "S_36")
								: null;
					}
					if (grOrderDtl.containsKey("S_36_NO")) {
						orderdtl.S_36_NO = grOrderDtl.get("S_36_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_36_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_37")) {
						orderdtl.S_37 = grOrderDtl.get("S_37") != null ? ParserUtils.getString(grOrderDtl, "S_37")
								: null;
					}
					if (grOrderDtl.containsKey("S_37_NO")) {
						orderdtl.S_37_NO = grOrderDtl.get("S_37_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_37_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_38")) {
						orderdtl.S_38 = grOrderDtl.get("S_38") != null ? ParserUtils.getString(grOrderDtl, "S_38")
								: null;
					}
					if (grOrderDtl.containsKey("S_38_NO")) {
						orderdtl.S_38_NO = grOrderDtl.get("S_38_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_38_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_39")) {
						orderdtl.S_39 = grOrderDtl.get("S_39") != null ? ParserUtils.getString(grOrderDtl, "S_39")
								: null;
					}
					if (grOrderDtl.containsKey("S_39_NO")) {
						orderdtl.S_39_NO = grOrderDtl.get("S_39_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_39_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_3_NO")) {
						orderdtl.S_3_NO = grOrderDtl.get("S_3_NO") != null ? ParserUtils.getLong(grOrderDtl, "S_3_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_4")) {
						orderdtl.S_4 = grOrderDtl.get("S_4") != null ? ParserUtils.getString(grOrderDtl, "S_4") : null;
					}
					if (grOrderDtl.containsKey("S_40")) {
						orderdtl.S_40 = grOrderDtl.get("S_40") != null ? ParserUtils.getString(grOrderDtl, "S_40")
								: null;
					}
					if (grOrderDtl.containsKey("S_40_NO")) {
						orderdtl.S_40_NO = grOrderDtl.get("S_40_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_40_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_41")) {
						orderdtl.S_41 = grOrderDtl.get("S_41") != null ? ParserUtils.getString(grOrderDtl, "S_41")
								: null;
					}
					if (grOrderDtl.containsKey("S_41_NO")) {
						orderdtl.S_41_NO = grOrderDtl.get("S_41_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_41_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_42")) {
						orderdtl.S_42 = grOrderDtl.get("S_42") != null ? ParserUtils.getString(grOrderDtl, "S_42")
								: null;
					}
					if (grOrderDtl.containsKey("S_42_NO")) {
						orderdtl.S_42_NO = grOrderDtl.get("S_42_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_42_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_43")) {
						orderdtl.S_43 = grOrderDtl.get("S_43") != null ? ParserUtils.getString(grOrderDtl, "S_43")
								: null;
					}
					if (grOrderDtl.containsKey("S_43_NO")) {
						orderdtl.S_43_NO = grOrderDtl.get("S_43_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_43_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_44")) {
						orderdtl.S_44 = grOrderDtl.get("S_44") != null ? ParserUtils.getString(grOrderDtl, "S_44")
								: null;
					}
					if (grOrderDtl.containsKey("S_44_NO")) {
						orderdtl.S_44_NO = grOrderDtl.get("S_44_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_44_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_45")) {
						orderdtl.S_45 = grOrderDtl.get("S_45") != null ? ParserUtils.getString(grOrderDtl, "S_45")
								: null;
					}
					if (grOrderDtl.containsKey("S_45_NO")) {
						orderdtl.S_45_NO = grOrderDtl.get("S_45_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_45_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_46")) {
						orderdtl.S_46 = grOrderDtl.get("S_46") != null ? ParserUtils.getString(grOrderDtl, "S_46")
								: null;
					}
					if (grOrderDtl.containsKey("S_46_NO")) {
						orderdtl.S_46_NO = grOrderDtl.get("S_46_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_46_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_47")) {
						orderdtl.S_47 = grOrderDtl.get("S_47") != null ? ParserUtils.getString(grOrderDtl, "S_47")
								: null;
					}
					if (grOrderDtl.containsKey("S_47_NO")) {
						orderdtl.S_47_NO = grOrderDtl.get("S_47_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_47_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_48")) {
						orderdtl.S_48 = grOrderDtl.get("S_48") != null ? ParserUtils.getString(grOrderDtl, "S_48")
								: null;
					}
					if (grOrderDtl.containsKey("S_48_NO")) {
						orderdtl.S_48_NO = grOrderDtl.get("S_48_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_48_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_49")) {
						orderdtl.S_49 = grOrderDtl.get("S_49") != null ? ParserUtils.getString(grOrderDtl, "S_49")
								: null;
					}
					if (grOrderDtl.containsKey("S_49_NO")) {
						orderdtl.S_49_NO = grOrderDtl.get("S_49_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_49_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_4_NO")) {
						orderdtl.S_4_NO = grOrderDtl.get("S_4_NO") != null ? ParserUtils.getLong(grOrderDtl, "S_4_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_5")) {
						orderdtl.S_5 = grOrderDtl.get("S_5") != null ? ParserUtils.getString(grOrderDtl, "S_5") : null;
					}
					if (grOrderDtl.containsKey("S_50")) {
						orderdtl.S_50 = grOrderDtl.get("S_50") != null ? ParserUtils.getString(grOrderDtl, "S_50")
								: null;
					}
					if (grOrderDtl.containsKey("S_50_NO")) {
						orderdtl.S_50_NO = grOrderDtl.get("S_50_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_50_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_51")) {
						orderdtl.S_51 = grOrderDtl.get("S_51") != null ? ParserUtils.getString(grOrderDtl, "S_51")
								: null;
					}
					if (grOrderDtl.containsKey("S_51_NO")) {
						orderdtl.S_51_NO = grOrderDtl.get("S_51_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_51_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_52")) {
						orderdtl.S_52 = grOrderDtl.get("S_52") != null ? ParserUtils.getString(grOrderDtl, "S_52")
								: null;
					}
					if (grOrderDtl.containsKey("S_52_NO")) {
						orderdtl.S_52_NO = grOrderDtl.get("S_52_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_52_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_53")) {
						orderdtl.S_53 = grOrderDtl.get("S_53") != null ? ParserUtils.getString(grOrderDtl, "S_53")
								: null;
					}
					if (grOrderDtl.containsKey("S_53_NO")) {
						orderdtl.S_53_NO = grOrderDtl.get("S_53_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_53_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_54")) {
						orderdtl.S_54 = grOrderDtl.get("S_54") != null ? ParserUtils.getString(grOrderDtl, "S_54")
								: null;
					}
					if (grOrderDtl.containsKey("S_54_NO")) {
						orderdtl.S_54_NO = grOrderDtl.get("S_54_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_54_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_55")) {
						orderdtl.S_55 = grOrderDtl.get("S_55") != null ? ParserUtils.getString(grOrderDtl, "S_55")
								: null;
					}
					if (grOrderDtl.containsKey("S_55_NO")) {
						orderdtl.S_55_NO = grOrderDtl.get("S_55_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_55_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_56")) {
						orderdtl.S_56 = grOrderDtl.get("S_56") != null ? ParserUtils.getString(grOrderDtl, "S_56")
								: null;
					}
					if (grOrderDtl.containsKey("S_56_NO")) {
						orderdtl.S_56_NO = grOrderDtl.get("S_56_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_56_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_57")) {
						orderdtl.S_57 = grOrderDtl.get("S_57") != null ? ParserUtils.getString(grOrderDtl, "S_57")
								: null;
					}
					if (grOrderDtl.containsKey("S_57_NO")) {
						orderdtl.S_57_NO = grOrderDtl.get("S_57_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_57_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_58")) {
						orderdtl.S_58 = grOrderDtl.get("S_58") != null ? ParserUtils.getString(grOrderDtl, "S_58")
								: null;
					}
					if (grOrderDtl.containsKey("S_58_NO")) {
						orderdtl.S_58_NO = grOrderDtl.get("S_58_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_58_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_59")) {
						orderdtl.S_59 = grOrderDtl.get("S_59") != null ? ParserUtils.getString(grOrderDtl, "S_59")
								: null;
					}
					if (grOrderDtl.containsKey("S_59_NO")) {
						orderdtl.S_59_NO = grOrderDtl.get("S_59_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_59_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_5_NO")) {
						orderdtl.S_5_NO = grOrderDtl.get("S_5_NO") != null ? ParserUtils.getLong(grOrderDtl, "S_5_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_6")) {
						orderdtl.S_6 = grOrderDtl.get("S_6") != null ? ParserUtils.getString(grOrderDtl, "S_6") : null;
					}
					if (grOrderDtl.containsKey("S_60")) {
						orderdtl.S_60 = grOrderDtl.get("S_60") != null ? ParserUtils.getString(grOrderDtl, "S_60")
								: null;
					}
					if (grOrderDtl.containsKey("S_60_NO")) {
						orderdtl.S_60_NO = grOrderDtl.get("S_60_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_60_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_61")) {
						orderdtl.S_61 = grOrderDtl.get("S_61") != null ? ParserUtils.getString(grOrderDtl, "S_61")
								: null;
					}
					if (grOrderDtl.containsKey("S_61_NO")) {
						orderdtl.S_61_NO = grOrderDtl.get("S_61_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_61_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_62")) {
						orderdtl.S_62 = grOrderDtl.get("S_62") != null ? ParserUtils.getString(grOrderDtl, "S_62")
								: null;
					}
					if (grOrderDtl.containsKey("S_62_NO")) {
						orderdtl.S_62_NO = grOrderDtl.get("S_62_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_62_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_63")) {
						orderdtl.S_63 = grOrderDtl.get("S_63") != null ? ParserUtils.getString(grOrderDtl, "S_63")
								: null;
					}
					if (grOrderDtl.containsKey("S_63_NO")) {
						orderdtl.S_63_NO = grOrderDtl.get("S_63_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_63_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_64")) {
						orderdtl.S_64 = grOrderDtl.get("S_64") != null ? ParserUtils.getString(grOrderDtl, "S_64")
								: null;
					}
					if (grOrderDtl.containsKey("S_64_NO")) {
						orderdtl.S_64_NO = grOrderDtl.get("S_64_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_64_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_65")) {
						orderdtl.S_65 = grOrderDtl.get("S_65") != null ? ParserUtils.getString(grOrderDtl, "S_65")
								: null;
					}
					if (grOrderDtl.containsKey("S_65_NO")) {
						orderdtl.S_65_NO = grOrderDtl.get("S_65_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_65_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_66")) {
						orderdtl.S_66 = grOrderDtl.get("S_66") != null ? ParserUtils.getString(grOrderDtl, "S_66")
								: null;
					}
					if (grOrderDtl.containsKey("S_66_NO")) {
						orderdtl.S_66_NO = grOrderDtl.get("S_66_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_66_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_67")) {
						orderdtl.S_67 = grOrderDtl.get("S_67") != null ? ParserUtils.getString(grOrderDtl, "S_67")
								: null;
					}
					if (grOrderDtl.containsKey("S_67_NO")) {
						orderdtl.S_67_NO = grOrderDtl.get("S_67_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_67_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_68")) {
						orderdtl.S_68 = grOrderDtl.get("S_68") != null ? ParserUtils.getString(grOrderDtl, "S_68")
								: null;
					}
					if (grOrderDtl.containsKey("S_68_NO")) {
						orderdtl.S_68_NO = grOrderDtl.get("S_68_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_68_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_69")) {
						orderdtl.S_69 = grOrderDtl.get("S_69") != null ? ParserUtils.getString(grOrderDtl, "S_69")
								: null;
					}
					if (grOrderDtl.containsKey("S_69_NO")) {
						orderdtl.S_69_NO = grOrderDtl.get("S_69_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_69_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_6_NO")) {
						orderdtl.S_6_NO = grOrderDtl.get("S_6_NO") != null ? ParserUtils.getLong(grOrderDtl, "S_6_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_7")) {
						orderdtl.S_7 = grOrderDtl.get("S_7") != null ? ParserUtils.getString(grOrderDtl, "S_7") : null;
					}
					if (grOrderDtl.containsKey("S_70")) {
						orderdtl.S_70 = grOrderDtl.get("S_70") != null ? ParserUtils.getString(grOrderDtl, "S_70")
								: null;
					}
					if (grOrderDtl.containsKey("S_70_NO")) {
						orderdtl.S_70_NO = grOrderDtl.get("S_70_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_70_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_71")) {
						orderdtl.S_71 = grOrderDtl.get("S_71") != null ? ParserUtils.getString(grOrderDtl, "S_71")
								: null;
					}
					if (grOrderDtl.containsKey("S_71_NO")) {
						orderdtl.S_71_NO = grOrderDtl.get("S_71_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_71_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_72")) {
						orderdtl.S_72 = grOrderDtl.get("S_72") != null ? ParserUtils.getString(grOrderDtl, "S_72")
								: null;
					}
					if (grOrderDtl.containsKey("S_72_NO")) {
						orderdtl.S_72_NO = grOrderDtl.get("S_72_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_72_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_73")) {
						orderdtl.S_73 = grOrderDtl.get("S_73") != null ? ParserUtils.getString(grOrderDtl, "S_73")
								: null;
					}
					if (grOrderDtl.containsKey("S_73_NO")) {
						orderdtl.S_73_NO = grOrderDtl.get("S_73_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_73_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_74")) {
						orderdtl.S_74 = grOrderDtl.get("S_74") != null ? ParserUtils.getString(grOrderDtl, "S_74")
								: null;
					}
					if (grOrderDtl.containsKey("S_74_NO")) {
						orderdtl.S_74_NO = grOrderDtl.get("S_74_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_74_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_75")) {
						orderdtl.S_75 = grOrderDtl.get("S_75") != null ? ParserUtils.getString(grOrderDtl, "S_75")
								: null;
					}
					if (grOrderDtl.containsKey("S_75_NO")) {
						orderdtl.S_75_NO = grOrderDtl.get("S_75_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_75_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_76")) {
						orderdtl.S_76 = grOrderDtl.get("S_76") != null ? ParserUtils.getString(grOrderDtl, "S_76")
								: null;
					}
					if (grOrderDtl.containsKey("S_76_NO")) {
						orderdtl.S_76_NO = grOrderDtl.get("S_76_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_76_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_77")) {
						orderdtl.S_77 = grOrderDtl.get("S_77") != null ? ParserUtils.getString(grOrderDtl, "S_77")
								: null;
					}
					if (grOrderDtl.containsKey("S_77_NO")) {
						orderdtl.S_77_NO = grOrderDtl.get("S_77_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_77_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_78")) {
						orderdtl.S_78 = grOrderDtl.get("S_78") != null ? ParserUtils.getString(grOrderDtl, "S_78")
								: null;
					}
					if (grOrderDtl.containsKey("S_78_NO")) {
						orderdtl.S_78_NO = grOrderDtl.get("S_78_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_78_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_79")) {
						orderdtl.S_79 = grOrderDtl.get("S_79") != null ? ParserUtils.getString(grOrderDtl, "S_79")
								: null;
					}
					if (grOrderDtl.containsKey("S_79_NO")) {
						orderdtl.S_79_NO = grOrderDtl.get("S_79_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_79_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_7_NO")) {
						orderdtl.S_7_NO = grOrderDtl.get("S_7_NO") != null ? ParserUtils.getLong(grOrderDtl, "S_7_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_8")) {
						orderdtl.S_8 = grOrderDtl.get("S_8") != null ? ParserUtils.getString(grOrderDtl, "S_8") : null;
					}
					if (grOrderDtl.containsKey("S_80")) {
						orderdtl.S_80 = grOrderDtl.get("S_80") != null ? ParserUtils.getString(grOrderDtl, "S_80")
								: null;
					}
					if (grOrderDtl.containsKey("S_80_NO")) {
						orderdtl.S_80_NO = grOrderDtl.get("S_80_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_80_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_81")) {
						orderdtl.S_81 = grOrderDtl.get("S_81") != null ? ParserUtils.getString(grOrderDtl, "S_81")
								: null;
					}
					if (grOrderDtl.containsKey("S_81_NO")) {
						orderdtl.S_81_NO = grOrderDtl.get("S_81_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_81_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_82")) {
						orderdtl.S_82 = grOrderDtl.get("S_82") != null ? ParserUtils.getString(grOrderDtl, "S_82")
								: null;
					}
					if (grOrderDtl.containsKey("S_82_NO")) {
						orderdtl.S_82_NO = grOrderDtl.get("S_82_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_82_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_83")) {
						orderdtl.S_83 = grOrderDtl.get("S_83") != null ? ParserUtils.getString(grOrderDtl, "S_83")
								: null;
					}
					if (grOrderDtl.containsKey("S_83_NO")) {
						orderdtl.S_83_NO = grOrderDtl.get("S_83_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_83_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_84")) {
						orderdtl.S_84 = grOrderDtl.get("S_84") != null ? ParserUtils.getString(grOrderDtl, "S_84")
								: null;
					}
					if (grOrderDtl.containsKey("S_84_NO")) {
						orderdtl.S_84_NO = grOrderDtl.get("S_84_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_84_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_85")) {
						orderdtl.S_85 = grOrderDtl.get("S_85") != null ? ParserUtils.getString(grOrderDtl, "S_85")
								: null;
					}
					if (grOrderDtl.containsKey("S_85_NO")) {
						orderdtl.S_85_NO = grOrderDtl.get("S_85_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_85_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_86")) {
						orderdtl.S_86 = grOrderDtl.get("S_86") != null ? ParserUtils.getString(grOrderDtl, "S_86")
								: null;
					}
					if (grOrderDtl.containsKey("S_86_NO")) {
						orderdtl.S_86_NO = grOrderDtl.get("S_86_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_86_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_87")) {
						orderdtl.S_87 = grOrderDtl.get("S_87") != null ? ParserUtils.getString(grOrderDtl, "S_87")
								: null;
					}
					if (grOrderDtl.containsKey("S_87_NO")) {
						orderdtl.S_87_NO = grOrderDtl.get("S_87_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_87_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_88")) {
						orderdtl.S_88 = grOrderDtl.get("S_88") != null ? ParserUtils.getString(grOrderDtl, "S_88")
								: null;
					}
					if (grOrderDtl.containsKey("S_88_NO")) {
						orderdtl.S_88_NO = grOrderDtl.get("S_88_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_88_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_89")) {
						orderdtl.S_89 = grOrderDtl.get("S_89") != null ? ParserUtils.getString(grOrderDtl, "S_89")
								: null;
					}
					if (grOrderDtl.containsKey("S_89_NO")) {
						orderdtl.S_89_NO = grOrderDtl.get("S_89_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_89_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_8_NO")) {
						orderdtl.S_8_NO = grOrderDtl.get("S_8_NO") != null ? ParserUtils.getLong(grOrderDtl, "S_8_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_9")) {
						orderdtl.S_9 = grOrderDtl.get("S_9") != null ? ParserUtils.getString(grOrderDtl, "S_9") : null;
					}
					if (grOrderDtl.containsKey("S_90")) {
						orderdtl.S_90 = grOrderDtl.get("S_90") != null ? ParserUtils.getString(grOrderDtl, "S_90")
								: null;
					}
					if (grOrderDtl.containsKey("S_90_NO")) {
						orderdtl.S_90_NO = grOrderDtl.get("S_90_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_90_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_91")) {
						orderdtl.S_91 = grOrderDtl.get("S_91") != null ? ParserUtils.getString(grOrderDtl, "S_91")
								: null;
					}
					if (grOrderDtl.containsKey("S_91_NO")) {
						orderdtl.S_91_NO = grOrderDtl.get("S_91_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_91_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_92")) {
						orderdtl.S_92 = grOrderDtl.get("S_92") != null ? ParserUtils.getString(grOrderDtl, "S_92")
								: null;
					}
					if (grOrderDtl.containsKey("S_92_NO")) {
						orderdtl.S_92_NO = grOrderDtl.get("S_92_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_92_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_93")) {
						orderdtl.S_93 = grOrderDtl.get("S_93") != null ? ParserUtils.getString(grOrderDtl, "S_93")
								: null;
					}
					if (grOrderDtl.containsKey("S_93_NO")) {
						orderdtl.S_93_NO = grOrderDtl.get("S_93_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_93_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_94")) {
						orderdtl.S_94 = grOrderDtl.get("S_94") != null ? ParserUtils.getString(grOrderDtl, "S_94")
								: null;
					}
					if (grOrderDtl.containsKey("S_94_NO")) {
						orderdtl.S_94_NO = grOrderDtl.get("S_94_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_94_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_95")) {
						orderdtl.S_95 = grOrderDtl.get("S_95") != null ? ParserUtils.getString(grOrderDtl, "S_95")
								: null;
					}
					if (grOrderDtl.containsKey("S_95_NO")) {
						orderdtl.S_95_NO = grOrderDtl.get("S_95_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_95_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_96")) {
						orderdtl.S_96 = grOrderDtl.get("S_96") != null ? ParserUtils.getString(grOrderDtl, "S_96")
								: null;
					}
					if (grOrderDtl.containsKey("S_96_NO")) {
						orderdtl.S_96_NO = grOrderDtl.get("S_96_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_96_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_97")) {
						orderdtl.S_97 = grOrderDtl.get("S_97") != null ? ParserUtils.getString(grOrderDtl, "S_97")
								: null;
					}
					if (grOrderDtl.containsKey("S_97_NO")) {
						orderdtl.S_97_NO = grOrderDtl.get("S_97_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_97_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_98")) {
						orderdtl.S_98 = grOrderDtl.get("S_98") != null ? ParserUtils.getString(grOrderDtl, "S_98")
								: null;
					}
					if (grOrderDtl.containsKey("S_98_NO")) {
						orderdtl.S_98_NO = grOrderDtl.get("S_98_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_98_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_99")) {
						orderdtl.S_99 = grOrderDtl.get("S_99") != null ? ParserUtils.getString(grOrderDtl, "S_99")
								: null;
					}
					if (grOrderDtl.containsKey("S_99_NO")) {
						orderdtl.S_99_NO = grOrderDtl.get("S_99_NO") != null
								? ParserUtils.getLong(grOrderDtl, "S_99_NO")
								: null;
					}
					if (grOrderDtl.containsKey("S_9_NO")) {
						orderdtl.S_9_NO = grOrderDtl.get("S_9_NO") != null ? ParserUtils.getLong(grOrderDtl, "S_9_NO")
								: null;
					}

					if (grOrderDtl.containsKey("CLOSE_DATE")) {
						orderdtl.CLOSE_DATE = grOrderDtl.get("CLOSE_DATE") != null
								? ParserUtils.getDate(grOrderDtl, "CLOSE_DATE")
								: null;
					}

					if (grOrderDtl.containsKey("CLOSE_BY")) {
						orderdtl.CLOSE_BY = grOrderDtl.get("CLOSE_BY") != null
								? ParserUtils.getLong(grOrderDtl, "CLOSE_BY")
								: null;
					}

				} else {
					orderdtl = mapper.convertValue(grOrderDtl, GrOrderdtl.class);
				}

				master.GR_ORDERDTL.add(orderdtl);
			}

		}

		if (params.containsKey("GR_ORDERINSTRUCTION")) {
			master.GR_ORDERINSTRUCTION = new ArrayList<>();
			ObjectMapper mapper = new ObjectMapper();
			mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

			for (Map<String, Object> orderinstruction : grOrderInstructions) {
				GrOrderinstruction grOrderinstruction = null;
				if (ParserUtils.getLong(orderinstruction, "ORDERINSTRUCTION_NO") != null
						&& ParserUtils.getLong(orderinstruction, "SQL_STATE") == 2) {
					Optional<GrOrderinstruction> orderOmstructionOpt = grOrderinstructionRepo
							.findById(ParserUtils.getLong(orderinstruction, "ORDERINSTRUCTION_NO"));
					if (orderOmstructionOpt.isPresent()) {
						grOrderinstruction = orderOmstructionOpt.get();
					}

					if (orderinstruction.containsKey("ORDER_SL")) {
						grOrderinstruction.ORDER_SL = orderinstruction.get("ORDER_SL") != null
								? ParserUtils.getLong(orderinstruction, "ORDER_SL")
								: null;
					}

					if (orderinstruction.containsKey("ORDERINSTRUCTION_NO")) {
						grOrderinstruction.ORDERINSTRUCTION_NO = orderinstruction.get("ORDERINSTRUCTION_NO") != null
								? ParserUtils.getLong(orderinstruction, "ORDERINSTRUCTION_NO")
								: null;
					}

					if (orderinstruction.containsKey("ORDER_NO")) {
						grOrderinstruction.ORDER_NO = orderinstruction.get("ORDER_NO") != null
								? ParserUtils.getLong(orderinstruction, "ORDER_NO")
								: null;
					}

					if (orderinstruction.containsKey("INSTRUCTION_DETAIL")) {
						grOrderinstruction.INSTRUCTION_DETAIL = orderinstruction.get("INSTRUCTION_DETAIL") != null
								? ParserUtils.getString(orderinstruction, "INSTRUCTION_DETAIL")
								: null;
					}

				} else {
					grOrderinstruction = mapper.convertValue(orderinstruction, GrOrderinstruction.class);
				}

				master.GR_ORDERINSTRUCTION.add(grOrderinstruction);
			}

		}

		if (params.containsKey("GR_ORDERPROCESS")) {
			master.GR_ORDERPROCESS = new ArrayList<>();
			ObjectMapper mapper = new ObjectMapper();
			mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

			for (Map<String, Object> orderProcess : grOrderProcess) {
				GrOrderprocess grOrderprocess = null;
				if (ParserUtils.getLong(orderProcess, "ORDERPROCESS_NO") != null
						&& ParserUtils.getLong(orderProcess, "SQL_STATE") == 2) {
					Optional<GrOrderprocess> orderProcessOpt = grOrderprocessRepo
							.findById(ParserUtils.getLong(orderProcess, "ORDERPROCESS_NO"));
					if (orderProcessOpt.isPresent()) {
						grOrderprocess = orderProcessOpt.get();
					}

					if (orderProcess.containsKey("ORDERPROCESS_NO")) {
						grOrderprocess.ORDERPROCESS_NO = orderProcess.get("ORDERPROCESS_NO") != null
								? ParserUtils.getLong(orderProcess, "ORDERPROCESS_NO")
								: null;
					}
					if (orderProcess.containsKey("ORDER_SL")) {
						grOrderprocess.ORDER_SL = orderProcess.get("ORDER_SL") != null
								? ParserUtils.getLong(orderProcess, "ORDER_SL")
								: null;
					}
					if (orderProcess.containsKey("PROCESS_NO")) {
						grOrderprocess.PROCESS_NO = orderProcess.get("PROCESS_NO") != null
								? ParserUtils.getLong(orderProcess, "PROCESS_NO")
								: null;
					}
					if (orderProcess.containsKey("ORDER_NO")) {
						grOrderprocess.ORDER_NO = orderProcess.get("ORDER_NO") != null
								? ParserUtils.getLong(orderProcess, "ORDER_NO")
								: null;
					}
					if (orderProcess.containsKey("REF_ORDERPROCESS_NO")) {
						grOrderprocess.REF_ORDERPROCESS_NO = orderProcess.get("REF_ORDERPROCESS_NO") != null
								? ParserUtils.getLong(orderProcess, "REF_ORDERPROCESS_NO")
								: null;
					}

				} else {
					grOrderprocess = mapper.convertValue(orderProcess, GrOrderprocess.class);
				}

				master.GR_ORDERPROCESS.add(grOrderprocess);
			}

		}

		if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			master = modelService.save(grOrderRepo, master);
		}
		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(grOrderRepo, master);
		}
		if (master.GR_ORDERDTL != null) {

//            for (GrOrderdtl dtl : master.GR_ORDERDTL) {
//
//                if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
//                    dtl = modelService.save(grOrderdtlRepo, dtl);
//                }
//
//                if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
//                    modelService.bindAccessInfoWithNoWhenInsert(dtl);
//                    dtl = modelService.save(grOrderdtlRepo, dtl);
//                }
//
//                if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
//                    grOrderdtlRepo.deleteById(dtl.ORDERDTL_NO);
//                }
//
//                master.GR_ORDERDTL.add(dtl);
//            }

			master.GR_ORDERDTL = modelService.saveDtls(grOrderdtlRepo, master, master.GR_ORDERDTL);
		}
		if (master.GR_ORDERPROCESS != null) {
			master.GR_ORDERPROCESS = modelService.saveDtls(grOrderprocessRepo, master, master.GR_ORDERPROCESS);
		}
		if (master.GR_ORDERINSTRUCTION != null) {
			master.GR_ORDERINSTRUCTION = modelService.saveDtls(grOrderinstructionRepo, master,
					master.GR_ORDERINSTRUCTION);
		}
		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			grOrderRepo.deleteById(master.pickNo());
		}
		return master;
	}

	@Transactional
	public List<GrOrdersize> grOrdersizeList(List<GrOrdersize> data) {
		return modelService.saveDtls(grOrdersizeRepo, data);
	}

	@Transactional
	public GrOrdercolor orderColorSingle(GrOrdercolor data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grOrdercolorRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(grOrdercolorRepo, data);
		}
		if (data.GR_ORDER_WASHPROCESS != null) {
			data.GR_ORDER_WASHPROCESS = modelService.saveDtls(grOrderWashprocessRepo, data, data.GR_ORDER_WASHPROCESS);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grOrdercolorRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public GrOrderWashprocessTp grOrderWashprocessTpSingle(GrOrderWashprocessTp data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grOrderWashprocessTpRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(grOrderWashprocessTpRepo, data);
		}
		if (data.GR_ORDER_WASHPROCESS_TPDTL != null) {
			data.GR_ORDER_WASHPROCESS_TPDTL = modelService.saveDtls(grOrderWashprocessTpdtlRepo, data,
					data.GR_ORDER_WASHPROCESS_TPDTL);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grOrderWashprocessTpRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public GrOrderprocesstemplate grOrderprocesstemplateSingle(GrOrderprocesstemplate data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grOrderprocesstemplateRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(grOrderprocesstemplateRepo, data);
		}
		if (data.GR_ORDERPROCESSTEMPLATEDTL != null) {
			data.GR_ORDERPROCESSTEMPLATEDTL = modelService.saveDtls(grOrderprocesstemplatedtlRepo, data,
					data.GR_ORDERPROCESSTEMPLATEDTL);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grOrderprocesstemplateRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public List<GrOrdercolor> grOrdercolorList(List<GrOrdercolor> data) {
		return modelService.saveDtls(grOrdercolorRepo, data);
	}

	@Transactional
	public List<GrOrderWashprocess> grOrderWashprocessList(List<GrOrderWashprocess> data) {
		return modelService.saveDtls(grOrderWashprocessRepo, data);
	}

	@Transactional
	public List<GrOrdercolorsize> grOrderColorSizeList(List<GrOrdercolorsize> data) {
		return modelService.saveDtls(grOrdercolorsizeRepo, data);
	}

	@Transactional
	public List<Map<String, Object>> saveGrOrderWashsupplierList(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(grOrderWashsupplierRepo, request,
				GrOrderWashsupplier.class);
		return response;
	}

	@Transactional
	public Map<String, Object> saveGrOrderdtl(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrOrderdtl.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrOrderdtl master = objectMapper.convertValue(masterData, GrOrderdtl.class);

		if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrOrderdtl.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = saveOrdersizedtl(master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), GrOrdersizedtl.class);

			request.put("DTL_LIST", dtlList);
		}

		dao.gr1303OrderColorSizeUpdate(request);

		return request;

	}

	private <M extends Model, N extends Model> List<Map<String, Object>> saveOrdersizedtl(GrOrderdtl master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			GrOrdersizedtl dtl = objectMapper.convertValue(dtlData, GrOrdersizedtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.ORDERDTL_NO = master.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(dtl);

				dtl = modelService.save(ordersizedtlRepo, dtl);
				ordersizedtlRepo.flush();
				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("ORDERDTL_NO", dtl.ORDERDTL_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				int result = commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				if (result == 0) {
					throw new RuntimeException("Update failed!");
				}
				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				ordersizedtlRepo.deleteById(dtl.pickNo());
				ordersizedtlRepo.flush();
			}
		}

		return responseList;
	}

	@Transactional
	public AppResponse saveGrHmOrderdtl(GrHrOrderdtlDto dto) {
		String token = null;
		GrHmConfig dbConfig = null;
		Map map = new HashMap<>();
		try {
			List<GrHmConfig> configTable = configRepo.findAll();
			if (configTable != null && configTable.size() != 0) {
				dbConfig = configTable.get(0);
			} else {
				throw new IllegalAccessError("Please setup configuration correctly in DB.");
			}

			ResponseEntity<Map> getToken = getToken(dbConfig);

			if (getToken != null && getToken.getBody() != null && getToken.getBody().get("access_token") != null) {
				token = getToken.getBody().get("access_token").toString();
			} else {
				return AppResponse.build(HttpStatus.NOT_FOUND).message("Failed to retrieve access token").body(null);
			}

			ResponseEntity<String> response = getOrderDtlData(token, dto, dbConfig);
			ObjectMapper mapper = new ObjectMapper();
			map = mapper.readValue(response.getBody(), Map.class);

			saveGrHmOrderdetails(map, dto);

		} catch (HttpClientErrorException e) {
			logger.error("HTTP Error: {} - {}", e.getStatusCode(), e.getResponseBodyAsString());
			return AppResponse.build(e.getStatusCode()).message("Error fetching order details")
					.body(e.getResponseBodyAsString());
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Error fetching order details", e);
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).message("Failed to fetch order details")
					.body(e.getMessage());
		}
		return AppResponse.build(HttpStatus.OK).message("Success").body(map);
	}

	public ResponseEntity<Map> getToken(GrHmConfig dbConfig) {
		String url = dbConfig.LOGIN_TOKEN_URL;

		MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
		formData.add("client_id", dbConfig.CLIENT_ID);
		formData.add("client_secret", dbConfig.CLIENT_SECRET);
		formData.add("grant_type", dbConfig.GRANT_TYPE);
		formData.add("scope", dbConfig.SCOPE);

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
		HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(formData, headers);

		ResponseEntity<Map> response = restTemplate.exchange(url, HttpMethod.POST, request, Map.class);
		return response;
	}

	public ResponseEntity<String> getOrderDtlData(String token, GrHrOrderdtlDto dto, GrHmConfig dbConfig) {
		String url = dbConfig.ORDER_API_URL + dto.ORDER_NO + "/" + dto.SEASON;

		HttpHeaders headers = new HttpHeaders();
		headers.set("Ocp-Apim-Subscription-Key", dbConfig.OCP_APIM_SUBSCRIPTION_KEY);
		headers.set("Authorization", "Bearer " + token.trim());
		headers.set("Accept", "application/json");

		HttpEntity<Void> request = new HttpEntity<>(headers);

		logger.info("Calling URL: {}", url);
		logger.info("Headers: {}", headers);

		ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, request, String.class);

		return response;

	}

	@Transactional
	public AppResponse saveGrHmOrderdetails(Map<String, Object> orderMap, GrHrOrderdtlDto dto) {
		try {
			List<Map<String, Object>> orderDtlList = (List<Map<String, Object>>) orderMap.get("orderDetails");

			for (Map<String, Object> request : orderDtlList) {

				Map<String, Object> masterData = modelService.filterByEntity(request, GrHmOrderDetails.class);
				ObjectMapper objectMapper = new ObjectMapper();
				GrHmOrderDetails master = objectMapper.convertValue(masterData, GrHmOrderDetails.class);
				Long masterPk = orderDetailsRepo.getPrimaryKey();
				master.setOrderDetailsNo(masterPk);

				if (request.get("averageBuyPrice") != null) {
					Map<String, Object> abp = (Map<String, Object>) request.get("averageBuyPrice");
					if (abp.get("amount") != null) {
						master.setAmount(Double.valueOf(abp.get("amount").toString()));
					}
					if (abp.get("currencyISOCode") != null) {
						master.setCurrencyIsoCode(abp.get("currencyISOCode").toString());
					}
				}

				master.setHmOrderNo(Long.valueOf(dto.ORDER_NO));
				master.setHmSeasonNo(Long.valueOf(dto.SEASON));

				master.SS_CREATED_ON = DateUtils.getCurrentDate();
				master.SS_CREATOR = auth.getUserNo();
				orderDetailsRepo.save(master);

				request.put("grHmOrderDetailsNo", masterPk);

				if (request.get("articles") != null) {
					List<Map<String, Object>> dtlList = saveArticleDtls(request, master,
							(List<Map<String, Object>>) request.get("articles"), GrHmArticles.class, dto);

					request.put("articles", dtlList);
				}

				if (request.get("deliveries") != null) {
					List<Map<String, Object>> dtlList = saveDeliveriesDtls(request, master,
							(List<Map<String, Object>>) request.get("deliveries"), GrHmDeliveries.class, dto);

					request.put("deliveries", dtlList);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Error to save order details", e);
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}

		return AppResponse.build(HttpStatus.OK).message("Success!").body(request);

	}

	private <M extends Model, N extends Model> List<Map<String, Object>> saveArticleDtls(Map<String, Object> request,
			GrHmOrderDetails master, List<Map<String, Object>> dtlList, Class<N> entityClass, GrHrOrderdtlDto dto) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			GrHmArticles dtl = objectMapper.convertValue(dtlData, GrHmArticles.class);

			Long pk = articlesRepo.getPrimaryKey();
			dtl.setArticlesNo(pk);
			dtl.setOrderDetailsNo(master.getOrderDetailsNo());
			dtl.setHmOrderNo(Long.valueOf(dto.ORDER_NO));
			dtl.setHmSeasonNo(Long.valueOf(dto.SEASON));

			dtl.SS_CREATED_ON = DateUtils.getCurrentDate();
			dtl.SS_CREATOR = auth.getUserNo();
			articlesRepo.save(dtl);

			data.put("grHmArticlesNo", pk);
			data.put("grHmOrderDetailsNo", master.getOrderDetailsNo());
			responseList.add(data);

		}
		return responseList;
	}

	private <M extends Model, N extends Model> List<Map<String, Object>> saveDeliveriesDtls(Map<String, Object> request,
			GrHmOrderDetails master, List<Map<String, Object>> dtlList, Class<N> entityClass, GrHrOrderdtlDto dto) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			GrHmDeliveries dtl = objectMapper.convertValue(dtlData, GrHmDeliveries.class);

			Long pk = deliveriesRepo.getPrimaryKey();
			dtl.setDeliveriesNo(pk);
			dtl.setOrderDetailsNo(master.getOrderDetailsNo());
			dtl.setHmOrderNo(Long.valueOf(dto.ORDER_NO));
			dtl.setHmSeasonNo(Long.valueOf(dto.SEASON));

			dtl.SS_CREATED_ON = DateUtils.getCurrentDate();
			dtl.SS_CREATOR = auth.getUserNo();
			deliveriesRepo.save(dtl);

			data.put("grHmDeliveriesNo", pk);
			data.put("grHmOrderDetailsNo", master.getOrderDetailsNo());
			responseList.add(data);

			if (data.get("articleDeliveries") != null) {
				List<Map<String, Object>> adList = saveArticleDeliveriesDtl(data, dtl,
						(List<Map<String, Object>>) data.get("articleDeliveries"), GrHmArticlesDeliveries.class, dto);

				data.put("articleDeliveries", dtlList);
			}

		}
		return responseList;
	}

	private <M extends Model, N extends Model> List<Map<String, Object>> saveArticleDeliveriesDtl(
			Map<String, Object> request, GrHmDeliveries master, List<Map<String, Object>> dtlList, Class<N> entityClass,
			GrHrOrderdtlDto dto) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			GrHmArticlesDeliveries dtl = objectMapper.convertValue(dtlData, GrHmArticlesDeliveries.class);

			Long pk = articlesDeliveriesRepo.getPrimaryKey();
			dtl.setArticleDeliveriesNo(pk);
			dtl.setDeliveriesNo(master.getDeliveriesNo());
			dtl.setHmOrderNo(Long.valueOf(dto.ORDER_NO));
			dtl.setHmSeasonNo(Long.valueOf(dto.SEASON));

			dtl.SS_CREATED_ON = DateUtils.getCurrentDate();
			dtl.SS_CREATOR = auth.getUserNo();
			articlesDeliveriesRepo.save(dtl);

			data.put("grHmArticleDeliveriesNo", pk);
			data.put("grHmDeliveriesNo", master.getDeliveriesNo());
			responseList.add(data);

			if (data.get("variants") != null) {
				List<Map<String, Object>> adList = saveVariantsDtl(data, dtl,
						(List<Map<String, Object>>) data.get("variants"), GrHmVariants.class, dto);

				data.put("variants", dtlList);
			}

		}
		return responseList;
	}

	private <M extends Model, N extends Model> List<Map<String, Object>> saveVariantsDtl(Map<String, Object> request,
			GrHmArticlesDeliveries master, List<Map<String, Object>> dtlList, Class<N> entityClass,
			GrHrOrderdtlDto dto) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			GrHmVariants dtl = objectMapper.convertValue(dtlData, GrHmVariants.class);

			Long pk = variantsRepo.getPrimaryKey();
			dtl.setVariantsNo(pk);
			dtl.setArticleDeliveriesNo(master.getArticleDeliveriesNo());
			dtl.setHmOrderNo(Long.valueOf(dto.ORDER_NO));
			dtl.setHmSeasonNo(Long.valueOf(dto.SEASON));

			dtl.SS_CREATED_ON = DateUtils.getCurrentDate();
			dtl.SS_CREATOR = auth.getUserNo();
			variantsRepo.save(dtl);

			data.put("grHmVariantsNo", pk);
			data.put("grHmArticleDeliveriesNo", master.getArticleDeliveriesNo());
			responseList.add(data);

		}
		return responseList;
	}

	@Transactional
	public Map<String, Object> saveGrOrder(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrOrder.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrOrder master = objectMapper.convertValue(masterData, GrOrder.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);

			Map result = dao.gr1303AutoOurRefGenerate(request, master);

			master.OUR_REF_NO = result.get("P_OUT_OUR_REF_NO") != null
					? Long.parseLong(String.valueOf(result.get("P_OUT_OUR_REF_NO")))
					: null;
			master.YEAR = result.get("P_OUT_YEAR") != null ? Long.parseLong(String.valueOf(result.get("P_OUT_YEAR")))
					: null;

			master = modelService.save(grOrderRepo, master);

			request.put(commonService.getPkName(GrOrder.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrOrder.class, masterData);
		}

		if (request.get("GR_ORDERDTL") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(grOrderdtlRepo, master,
					(List<Map<String, Object>>) request.get("GR_ORDERDTL"), GrOrderdtl.class);

			request.put("GR_ORDERDTL", dtlList);
		}

		if (request.get("GR_ORDERPROCESS") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(grOrderprocessRepo, master,
					(List<Map<String, Object>>) request.get("GR_ORDERPROCESS"), GrOrderprocess.class);

			request.put("GR_ORDERPROCESS", dtlList);
		}

		if (request.get("GR_ORDERINSTRUCTION") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(grOrderinstructionRepo, master,
					(List<Map<String, Object>>) request.get("GR_ORDERINSTRUCTION"), GrOrderinstruction.class);

			request.put("GR_ORDERINSTRUCTION", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			grOrderRepo.deleteById(master.pickNo());
		}

		return request;
	}

	@Transactional
	public AppResponse saveGrHmOrderList(Map<String, Object> params) {
		String token = null;
		GrHmConfig dbConfig = null;
		Map map = new HashMap<>();
		try {
			List<GrHmConfig> configTable = configRepo.findAll();
			if (configTable != null && configTable.size() != 0) {
				dbConfig = configTable.get(0);
			} else {
				throw new IllegalAccessError("Please setup configuration correctly in DB.");
			}

			ResponseEntity<Map> getToken = getToken(dbConfig);

			if (getToken != null && getToken.getBody() != null && getToken.getBody().get("access_token") != null) {
				token = getToken.getBody().get("access_token").toString();
			} else {
				return AppResponse.build(HttpStatus.NOT_FOUND).message("Failed to retrieve access token").body(null);
			}

			ResponseEntity<String> response = getOrderListFromHm(token, params, dbConfig);
			ObjectMapper mapper = new ObjectMapper();
			map = mapper.readValue(response.getBody(), Map.class);

			saveGrHmOrderListResponse(map);

		} catch (HttpClientErrorException e) {
			logger.error("HTTP Error: {} - {}", e.getStatusCode(), e.getResponseBodyAsString());
			return AppResponse.build(e.getStatusCode()).message("Error fetching order details")
					.body(e.getResponseBodyAsString());
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Error fetching order details", e);
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).message("Failed to fetch order details")
					.body(e.getMessage());
		}
		return AppResponse.build(HttpStatus.OK).message("Success").body(map);
	}

	public ResponseEntity<String> getOrderListFromHm(String token, Map<String, Object> params, GrHmConfig dbConfig) {
		String url = dbConfig.HM_GET_ORDER_LIST_URL + "fromDate=" + params.get("fromDate") + "&toDate="
				+ params.get("toDate");

		HttpHeaders headers = new HttpHeaders();
		headers.set("Ocp-Apim-Subscription-Key", dbConfig.OCP_APIM_SUBSCRIPTION_KEY);
		headers.set("Authorization", "Bearer " + token.trim());
		headers.set("Accept", "application/json");

		HttpEntity<Void> request = new HttpEntity<>(headers);

		logger.info("Calling URL: {}", url);
		logger.info("Headers: {}", headers);

		ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, request, String.class);

		return response;

	}

	@Transactional
	public AppResponse saveGrHmOrderListResponse(Map<String, Object> orderMap) {
		try {
			List<Map<String, Object>> orderDtlList = (List<Map<String, Object>>) orderMap.get("orderDetails");

			for (Map<String, Object> request : orderDtlList) {

				Map<String, Object> masterData = modelService.filterByEntity(request, GrHmOrderListTemp.class);
				ObjectMapper objectMapper = new ObjectMapper();
				GrHmOrderListTemp master = objectMapper.convertValue(masterData, GrHmOrderListTemp.class);
				Long masterPk = hmOrderListRepo.getGrHmOrderListPk();
				master.setOrderListNo(masterPk);
				master.SS_CREATED_ON = DateUtils.getCurrentDate();
				master.SS_CREATOR = auth.getUserNo();

				hmOrderListRepo.save(master);
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Error to save order details", e);
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}

		return AppResponse.build(HttpStatus.OK).message("Success!").body(orderMap);

	}

}
