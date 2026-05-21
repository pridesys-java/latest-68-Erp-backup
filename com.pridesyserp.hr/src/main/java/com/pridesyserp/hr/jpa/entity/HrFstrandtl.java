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
@Table(name = "HR_FSTRANDTL")
public class HrFstrandtl extends Model {

	@Id
	@Column(updatable = false)
	public Long FSTRANDTL_NO;

	@Column
	public Long FSTRAN_NO;

	@Column
	public Long ELEMENT_NO;

	@Column
	public Long AMT;

	@Column
	public String DESCR;

	@Column
	public Long PAID_AMT;

	@Column
	public Long REF_NO;

	@Column
	public Long DAY_MONTH;

	@Column
	public Long DAY_MONTH_AMT;

	@Column
	public Long LOOKUPDTL_NO;

	@Column
	public Long DAY_MONTH_2;

	@Column
	public Long AMT_2;

	@Column
	public Long DAY_MONTH_AMT_2;

}
