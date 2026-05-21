package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_ITEM_ORDERTYPE_ACC")
public class InItemOrdertypeAcc extends Model {

	@Id
	@Column(updatable = false)
	public Long ORDERTYPE_NO;

	@Column
	public Long STOREITEM_NO;

	@Column
	public Long LOC_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long ORDER_TYPE;

	@Column
	public Long ACC_NO;

	@Column
	public String ORDER_FORM;

	@Transient
	public String ACC_NAME;

	@Transient
	public String ORDER_TYPE_NAME;

}
