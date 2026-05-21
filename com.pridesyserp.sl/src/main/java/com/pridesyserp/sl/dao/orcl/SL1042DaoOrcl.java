package com.pridesyserp.sl.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sl.dao.SL1042Dao;
import com.pridesyserp.sl.jpa.entity.SlInTrn;
import com.pridesyserp.sl.jpa.entity.SlInTrndtl;
import lombok.RequiredArgsConstructor;
import java.util.HashMap;
import java.util.Map;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan on 11-Feb-2025
 */

@Repository
@RequiredArgsConstructor
public class SL1042DaoOrcl implements SL1042Dao {

	private final SpRepo spRepo;
	private final AuthService auth;

	@Override
	public Map inTrnPostInsert(SlInTrn master) {
		Map<String, Object> param = new HashMap();
		param.put("P_GEN_DOC_NO", master.GEN_DOC_NO);
		param.put("P_CUSTOMER_NO", master.CUSTOMER_NO);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_DESCR", master.DESCR);
		param.put("P_TRN_ID", master.TRN_ID);
		param.put("P_SALES_TYPE_NO", master.SALES_TYPE_NO);
		param.put("P_SALES_TYPE", master.SALES_TYPE);
		param.put("P_GRAND_TOTAL", master.GRAND_TOTAL);
		param.put("P_SALES_TOTAL", master.SALES_TOTAL);
		param.put("P_DISCOUNT", master.DISCOUNT);
		param.put("P_DISCOUNT_ITEM", master.DISCOUNT_ITEM);
		param.put("P_DISCOUNT_INVOICE", master.DISCOUNT_INVOICE);
		param.put("P_ROUND_DIFF", master.ROUND_DIFF);
		param.put("P_COST_NO", master.COST_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_CURRENCY_NO", master.CURRENCY_NO);
		param.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
		param.put("P_VAT_AMOUNT", master.VAT_AMOUNT);
		param.put("P_VAT_PCT", master.VAT_PCT);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_SL1042_TRN_POST_INSERT", param);
		return result;
	}

	@Async
	@Override
	public Map inTrnPreUpdate(SlInTrn master) {
		Map<String, Object> param = new HashMap();
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_DESCR", master.DESCR);
		param.put("P_SALES_TYPE_NO", master.SALES_TYPE_NO);
		param.put("P_GRAND_TOTAL", master.GRAND_TOTAL);
		param.put("P_SALES_TOTAL", master.SALES_TOTAL);
		param.put("P_DISCOUNT_TOTAL", master.DISCOUNT_TOTAL);
		param.put("P_VAT_AMOUNT", master.VAT_AMOUNT);
		param.put("P_GEN_DOC_NO", master.GEN_DOC_NO);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_SL1042_TRN_PRE_UPDATE", param);
		return result;
	}

	@Override
	public Map inTrnPostUpdate(SlInTrn master) {
		Map<String, Object> param = new HashMap();

		param.put("P_CUSTOMER_NO", master.CUSTOMER_NO);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_GEN_DOC_NO", master.GEN_DOC_NO);
		param.put("P_TRN_ID", master.TRN_ID);
		param.put("P_COST_NO", master.COST_NO);
		param.put("P_GRAND_TOTAL", master.GRAND_TOTAL);
		param.put("P_DESCR", master.DESCR);
		param.put("P_CURRENCY_NO", master.CURRENCY_NO);
		param.put("P_EXCHANGE_RATE", master.EXCHANGE_RATE);
		param.put("P_CURR_BU", master.CURR_BU);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_SL1042_TRN_POST_UPDATE", param);
		return result;
	}

//	@Async
	@Override
	public Map inTrnPreDelete(SlInTrn master) {
		Map<String, Object> param = new HashMap();
		param.put("P_GEN_DOC_NO", master.GEN_DOC_NO);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_SL1042_TRN_PRE_DELETE", param);
		return result;
	}

	@Override
	public Map inTrnDtlPostInsert(SlInTrndtl dtl, SlInTrn master, Long pVoucherFlag) {
		Map<String, Object> param = new HashMap();

		param.put("P_ITEM_NO", dtl.ITEM_NO);
		param.put("P_TRN_NO", dtl.TRN_NO);

		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_GEN_DOC_NO", master.GEN_DOC_NO);

		param.put("P_ISU_QTY", dtl.ISU_QTY);
		param.put("P_TRND_NO", dtl.TRND_NO);
		param.put("P_SALE_PRICE", dtl.SALE_PRICE);
		param.put("P_DISCOUNT_AMOUNT", dtl.DISCOUNT_AMOUNT);
		param.put("P_DESCR", dtl.DESCR);

		param.put("P_PROVISION_VOUCHER_FLAG", pVoucherFlag);
		
		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_SL1042_TRNDTL_POST_INSERT", param);
		return result;
	}

	@Override
	public Map inTrnDtlPostUpdate(SlInTrndtl dtl, Long pVoucherFlag) {
		Map<String, Object> param = new HashMap();

		param.put("P_TRN_NO", dtl.TRN_NO);
		param.put("P_TRND_NO", dtl.TRND_NO);
		param.put("P_DESCR", dtl.DESCR);
		param.put("P_DISCOUNT_AMOUNT", dtl.DISCOUNT_AMOUNT);
		param.put("P_SALE_PRICE", dtl.SALE_PRICE);
		param.put("P_ISU_QTY", dtl.ISU_QTY);
		param.put("P_PROVISION_VOUCHER_FLAG", pVoucherFlag);
		
		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_SL1042_TRNDTL_POST_UPDATE", param);
		return result;
	}

	//@Async
	@Override
	public Map inTrnDtlPreDelete(SlInTrn master, SlInTrndtl dtl, Long pVoucherFlag) {
		Map<String, Object> param = new HashMap();

		param.put("P_GEN_DOC_NO", master.GEN_DOC_NO);
		param.put("P_TRND_NO", dtl.TRND_NO);
		param.put("P_PROVISION_VOUCHER_FLAG", pVoucherFlag);
		
		Map result = spRepo.callProcedure(null, "PG_SL1042_TRNDTL_PRE_DELETE", param);
		return result;
	}

	@Override
	public Map<String, Object> getTrnIdAndTrnType(SlInTrn master) {
		Map<String, Object> param = new HashMap();

		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_TRNTYPE_NO", master.TRNTYPE_NO);
		param.put("P_ITEM_TYPE", master.ITEM_TYPE);
		param.put("P_TRN_ID", master.TRN_ID);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_SALES_TYPE_NO", master.SALES_TYPE_NO);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_SL1042_GENERATE_TRNID", param);
		return result;
	}

	@Override
	public Map inTrnVoucherPost(SlInTrn master) {
		Map<String, Object> param = new HashMap();

		param.put("P_GEN_DOC_NO", master.GEN_DOC_NO);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_SL1042_VOUCHER_POST", param);
		return result;
	}

}
