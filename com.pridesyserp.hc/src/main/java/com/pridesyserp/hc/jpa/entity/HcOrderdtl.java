package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HC_ORDERDTL")
public class HcOrderdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long ORDERDTL_NO;

	@Column
	public Long ORDER_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long QTY;

	@Column
	public Double RATE;

	@Column
	public Long PROJECTIONDTL_NO;

	@Column
	public Date DEL_DATE;

	@Column
	public Long ORDER_SL;

	@Transient
	public List<HcOrderCountrydtl> HC_ORDERCOUNTRYDTL;

	@Transient
	public List<HcOrderdtlprocess> HC_ORDERDTLPROCESS;

}
