package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_LOANADV")
public class HrLoanadv extends Model {

	@Id
	@Column(updatable = false)
	public Long LOANADV_NO;

	@TableId
	@Column(updatable = false)
	public String LOANADV_ID;

	@Column
	public Date LOANADV_DATE;

	@Column
	public Long EMP_NO;

	@Column
	public String DESCR;

	@Column
	public Long LOANADVRULE_NO;

	@Column
	public Long NO_OF_INSTALLMENT;

	@Column
	public Long PAY_WITHSAL;

	@Column
	public Long DEDUCT_FROMSAL;

	@Column
	public Long APPROVED_BY;

	@Column
	public Long PAYMENT_INTERVAL;

	@Column
	public Long PAID_FLAG;

	@Column
	public Date DEDUCT_DATE;

	@Column
	public Long INTEREST_INSTALLMENT;

	@Column
	public String PAYMENT_FREQUENCE;

	@Column
	public String PAYMENT_METHOD;

	@Column
	public Long SUPPORTING_LOAN_NO;

	@Column
	public Long LEAN_NO;

	@Column
	public Long GRACE_PERIOD;

	@Column
	public Long IS_INSTALLMENT_CHANGE;

	@Column
	public Long FORWARDED_TO_LOANADV_NO;

	@Column
	public Long PREVIOUS_LOAN_FLAG;

	@Column
	public Long RE_ADJUST_INSTALLMENT;

	@Column
	public Date LOANADV_EFFECT_DATE;

	@Column
	public Date LOANADV_APPLY_DATE;

	@Column
	public Long WASA_LOAN_OLD_FLAG;

	@Column
	public Long CATEGORY_ID_REPLACEMENT;

	@Column
	public Long WASA_OLD;

	@Column
	public Long ADVANCE_PAYMENT_NO;

	@Column
	public Long ELEMENT_NO;

	@Column
	public Long LOANADVREQ_NO;

	@Column
	public Date PAYORDER_DATE;

	@Column
	public String PAYORDER_ID;

	@Column
	public String UPDATE_STAT;

	@Column
	public Long SCH_BY_PRINCIPAL;

	@Column
	public Double AMT;

	@Column
	public Double INTEREST_PER;

	@Column
	public Double INTEREST_AMT;
	@Column
	public Double PAYABLE_AMOUNT;

	@Column
	public Double ONE_TIME_CHARGE;

	@Column
	public Double LEAN_AMT;

	@Column
	public Double USE_PF_LIEN;

	@Column
	public Double COMP_PF_LIEN_AMT;

	@Column
	public Double OWN_PF_LIEN_AMT;
	@Column
	public Double ORG_INSTALLMENT_AMT;
	@Column
	public Double PREVIOUS_LOAN;

	@Column
	public Double ACTUAL_LOAN;
	@Column
	public Double DELAY_INTEREST_AMOUNT;
	@Column
	public Double PRINCIPAL_AMT;
	@Column
	public Double ST_PRINCIPAL_AMT;

	@Column
	public Double ST_INTEREST_AMT;

	// #IMPORT_SECTION#

	@Transient
	public List<HrLoanadvledger> DTL_LIST;

	@Transient
	public Long INSTALLMENT_NO;

	@Transient
	public Double LOAN_AMT;

}
