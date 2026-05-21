package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_ITEM_LOADDTL")
public class InItemLoaddtl extends Model {

	@Id
	@Column(updatable = false)
	public Long LOADDTL_NO;

	@Column
	public Long LOAD_NO;

	@Column
	public String GROUP_ITEM_NAME;

	@Column
	public Long GROUP_ITEM_NO;

	@Column
	public String ITEM_NAME;

	@Column
	public Long ITEM_NO;

	@Column
	public String UOM_NAME;

	@Column
	public Long UOM_NO;

	@Column
	public Long ALREADY_EXISTS_FLAG;

	@Transient
	public String TRN_ID;

}
