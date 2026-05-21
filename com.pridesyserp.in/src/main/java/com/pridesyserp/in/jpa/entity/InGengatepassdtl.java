package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_GENGATEPASSDTL")
public class InGengatepassdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long IN_GENGATEPASSDTL_NO;

	@Column
	public String BATCH_NO;

	@Column
	public String LOT_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long SMPSIZE_NO;

	@Column
	public String JOB_NO;

	@Column
	public Long GENGATEPASS_NO;

	@Column
	public String ITEM_NAME;

	@Column
	public Long UOM_NO;

	@Column
	public Double QUANTITY;

	@Column
	public String DTL_DESCRIPTION;

	@Column
	public String REMARKS;

	@Column
	public Long TRACK_NO;

	@Column
	public Long BUYERSTYLE_NO;

	@Column
	public String COLOR;

	@Column
	public Long BUYER_NO;

	@Column
	public String BUYER_NAME;

	@Column
	public String BUYERSTYLE_NAME;

	@Transient
	public String UOM_NAME;

}
