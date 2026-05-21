package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_LOANADV_SAL_EXCP")
public class HrLoanadvSalExcp extends Model {

	@Id
	@Column(updatable = false)
	public Long LOANADV_SAL_EXCP_NO;

	@Column
	public Long EMP_NO;

	@Column
	public Date TRAN_DATE;

	@Column
	public Date SALSTART_DATE;

	@Column
	public Long AMT;

	@Column
	public Long DEDUCT_AMT;

}
