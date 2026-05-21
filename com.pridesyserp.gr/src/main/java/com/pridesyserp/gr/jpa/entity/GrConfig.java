package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_CONFIG")
public class GrConfig extends Model {

	@Id
	@Column(updatable = false)
	public Long CONFIG_NO;

	@Column
	public Long IF_COUNTRY_WISE_CUT_ENTRY;

	@Column
	public Long ORDER_CONFI_DT_ACTIVITY;

	@Column
	public Long MASTER_PO_RCV_ACTIVITY;

	@Column
	public Long LINEINPUT_SEND_ACTIVITY;

	@Column
	public Long FABRIC_ETD_ACTIVITY;

	@Column
	public Long FABRIC_ETA_ACTIVITY;

	@Column
	public Long PI_FABRIC_RECEIVE_ACTIVITY;

	@Column
	public Long LC_OPENING_FAB_ACTIVITY;

	@Column
	public Long LC_OPENING_ACC_ACTIVITY;

	@Column
	public Long LOCATION_FLAG;

	@Column
	public Long PI_ACC_RECEIVE_ACTIVITY;

	@Column
	public Long ZIPPER_CATEGORY_NO;

	@Column
	public Long THREAD_CATEGORY_NO;

	@Column
	public Long DEF_SAMPLE_VAL_PCS;

	@Column
	public Long IF_COMINV_EXPLC_DEFAULT_CUR;

	@Column
	public Long WASHJOB_PROCESSWISE_RATE;

	@Column
	public Long WITHOUT_CARTON_PACKING;

	@Column
	public Long ACTIVE_PO_IN_REPORT;

	@Column
	public Long DHU_OPEN_DAYS;

	@Column
	public Long IF_SEWING_AUTO_POST;

	@Column
	public Long AUTO_RECEIVE_LINEINPUT;

	@Column
	public Long IF_FABRIC_ACCESSORIES_CS_USE;

	@Column
	public Long IF_WITHOUT_CONTRACT_BUDGET;

	@Column
	public Long IF_WITHOUT_CONTRACT_PI;

	@Column
	public Long LINE_AS_SEWING_LINE;

	@Column
	public Long IF_CUTTING_OVER_PLAN;

	@Column
	public Long IF_CUTTING_OVER_PLAN_PO_WISE;

	@Column
	public Long IF_CUT_FLOOR_WISE;

	@Column
	public Long IF_DOWNTIME_IN_MINUTE;

	@Column
	public Long ORDERCOUNTRY_WISE_CUT_EXPORT;

	@Column
	public Long ORDERPI_MANDATORY_FLAG;

	@Column
	public String SERVICEITEM_MAPPING_GROUP_FLAG;

	@Column
	public Long IF_GREYFAB_INSPECTION;

	@Column
	public Long BOOK_ENFORCE_BY_BUDGET_RATE;

	@Column
	public Long BOOK_ENFORCE_BY_BUDGET_QTY;

	@Column
	public Long IMPORT_MATURITY_DATE_MANDATORY;

	@Column
	public Long SEWING_REJECTION_SIZEWISE;

	@Column
	public Long IF_FINISHING_REJECT_SIZEWISE;

	@Column
	public Long CAN_SAVE_BLTN_WITHOUT_BAL;

	@Column
	public Long IF_HOURLY_PROD_ATG_TARGETWISE;

	@Column
	public Long IF_BULLETIN_BUDGET_MPWISE;

	@Column
	public Long IF_TNA_APPROVALWISE;

	@Column
	public Long PI_PASS_CONTROL_BUDGET_ITEMVAL;

	@Column
	public Long LINELAYOUT_UCL_PCT;

	@Column
	public Long SEWING_DATE_SEQ_WISE_FLAG;

	@Column
	public Long IF_DAYTARGET_PCT_WISE;

	@Column
	public String SMV_BASED_ON;

	@Column
	public String DHU_PASS_QTY_DEPEND_ON;

	@Column
	public Long IF_BUDGETSURPLUS_NEG;

	@Column
	public Long IF_BUDGET_AM_PERMISSION;

	@Column
	public Long PROJECTION_PLAN_FLAG;

	@Column
	public Long SALES_PROVISION_WOUT_DISCOUNT;

	@Column
	public Long IS_MANPOWER_ROUND_IN_DAYTARGET;

	@Column
	public Long IF_PRODUCTION_PLAN_HOVER_SHOW;

	@Column
	public Long SEWING_SIZE_WISE;

	@Column
	public Long FIN_SIZE_WISE;

	@Column
	public Long ACC_REQ_CUT_DAY;

	@Column
	public Long IF_VIBEMAC_PROCESS_REQ;

	@Column
	public Long ITEM_RCV_BY_RETURN_FLOOR;

	@Column
	public Long DAY_EXPORT_TGT;

	@Column
	public Long BUD_RPT_IF_APP_NEED;

	@Column
	public Long IF_PO_WISE_PROD;

	@Column
	public Long ACC_SUBITEM_OF;

	@Column
	public Long FAB_SUBITEM_OF;

	@Column
	public Long CHEMICAL_SUBITEM_OF;

	@Column
	public Long GMT_ITEM_SUBITEM_OF;

	@Column
	public Long ACC_SUBCATEGORY_OF;

	@Column
	public Long FAB_SUBCATEGORY_OF;

	@Column
	public String STYLE_RATE_UOMS;

	@Column
	public Long YARN_ITEM_NO;

	@Column
	public Long LYCRA_ITEM_SUBGROUP_OF;

	@Column
	public String DEF_INV_RPT_ID;

	@Column
	public Long DEF_EXTRA_CUT_PCT;

	@Column
	public Long KNIT_FABRIC_SUBGROUP_OF;

	@Column
	public Long PROD_LEAD_DAY;

	@Column
	public Long DEFAULT_LINE_MP;

	@Column
	public Long DEF_PLAN_EFF;

	@Column
	public Long BUYER_COMM_ACC_NO;

	@Column
	public String GMT_COMPANY_NO;

	@Column
	public Long IF_PO_WISE_BOOKING;

	@Column
	public String IF_ORDER_GROUP_BOOKING;

	@Column
	public String IF_PROCESS_PROD_ONLY_PR;

	@Column
	public Long DEF_FAB_CONSUM_UNIT;

	@Column
	public Long DEF_GMT_ITEM_UOM_NO;

	@Column
	public Long MERCHAN_BU_NO;

	@Column
	public Long LOOSE_YARNITEM_NO;

	@Column
	public Long ACC_MT_AUTORCVFLAG;

	@Column
	public Long FAB_MT_AUTORCVFLAG;

	@Column
	public String IF_BUDGET_NEEDED;

	@Column
	public String BUNDLECUT_SUBMENU_ID;

	@Column
	public Long FINISH_FABRIC_SUBGROUP_OF;

	@Column
	public Long GREY_FABRIC_SUBGROUP_OF;

	@Column
	public Long DEFAULT_DEL_PORT_NO;

	@Column
	public String BUNDLE_OPT;

	@Column
	public Long BUNDLE_SL_REPEAT_AFTER;

	@Column
	public Long DEFAULT_HOLD_PCT;

	@Column
	public String IF_CUT_ACCORDING_PLANNING;

	@Column
	public String IF_SEW_ACCORDING_PLANNING;

	@Column
	public Long MAX_CUT_DAY_BEFORE_PLAN;

	@Column
	public Long MIN_CUT_DAY_BEFORE_PLAN;

	@Column
	public Long LOAN_PCT_OF_BBLC;

	@Column
	public String SMP_RPT_SHOW_BEFORE_SUBMIT;

	@Column
	public Long YARN_TO_GREY_PCT;

	@Column
	public Long KNIT_ST_DT_ACTIVITY;

	@Column
	public Long KNIT_CLOSE_DT_ACTIVITY;

	@Column
	public Long GREY_FAB_START_DT_ACTIVITY;

	@Column
	public Long GREY_FAB_CLOSE_DT_ACTIVITY;

	@Column
	public Long CUTTING_START_DT_ACTIVITY;

	@Column
	public Long CUTTING_CLOSING_DT_ACTIVITY;

	@Column
	public Long PRINT_DEL_DT_ACTIVITY;

	@Column
	public Long PRINT_CLOSE_DT_ACTIVITY;

	@Column
	public Long SEWING_START_DT_ACTIVITY;

	@Column
	public Long SEWING_CLOSING_DT_ACTIVITY;

	@Column
	public Long FINISHING_CLOSE_DT_ACTIVITY;

	@Column
	public Long FRI_DT_ACTIVITY;

	@Column
	public Long CUT_OFF_DT_ACTIVITY;

	@Column
	public String IF_ARTWORK_PO_WISE;

	@Column
	public String IF_AUTOBATCH;

	@Column
	public Long IF_PO_WISE_CUTTABLE_QTY;

	@Column
	public Long PLAN_GROUP_REF_QTY;

	@Column
	public String IF_SEWING_ACCORDING_LINE_INPUT;

	@Column
	public Long DEF_WORKING_HOUR;

	@Column
	public Long AUTO_OUR_REF;

	@Column
	public String AUTO_OUR_REF_FORMAT;

	@Column
	public String AUTO_OUR_REF_DEPENDDATE;

	@Column
	public Long DEF_MARKER_UOM_NO;

	@Column
	public String FAB_GROUP_NAME;

	@Column
	public Long CUFF_PCT;

	@Column
	public Date PLAN_SETTLE_DATE;

	@Column
	public Long DYING_FINISH_CLOSE_DT_ACTIVITY;

	@Column
	public Long DYING_FINISH_START_DT_ACTIVITY;

	@Column
	public Long FINISHING_START_DT_ACTIVITY;

	@Column
	public Long MACHINE_SUBITEM_OF;

	@Column
	public Long IF_BUDGET_DETAILS;

	@Column
	public Long IF_CENTRAL_PLAN;

	@Column
	public Long BOOK_ENFORCE_BY_BUDGET;

	@Column
	public Long IF_CAPACITY_PLAN;

	@Column
	public String IF_BBLC_SEASON_WISE;

	@Column
	public String IF_BBLC_BUYER_WISE;

	@Column
	public Long IF_COMMERCIAL_SLAB;

	@Column
	public Long IF_BUDGET_CMCAL;

	@Column
	public Long IF_BUDGET_ITEM_IN_ESTIMATION;

	@Column
	public String SUPPDOC_FORMAT;

	@Column
	public Long LABDIPS_DT_ACTIVITY;

	@Column
	public Long FITSTATUS_DT_ACTIVITY;

	@Column
	public Long PPSTATUS_DT_ACTIVITY;

	@Column
	public Long FABRIC_TEST_STATUS_ACTIVITY;

	@Column
	public Long SIZE_SET_STATUS_ACTIVITY;

	@Column
	public Long CM_MANDATORY_IN_ORDER_ENTRY;

	@Column
	public Long PI_PASS_CONTROL;

	@Column
	public Long IF_FABGROUP_FROM_STOCK;

	@Column
	public Long IF_SEW_QTY_VALID_WITH_LINEPLAN;

	@Column
	public Long IF_ESTIMATION_APPROVE;

	@Column
	public Double COST_PER_MINUTE;

	@Column
	public Long DEF_ACC_CONSUM_UNIT;

	@Column
	public Long FABRIC_INHOUSE_ACTIVITY;

	@Column
	public Long FABRIC_BOOKING_ACTIVITY;

	@Column
	public Long IF_LINE_EFFICIENCY_FROM_ATT;

	@Column
	public Long IF_CONTRACT_NO;

	@Column
	public Long AUTO_OUR_REF_COMMISSION;

	@Column
	public Long SUPPDOC_PASS_CONTROL;

	@Column
	public Long IF_DELIVERY_DATE_CONTROL;

	@Column
	public Long DEF_INV_ORDER_TYPE;

	@Column
	public Long IF_JOB_DATE_MONTHWISE_ENTRY;

	@Column
	public Long IF_PLAN_WISE_DAY_TARGET_HOUR;

	@Column
	public Long IF_DAY_TARGET_HOUR_EDITABLE;

	@Column
	public Long IF_SAMPLE_REQUISITION_APPROVAL;

	@Column
	public Long IF_SEWING_TARGET_BASED_ON;

	@Column
	public Long ESTIMATION_ENFORCE_BY_BUDGET;

	@Column
	public Long IF_PLAN_BOARD_PROD_F_VALID;

	@Column
	public Long IF_VIRTUAL_SEWING_LINE_EXISTS;

	@Column
	public Long DEFAULT_WASH_SUPPLIER_NO;

	@Column
	public Long DEF_BUDGET_CONSUM_UNIT;

	@Column
	public String DEF_WASH_PROD_PROCESS;

	@Column
	public Long PI_PASS_WITH_BUDGET_TAG_IN_EST;

	@Column
	public Long WASH_CLOSE_DT_ACTIVITY;

	@Column
	public Long WASH_DEL_DT_ACTIVITY;

	@Column
	public Long EMBROIDERY_CLOSE_DT_ACTIVITY;

	@Column
	public Long EMBROIDERY_DEL_DT_ACTIVITY;

	@Column
	public Long IN_BBLC_LC_VAL_NEED_ALLOCATE;

	@Column
	public Long IF_BBLC_APPROVAL_LAYER_EXISTS;

	@Column
	public Long IF_PROCESS_WISE_ARTWORK_USED;

	@Column
	public Long IF_WASH_ITEM_REQ_BY_RECIPE;

	@Column
	public Long LC_MAX_USES_PCT;

	@Column
	public Long IF_BBLC_REF_IN_REPORT;

	@Column
	public Long IF_PO_NO_TAG_IN_EXPORT_LC;

	@Column
	public Long IF_DIRECT_FAB_ACC_INT_REQ;

	@Column
	public Long AUTO_OUR_REF_SMS;

	@Column
	public Long IF_SUGGESTED_LC_ORDER_ENTRY;

	@Column
	public Long RATE_SUPP_CONS_LOCK_ESTIMATION;

	@Column
	public Long IF_AUTO_CUTTING_FLAG;

	@Column
	public Long IF_BUDGET_VAL_VALIDATION_PI;

	@Column
	public Long IF_BUDGET_VAL_VALIDATION_BOOK;

	@Column
	public Long IF_BUDGET_AITCAL;

	@Column
	public Long ACCESSORIES_INHOUSE_ACTIVITY;

	@Column
	public Long ACCESSORIES_BOOKING_ACTIVITY;

	@Column
	public Long DEFAULT_MARKERPLAN_LEVEL;

	@Column
	public Long IF_EPM_GREATER_CPM;

	@Column
	public Long KNITTING_ITEM_GROUP_NO;

	@Column
	public String IF_BUDGET_SUPPLIER_TYPE;

	@Column
	public Long CHEMICAL_CATEGORY_NO;

	@Column
	public Long FACTORY_PLANNER_WISE_STATUS;

	@Column
	public Long IF_PLANQUEUE_SHOW_USERWISE;

	@Column
	public Long IF_NEXTPLAN_CHANGE_IN_ADJUST;

	@Column
	public Long BUDGET_SMV_TAG;

	@Column
	public Long IF_LINE_WISE_PO_RESTRICTION;

	@Column
	public Long ROLL_REJECTION_FLAG;

	@Column
	public Long IF_MARKERPLAN_ON_AVAIL_FAB;

	@Column
	public Long AUTO_CS_ALLOCATION;

	@Column
	public Long IF_LINE_LAYOUT_CHECK;

	@Column
	public Long ALL_LINE_PERMISSION;

	@Column
	public Long BUDGET_PASS_WITH_TNA;

	@Column
	public Long IF_LC_TAG_IN_PI;

	@Column
	public Long IF_PRINT_DEL_RESTR_PROD;

	@Column
	public Long IF_EMB_DEL_RESTR_PROD;

	@Column
	public Long IS_STYLE_CATEGORY_MANDATORY;

	@Column
	public Long IS_GMT_TYPE_MANDATORY;

	@Column
	public Long WASH_JOBORDER_PO_WISE;

	@Column
	public Long IF_PO_PCD_DATE_VALIDATION;

	@Column
	public Long IF_SIZE_WIZE_DAILY_FINISH_PROD;

	@Column
	public Long IF_BBLC_PI_NEEDED_BOOKING_RCV;

	@Column
	public Long BILL_AUDIT_VALUE_AUTO_ASSIGN;

	@Column
	public Long IF_EXFACT_CHALLAN_IS_AUTO;

	@Column
	public Long CAN_APPROVE_WITHOUT_EXFACT_DT;

	@Column
	public Long CUTTING_SIZE_WISE_VALID;

	@Column
	public Long IF_AUTO_SMV_IN_ORDER_ENTRY;

	@Column
	public Long IF_WASH_DEL_RESTR_PROD;

	@Column
	public Long PCD_MANDATORY_IN_ORDER;

	@Column
	public Long BUDGET_SMV_VALID_WITH_QTY;

	@Column
	public Long WASTAGE_PCT_MANDATORY_IN_EST;

	@Column
	public Date ST_TIME_FOR_SEWING_DASHBOARD;

	@Column
	public Date END_TIME_FOR_SEWING_DASHBOARD;

	@Column
	public String SS_PATH_MACHINE_IMG;

	@Column
	public String SS_MACHINE_IMG_TYPE;

	@Column
	public Long MACHINE_IMG_SIZE_KB;

	@Column
	public Long DEFAULT_BULLETIN_OP_TYPE;

	@Column
	public Long IF_BUDGET_PASSED_WITH_ATCHMNT;

	@Column
	public Long INTERNAL_PI_APPROVALWISE;

	@Column
	public Long EXPORT_LC_SET_ORDER_PO_RATE;

	@Column
	public Long PRESSURE_FOOT_GAG_MANU;

	@Column
	public Long AFTERWASH_SIZE_WISE;

	@Column
	public Long IS_PLAN_MAIL_GENERATE;

	@Column
	public Long IS_LINEINPUT_RECEIVE;

	@Column
	public Long IS_PROD_FLOOR_RESTRICTION;

	@Column
	public Long BUGDET_CM_COST_FORMULA;

	@Column
	public Long PRODUCTION_COMPLIANCE_FLAG;

	@Column
	public Long TILES_ITEM_NO;

	@Column
	public Long BOOKING_PASS_CONTROL;

	@Column
	public Long TILES_CATEGORY_NO;

	@Column
	public Long BBLC_ALLOCATE_VALUE_TYPE;

	@Column
	public Long PROD_DAY_CALCULATION;

	@Column
	public Long SHIPMENT_APPROVAL_FLAG;

	@Column
	public Long DEFAULT_SEWING_BU_NO;

	@Column
	public String IS_QUOTATION_COST_CALCULATION;

	@Column
	public Long CUTTING_EFFE_PCT;

	@Column
	public String IF_BUDGET_COMMERCIAL_COST;

	@Column
	public String IF_BUDGET_COMMISSION_COST;

	@Column
	public String SEWINGBARCODE_ENRTY_TYPE;

	@Column
	public Long AUTO_ACCESSORIES_CS_ALLOCATION;

	@Column
	public String ACC_FAB_REQ_APPROVAL_BU_WISE;

	@Column
	public Long IF_SUPINQUIRY_USE;

	@Column
	public String IF_CUT_ITEM_ACCORDING_RECEIVE;

	@Column
	public Long IF_CUT_START_WITH_SEWING;

	@Column
	public Long CAPACITY_PLAN_CATEGORY_NO;

	@Column
	public Long CAPACITY_PLAN_SMV;

	@Column
	public Long CAPACITY_PLAN_PPH;

	@Column
	public Long CAPACITY_PLAN_TOTAL_MP;

	@Column
	public Long CAPACITY_PLAN_MP;

	@Column
	public Long CAPACITY_PLAN_EFFICIENCY;

	@Column
	public String IF_ARTWORK_SEND_APPROVE;

	@Column
	public String IF_EXPORT_ACCORDING_FINISHING;

	@Column
	public Long CORPORATE_COST_PCS;

	@Column
	public Long EXPORT_INFO_APPROVALWISE;

	@Column
	public Long EX_FACTORY_ACTIVITY;

	@Column
	public Long IF_BUNDLE_ENTRY_LOCK;

	@Column
	public Long EXPORT_INFO_SIZEWISE;

	@Column
	public Long SEWING_NEXT_PROCESS_CHECK_FLAG;

	@Column
	public Long BUNDLE_SL_SIZEWISE;

	@Column
	public Long FAB_TOLERANCE_PCT;

	@Column
	public Long ACC_TOLERANCE_PCT;

	@Column
	public Double DEFAULT_BOOKING_RATE;

	@Column
	public String DEFAULT_BULLETIN_TEMPLATE_TYPE;

	@Column
	public Long HOUR_WISE_DHU_ENTRY;

	@Column
	public Long FLOORWISE_DHU_ENTRY;

	@Column
	public Long FINISHING_OUTPUT_LINEWISE;

	@Column
	public Long ACC_EST_COPY_VISIBILTY_HIDE;

	@Column
	public Long FAB_EST_COPY_VISIBILTY_HIDE;

	@Column
	public Long IF_BULLETIN_APPROVALWISE;

	@Column
	public Long SUBCONTRACT_DT_WISE_FLAG;

	@Column
	public Long IF_BBLC_DT_VALID_LC_EXPIRY_DT;
	
	@Column
	public Long IF_CM_COST_IE_COST_EFFI_WISE;
	
	@Column
	public Long IF_QTN_PASSED_WITH_ATCHMNT;
	
	@Column
	public Long IF_ARTWORK_FLOOR_WISE_RCV;
	
	
}
