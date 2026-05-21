package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PR_DESIGNRAW")
public class PrDesignraw extends Model {

	@Id
	@Column(updatable = false)
	public Long DESIGNRAW_NO;

	@Column
	public Long DESIGNFG_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long DESIGNRAW_QTY;

	@Column
	public Long DESIGNRAW_WQTY;

	@Column
	public Long DESIGNRAW_WPCT;

	@Column
	public Long EST_PRICE;

	@Column
	public String DESIGNRAW_DESCR;

}
