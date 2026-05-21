package com.pridesyserp.ac.jpa.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import com.pridesyserp.core.model.Model;
import java.sql.Date;

@Entity
@Table(name = "AC_CONFIG")
public class AcConfig extends Model {

	@Id
	@Column(updatable = false)
	public Long AC_CONFIG_NO;

	@Column
	public Long COFIG_NO;

	@Column
	public Long OG_NO;

	@Column
	public String NAME_CODE_STYLE;

	@Column
	public Long BILL_VOUCHER;

	@Column
	public Long CONV_BILL_VOUCHER;

	@Column
	public Long CONV_LBL_ACC_NO;

	@Column
	public Long CONV_PAY_VOUCHER;

	@Column
	public Long CONV_DR_ACC_NO;

	@Column
	public Long OTHER_BILL_VOUCHER;

	@Column
	public Long OTHER_LBL_ACC_NO;

	@Column
	public Long OTHER_PAY_VOUCHER;

	@Column
	public Long OTHER_DR_ACC_NO;

	@Column
	public Long PROTECT_OTHER_SRC_JOURNAL;

	@Column
	public Long SHOW_BU_ALIAS_ACC_NAME;

	@Column
	public Long FIXED_LEN_NUMERIC_CODE_FLG;

	@Column
	public String NUMERIC_CODE_FORMAT;

	@Column
	public Long VOUCHER_ENTRY_WITHIN_DAYS;

	@Column
	public Long MULTICOMPANY_CHART;

	@Column
	public Long MULTICOMPANY_COST;

	@Column
	public Long LOAN_LGR_GRP_SHORT;

	@Column
	public Long LOAN_LGR_GRP_LONG;

	@Column
	public Long PREVIOUS_DATE_SHOW;

	@Column
	public Long USED_SHORT_KEY;

	@Column
	public Long DEFAULT_COST_NO;

	@Column
	public Long AUTO_COST_ENTRY_AFTER_APPROVE;

	@Column
	public Long AUTO_COST_ENTRY;

	@Column
	public Long MONEY_REQ_COST_GROUP;

	@Column
	public Long AUTO_CHECKBOOK_ID;

	@Column
	public Date BANK_RECONCILE_CUTOFF_DATE;

	@Column
	public String EXCEL_PATH;

	@Column
	public Long IF_SHOWCODE_TRIALBAL;

	@Column
	public Long IF_MONEYREQ_BILL_ADJ;

	@Column
	public Long CHEQUE_ENTRY_SERIALLY;

	@Column
	public Long ACC_CODE_SEGMENT;

	@Column
	public Long IF_CHART_CREATE_BY_CUSTOMER;

	@Column
	public Long IF_CHART_CREATE_BY_SUPPLIER;

	@Column
	public Long SYNC_CHART_WITH_SUPPLIER;

	@Column
	public String FA_CRNT_YEAR_DEP;

	@Column
	public String FA_PERIOD_TYPE;

	@Column
	public String FA_DAY_TYPE;

	@Column
	public Long IF_ENTRY_WISE_VOUCHER_PREVIEW;

	@Column
	public Long DEFAULT_VOUCHER_TYPE;

	@Column
	public Long IMP_LC_OPEN_VOUCHER_FLAG;

	@Column
	public Long IS_VOUCHER_BA_FLAG;
	
	@Column
	public Long IF_SHOWPARENTLGR_ACC_V;

	@Column
	public Long IF_SHOWLGRCODE_ACC_V;

}
