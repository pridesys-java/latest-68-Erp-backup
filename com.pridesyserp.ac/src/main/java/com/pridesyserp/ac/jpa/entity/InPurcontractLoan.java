package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author Md. Meher Dewan
 */

@Entity
@Table(name = "IN_PURCONTRACT_LOAN")
public class InPurcontractLoan extends Model {

	@Id
	@Column(updatable = false)
	public Long CONTRACTLOAN_NO;

	@TableId
	@Column(updatable = false)
	public String CONTRACTLOAN_ID;

	@Column
	public Date LOAN_DATE;

	@Column
	public Long PURCONTRACT_NO;

	@Column
	public Date GL_POSTDATE;

	@Column
	public Long LOAN_VNO;

	@Column
	public Long COST_NO;

	@Column
	public String DESCR;

	@Column
	public String COURIER_NO;

	@Column
	public Date DOC_SEND_DATE;

	@Column
	public Long LOAN_AMT;

	@Column
	public Long CURRENCY_NO;

	@Column
	public Long EXCHANGE_RATE;

	@Column
	public String BANK_REF_NO;

	@Column
	public Long GR_FLAG;

	@Column
	public Long PREPARED_BY;

	@Column
	public String TRN_TYPE;

	@Column
	public String LOAN_TYPE;

	@Transient
	public List<SlBillcollectionDist> slBillcollectionDist;

}
