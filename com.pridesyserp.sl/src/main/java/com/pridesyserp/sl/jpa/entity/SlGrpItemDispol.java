package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_GRPITEM_DISPOL")
public class SlGrpItemDispol extends Model {

	@Id
	@Column(updatable = false)
	public Long GRPITEM_DISPOL_NO;

	@Column
	public String GRPITEM_DISPOL_ID;

	@Column
	public Long GRP_ITEM_NO;

	@Column
	public Long SALES_TYPE_NO;

	@Column
	public Long DISC_PCT;

	@Transient
	public String GRP_ITEM;

	@Transient
	public String SALES_TYPE_NAME;

}
