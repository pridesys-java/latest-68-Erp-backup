package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HC_ORDERCOUNTRYDTL")
public class HcOrderCountrydtl extends Model {

	@Id
	@Column(updatable = false)
	public Long ORDERCOUNTRYDTL_NO;

	@Column
	public Long COUNTRY_NO;

	@Column
	public Long ORDERDTL_NO;

	@Column
	public Date DEL_DATE;

	@Column
	public Long DELMODE_NO;

	@Column
	public Double ORDER_QTY;

}
