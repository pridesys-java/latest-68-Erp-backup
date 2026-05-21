package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_GENGATEPASSINDTL")
public class InGengatepassindtl extends Model {

	@Id
	@Column(updatable = false)
	public Long GENGATEPASSINDTL_NO;

	@Column
	public Long GENGATEPASSIN_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long UOM_NO;

	@Column
	public Long QUANTITY;

	@Column
	public String DESCR;

}
