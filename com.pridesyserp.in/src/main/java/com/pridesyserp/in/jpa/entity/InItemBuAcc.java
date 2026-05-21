package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_ITEM_BU_ACC")
public class InItemBuAcc extends Model {

	@Id
	@Column(updatable = false)
	public Long PK_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long BU_NO;

	@Column
	public Long ACC_NO;

	@Column
	public Long STOREITEM_NO;

	@Column
	public Long LOC_NO;

	@Column
	public String ISSUE_AS;

	@Transient
	public String BU_NAME;

	@Transient
	public String ACC_NAME;

}
