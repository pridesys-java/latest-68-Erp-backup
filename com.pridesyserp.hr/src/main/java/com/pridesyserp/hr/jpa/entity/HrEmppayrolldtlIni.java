package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_EMPPAYROLLDTL_INI")
public class HrEmppayrolldtlIni extends Model {

	@Id
	@Column(updatable = false)
	public Long EMPPAYROLLDTL_INI_NO;

	@Column
	public Long EMPPAYROLL_INI_NO;

	@Column
	public Long ELEMENT_NO;

	@Column
	public Long AMT;

	@Column
	public Long PER;

	@Column
	public String PERON;

	@Column
	public Long PROVISION_MONTH;

	@Column
	public Long ACTIVE;

	@Column
	public Long MAX_AMT;

	@Column
	public Long CASH_AMT;

	@Column
	public Long CHEQUE_AMT;

	@Column
	public Long CASH_RATIO;

	@Column
	public Long CHEQUE_RATIO;

	@Column
	public Long IS_GROSS;

	@Column
	public Long JTPAYROLL_NO;

	@Column
	public Date EFFECTIVE_DATE;

	@Column
	public Long FLAG_FOR_AREAR;

	@Column
	public Long PERCENT;

	@Column
	public Long MIN_AMT;

}
