package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_ITEM_GROUP_COMP_POL_SETUP")
public class InItemGroupCompPolSetup extends Model {

	@Id
	@Column(updatable = false)
	public Long ITEM_GROUP_COMP_POL_NO;

	@Column
	public Long BU_ITEM_TYPE_NO;

	@Column
	public Long ITEM_NO;
	
	@Transient
	public String ITEM_NAME;

}
