package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_COLLECTION")
public class SlCollection extends Model {

	@Id
	@Column(updatable = false)
	public Long SC_NO;

	@TableId
	@Column(updatable = false)
	public String SC_ID;

	@Column
	public Long SI_NO;

	@Column
	public Date COLLECTION_DATE;

	@Column
	public Long AMOUNT;

	@Column
	public Long INTEREST_AMT;

	@Column
	public Long EMP_NO;

	@Column
	public Long ACC_NO;

	@Column
	public Long V_NO;

	@Column
	public String DESCR;

	@Column
	public String SC_FRM_INVOICE;

	@Column
	public Long DISC_AMT;

	@Column
	public Long COST_NO;

	@Column
	public Long DISC_COST_NO;

	@Column
	public Long INT_COST_NO;

	@Column
	public String VOID_FLG;

	@Column
	public String PAY_TYPE;

	@Column
	public String DOC_NO;

	@Column
	public Date DOC_DATE;

	@Column
	public Long BANKDTL_NO;

	@Column
	public String CC_TYPE;

	@Column
	public Date CC_EXP_DATE;

	@Column
	public String CC_VERIFY_NO;

	@Column
	public Long AC_POST_FLAG;

	@Column
	public Date GL_POSTING_DATE;

	@Column
	public Long PI_NO;

	@Column
	public Long ADJ_V_NO;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public Long CUR_NO;

	@Column
	public Long EXCHANGE_RATE;

	@Column
	public String DOC_REC_NO;

	@Column
	public String BANK_NAME;

	@Column
	public String BANK_ACC_NO;

	@Column
	public Date SETTLEMENT_DATE;

	@Column
	public String SETTLEMENT_TYPE;

	@Column
	public Long DOC_STATUS_LOOKUPDTL_NO;

	@Column
	public Long POST_DATED_DOC_FLG;

	@Column
	public Long AC_VTYPE_NO;

	@Column
	public Long BU_NO;

	@Column
	public Date CHK_REC_DATE;

	@Column
	public Date CHK_VOID_DATE;

	@Column
	public Long CASH_V_NO;

	@Column
	public Long VOID_V_NO;

	@Column
	public Long VOID_POST_FLAG;

	@Column
	public Long CASH_POST_FLAG;

	@Column
	public Long CASH_ACC_NO;

	@Column
	public Date CHEQUE_DEPOSITE_DATE;

	@Column
	public Date RESUBMIT_DATE;

	@Column
	public Long RESUBMIT_POST_FLAG;

	@Column
	public Long RESUBMIT_V_NO;

	@Column
	public Long RETURN_TO_CUSTOMER;

	@Column
	public String MR_NO;

	@Column
	public Date CHK_VOID2_DATE;

	@Column
	public Long VOID2_POST_FLAG;

	@Column
	public Long VOID2_V_NO;

	@Column
	public Date RESUBMIT2_DATE;

	@Column
	public Long RESUBMIT2_POST_FLAG;

	@Column
	public Long RESUBMIT2_V_NO;

	@Column
	public Date CHK_VOID3_DATE;

	@Column
	public Long VOID3_POST_FLAG;

	@Column
	public Long VOID3_V_NO;

	@Column
	public Long REF_SC_MC_NO;

	@Column
	public Long CASH2_ACC_NO;

	@Column
	public Long CASH3_ACC_NO;

	@Column
	public Long SUBMIT_BU_NO;

	@Column
	public Long REF_COMPANY_NO;

	@Column
	public Date CUSTOMER_RET_DATE;

	@Column
	public String CHK_DESCRIPTION;

	@Column
	public Date CHK_DEP_DATE;

	@Column
	public String CHK_REC_NO;

	@Column
	public String DETAILS_DESCR;

	@Column
	public Long REF_SC_NO;

	@Column
	public Long ADJ_FLAG;

	@Column
	public Long SR_NO;

	@Column
	public Long BILL_NO;

	@Column
	public Long CUSTOMER_BACK_FLG;

	@Column
	public Long VAT_AMT;

	@Column
	public Long AIT_AMT;

	@Column
	public Long VDS;

	@Column
	public Long TDS;

	@Transient
	public String EMP_NAME;

	@Transient
	public String ACC_NAME;
	
	@Transient
	public String STATUS;

	@Transient
	public String BU_NAME_ORG;

	@Transient
	public List<SlCollectionAdjSiDist> SL_COLLECTION_ADJ_SI_DIST;

}
