package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_SPEALLDEDDTL_GROUP")
public class HrSpealldeddtlGroup extends Model {

	@Id
	@Column(updatable = false)
	public Long SPALLDELDTL_GROUP_NO;

	@Column
	public Long BASIC;

	@Column
	public Long GROSS;

	@Column
	public Long EMP_NO;

	@Column
	public Long SPALLDED_GROUP_NO;

	@Column
	public Double SPALLDED_AMT;

	@Column
	public Double SPALLDED_PER;

	@Column
	public String PERON;

	@Column
	public String DESCR;

	@Column
	public Long APPROVED_BY;

	@Column
	public Double MAX_AMT;

	@Column
	public Long PAID;

	@Column
	public Double PAID_AMT;

	@Column
	public Double CASH_RATIO;

	@Column
	public Double CHEQUE_RATIO;

	@Column
	public Double CASH_AMT;

	@Column
	public Double CHEQUE_AMT;

	@Column
	public Double DED_AMT;

	@Column
	public Long SAL_DED_ELEMENT;

	@Column
	public Long PAYABLE_DAYS;

	@Column
	public Long NO_OF_DAY;

	@Column
	public Double NO_OF_HOUR;

	@Column
	public String REMARKS;

	@Transient
	public String EMP_NAME_ID;

	@Transient
	public String EMP_LIST_NO;

	@Transient
	public String APPROVED_BY_NAME;

	@Transient
	public Double AMT;

	@Transient
	public Long GROUP_FLAG;

	@Transient
	public Date EFFECTIVE_DATE;

	@Transient
	public Long DAY;

	@Transient
	public Long HOUR;

	@Transient
	public String DAYON;

	@Transient
	public Long ELEMENT_LIST;
	
	@Transient
	public Long EARNING_TYPE;
	
	@Transient
	public Long ROUND_DIV;
	
	@Transient
	public Long ROUND_D;
	
	@Transient
	public Long ROUND_U;

	@Transient
	public Date ALLDED_DATE;

	@Transient
	public Long JOBRULE_APPLY;

}
