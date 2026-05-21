package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_MANPOWER_ALLOCATION")
public class HrManpowerAllocation extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long ALLOCATION_NO;

	@Column
	public Long JOBTITLE_GROUP_NO;

	@Column
	public Long MIN_SAL;

	@Column
	public Long MAX_SAL;

	@Column
	public Long BU_NO;

	@Column
	public Long JOBTITLE_NO;

	@Column
	public Long ALLOCATE_MANPOWER;

	@Column
	public Long CURR_MANPOWER;

	@Column
	public Long OPERATION_NO;

	@Column
	public Long PRODUCT_TYPE_NO;

	@Column
	public String PROCESS_NAME;

	@Column
	public String BU_NAME;

	@Column
	public Long LINE_NO;

	@Column
	public Long ALLOCATION_MST_NO;

	@Column
	public String NOTE;

	@Column
	public Double BUDGET_SALARY;

	@Transient
	public String JOBTITLE;
	@Transient
	public String DTL_NAME;
	@Transient
	public Long PRESENT_MANPOWER;

	@Transient
	public String PRODUCT_TYPE;

}
