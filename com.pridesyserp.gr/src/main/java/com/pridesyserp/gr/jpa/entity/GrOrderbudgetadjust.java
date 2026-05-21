package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_ORDERBUDGETADJUST")
public class GrOrderbudgetadjust extends Model {

	@Id
	@Column(updatable = false)
	public Long ORDERBUDGETADJUST_NO;

	@Column
	public Long ORDERBUDGETDTL_NO;

	@Column
	public Long TRN_NO;

	@Column
	public Long ADJUST_VAL;

	@Column
	public String REMARKS;

}
