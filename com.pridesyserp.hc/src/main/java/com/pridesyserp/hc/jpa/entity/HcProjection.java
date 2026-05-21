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
@Table(name = "HC_PROJECTION")
public class HcProjection extends Model {

	@Id
	@Column(updatable = false)
	public Long PROJECTION_NO;

	@Column
	public String PROJECTION_ID;

	@Column
	public Date PROJECTION_DATE;

	@Column
	public Double BUYER_NO;

	@Column
	public Long BU_NO;

	@Column
	public Long BUYERSEASON_NO;

	@Column
	public Long MERCHAN_USER_NO;

	@Column
	public Long ACC_HOLDER_NO;

	@Column
	public Long YEAR;

	@Column
	public String DESCR;

	@Transient
	List<HcProjectiondtl> HC_PROJECTIONDTL;

}
