package com.pridesyserp.fs.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.fs.dao.Fs1001Dao;
import com.pridesyserp.fs.jpa.entity.InTrn;
import com.pridesyserp.fs.jpa.entity.InTrndtl;
import lombok.RequiredArgsConstructor;
import java.util.HashMap;
import java.util.Map;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Repository;

/*
 * @author Md. Meher Dewan created on 14 July 2025
 */

@Repository
@RequiredArgsConstructor
public class Fs1001DaoOrcl implements Fs1001Dao {

	private final SpRepo spRepo;
	private final AuthService auth;

	@Override
	public Map inTrnPostInsert(InTrn master) {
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

		Map result = spRepo.callProcedure(null, "PG_FS1001_TRN_POST_INSERT", param);
		return result;
	}

	@Async
	@Override
	public Map inTrnPreUpdate(InTrn master) {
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

		Map result = spRepo.callProcedure(null, "PG_FS1001_TRN_PRE_UPDATE", param);
		return result;
	}

	@Override
	public Map inTrnPostUpdate(InTrn master) {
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

		Map result = spRepo.callProcedure(null, "PG_FS1001_TRN_POST_UPDATE", param);
		return result;
	}

//	@Async
	@Override
	public Map inTrnPreDelete(InTrn master) {
		Map<String, Object> param = new HashMap();
		param.put("P_GEN_DOC_NO", master.GEN_DOC_NO);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_FS1001_TRN_PRE_DELETE", param);
		return result;
	}

	@Override
	public Map inTrnDtlPostInsert(InTrndtl dtl, InTrn master, Long pVoucherFlag) {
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

		Map result = spRepo.callProcedure(null, "PG_FS1001_TRNDTL_POST_INSERT", param);
		return result;
	}

	@Override
	public Map inTrnDtlPostUpdate(InTrndtl dtl, Long pVoucherFlag) {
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

		Map result = spRepo.callProcedure(null, "PG_FS1001_TRNDTL_POST_UPDATE", param);
		return result;
	}

	@Override
	public Map inTrnDtlPreDelete(InTrn master, InTrndtl dtl, Long pVoucherFlag) {
		Map<String, Object> param = new HashMap();

		param.put("P_GEN_DOC_NO", master.GEN_DOC_NO);
		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_TRND_NO", dtl.TRND_NO);
		param.put("P_ITEM_NO", dtl.ITEM_NO);
		param.put("P_ISU_QTY", dtl.ISU_QTY);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_PROVISION_VOUCHER_FLAG", pVoucherFlag);

		Map result = spRepo.callProcedure("PG_FS1001_TRNDTL_PRE_DELETE", param);
		return result;
	}

	@Override
	public Map<String, Object> getTrnIdAndTrnType(InTrn master) {
		Map<String, Object> param = new HashMap();

		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_TRNTYPE_NO", master.TRNTYPE_NO);
		param.put("P_ITEM_TYPE", master.ITEM_TYPE);
		param.put("P_TRN_ID", master.TRN_ID);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_SALES_TYPE_NO", master.SALES_TYPE_NO);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_FS1001_GENERATE_TRNID", param);
		return result;
	}

	@Override
	public Map inTrnVoucherPost(InTrn master) {
		Map<String, Object> param = new HashMap();

		param.put("P_GEN_DOC_NO", master.GEN_DOC_NO);

		param.put("G_COMPANY_NO", auth.getCompanyNo());
		param.put("G_USER_NO", auth.getUserNo());

		Map result = spRepo.callProcedure(null, "PG_FS1001_VOUCHER_POST", param);
		return result;
	}

	@Override
	public Map inTrnDtlPreInsert(InTrn master, InTrndtl dtl) {
		Map<String, Object> param = new HashMap();

		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_ITEM_NO", dtl.ITEM_NO);
		param.put("P_QTY", dtl.ISU_QTY);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_FLAG", 0L);
		param.put("P_IR_FLAG", "I");

		Map result = spRepo.callProcedure("PG_IN_COMM_TRNDTL_PRE_INSERT", param);
		return result;
	}

	@Override
	public Map inTrnDtlPreUpdate(InTrn master, InTrndtl dtl) {
		Map<String, Object> param = new HashMap();

		param.put("P_TRN_NO", master.TRN_NO);
		param.put("P_CURR_BU", master.CURR_BU);
		param.put("P_ITEM_NO", dtl.ITEM_NO);
		param.put("P_QTY", dtl.ISU_QTY);
		param.put("P_TRN_DATE", master.TRN_DATE);
		param.put("P_FLAG", 1L);
		param.put("P_IR_FLAG", "I");

		Map result = spRepo.callProcedure("PG_IN_COMM_TRNDTL_PRE_UPDATE", param);
		return result;
	}

}
