package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_SPEALLDED_GROUP")
public class HrSpealldedGroup extends Model {

	@Id
	@Column(updatable = false)
	public Long SPALLDED_GROUP_NO;

	@Column
	public Long ELEMENT_NO;

	@Column
	public Date ALLDED_DATE;

	@Column
	public String DESCR;

	@Column
	public String TRAN_ID;

	@Column
	public Long WITH_SAL;

	@Column
	public Double AMT;

	@Column
	public Double PER;

	@Column
	public String PER_ON;

	@Column
	public Long APPROVED_BY;

	@Column
	public Double MAX_AMT;

	@Column
	public Date EFFECTIVE_DATE;

	@Column
	public Long SAL_DED_ELEMENT;

	@Column
	public Date SAL_DED_DATE;

	@Column
	public String CAL_DAY_ON;

	@Transient
	public String EMP_LIST_NO;
	@Transient
	public String GROSS_TYPE;

	@Transient
	public Long HR_LEAVE_HOUR;

	@Transient
	public String APPROVED_BY_NAME;
	@Transient
	public String EMP_NAME_ID;

	@Transient
	public String ELEMENT_NAME;

	@Transient
	public List<HrSpealldeddtlGroup> DTL_LIST;

}
