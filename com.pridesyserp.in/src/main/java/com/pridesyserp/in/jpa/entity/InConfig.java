package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_CONFIG")
public class InConfig extends Model {

    @Id
    @Column(updatable = false)
    public Long IN_CONFIG_NO;

    @Column
    public Long OG_NO;

    @Column
    public Long COFIG_NO;

    @Column
    public Long BILL_MRR;

    @Column
    public Long BILL_RETURN_ISSUE;

    @Column
    public Long BILL_AC_VOUCHER_TYPE;

    @Column
    public Long PAYMENT_AC_VOUCHER_TYPE;

    @Column
    public Long REFUND_AC_VOUCHER_TYPE;

    @Column
    public Long PR_DISCOUNT_ACC_NO;

    @Column
    public Long PMT_VAT_ADJ_ACC_NO;

    @Column
    public Long RETURN_AC_VOUCHER_TYPE;

    @Column
    public String ITEM_CODE_NAME_STYLE;

    @Column
    public Long TRNLVL_POSTING;

    @Column
    public Long BAGET_WISE_BILL_FLAG;

    @Column
    public Long BAGET_WISE_WO_FLAG;

    @Column
    public Long WO_WISE_BILL_FLAG;

    @Column
    public Long AUTO_GENERATE_WO_ID;

    @Column
    public Long AUTO_GENERATE_BILL_ID;

    @Column
    public Long AVOID_QA;

    @Column
    public Long IS_BUDGET_FALG;

    @Column
    public String BUDGET_TYPE;

    @Column
    public Long GL_INV_PHY_VTYPE_NO;

    @Column
    public Long GL_INV_TRN_VTYPE_NO;

    @Column
    public Long GL_INV_PRD_VTYPE_NO;

    @Column
    public String IN_ITEM_COL1_NAME;

    @Column
    public String IN_ITEM_COL2_NAME;

    @Column
    public String IN_ITEM_COL3_NAME;

    @Column
    public String IN_ITEM_COL4_NAME;

    @Column
    public String IN_ITEM_COL5_NAME;

    @Column
    public String IN_ITEM_COL6_NAME;

    @Column
    public Long LC_AC_VOUCHER_TYPE;

    @Column
    public Long DOCUMENT_ACCPT_VOUCHER_TYPE;

    @Column
    public Long DOCUMENT_CLRNC_VOUCHER_TYPE;

    @Column
    public String IN_ITEM_COL7_NAME;

    @Column
    public String IN_ITEM_COL8_NAME;

    @Column
    public String IN_ITEM_COL9_NAME;

    @Column
    public String IN_ITEM_COL10_NAME;

    @Column
    public Long REQ_APPROVE_AUTOMAIL;

    @Column
    public String INV_QTY_FORMAT;

    @Column
    public String ITEM_SIZE_NAME_LABEL;

    @Column
    public String ITEM_SIZE_NAME2_LABEL;

    @Column
    public String ITEM_SIZE_NAME3_LABEL;

    @Column
    public String ITEM_SIZE_NAME4_LABEL;

    @Column
    public String ITEM_SIZE_NAME5_LABEL;

    @Column
    public String GL_INV_CONV_VTYPE_NO;

    @Column
    public Long STOCK_TYPE;

    @Column
    public Long AUTO_GENERATE_INDENT_ID;

    @Column
    public Long GL_INV_TRNMC_VTYPE_NO;

    @Column
    public Long AUTO_ACCOUNT_PAYBLE_FLAG;

    @Column
    public Long CAN_USE_ACC_NAME_DUPLICATE;

    @Column
    public Long CONCAT_FILE_NO_IMP_LC_FLG;

    @Column
    public Long CONCAT_COMP_NO_IMP_LC_FLG;

    @Column
    public Long ITEM_MAP_FLAG;

    @Column
    public Long AIT_ADJ_ACC_NO;

    @Column
    public Long SUPP_WISE_ITEM_FLAG;

    @Column
    public Long AUTO_GENERATE_PREQ_ID;

    @Column
    public Long ASSET_ACC_NO;

    @Column
    public Long SALES_ACC_NO;

    @Column
    public Long SALES_RET_ACC_NO;

    @Column
    public Long TRN_ACC_NO;

    @Column
    public Long ADJ_ACC_NO;

    @Column
    public Long COP_ACC_NO;

    @Column
    public Long PUR_ACC_NO;

    @Column
    public Long PUR_RET_ACC_NO;

    @Column
    public Long PUR_RCV_STORE_SAME_REQFROM;

    @Column
    public Long NOT_USED_BATCH_LC;

    @Column
    public Long AUTO_BATCH_FLAG;

    @Column
    public Long FAB_GROUP_NO;

    @Column
    public Long DEFAULT_COST_NO;

    @Column
    public Long PUR_ACCEPTANCE_ACC_NO;

    @Column
    public Long AUD_DEDUCTION_ACC_NO;

    @Column
    public Long LAST_PUR_COMPANY_WISE;

    @Column
    public Long LAST_PREQ_MSG_FLAG;

    @Column
    public Long LAST_PREQ_MSG_FLAG_DAY;

    @Column
    public Long STOCK_ADJUST_ACC_NO;

    @Column
    public Long PUR_SINGLE_CAT_ONLY;

    @Column
    public Long IS_ITEM_UPPER;

    @Column
    public Long EXCLUDE_VAT_FLG;

    @Column
    public Double TOLARANCE_PCT_OF_BILL;

    @Column
    public Long TRN_DATE_CANNOT_CHANGE;

    @Column
    public Double PRODORDER_WITH_COSTING;

    @Column
    public Long GROUP_FLAG;

    @Column
    public Long SUPP_BILL_PUR_FLG;

    @Column
    public Double BILL_AUDITED_VALUE;

    @Column
    public Long AUTO_BILL_AUDITED_VALUE_FLAG;

    @Column
    public Long RECEIVABLE_COLL_FLG;

    @Column
    public Double MANDATORY_EXPIRY;

    @Column
    public Long IF_INTERNAL_PROCESS_GATEPASS;

    @Column
    public Long IF_SECURITY_CHECK_IN_GATEPASS;

    @Column
    public Long LC_COST_APPRV_NEED_IN_PURCHASE;

    @Column
    public Long IF_WASH_JOB;

    @Transient
    public List<InTrntype> DTL_LIST_INTERNAL;
    @Transient
    public List<InTrntype> DTL_LIST_PURCHASE;

    @Transient
    public List<InTrntype> DTL_LIST_SALES;
    

    

}
