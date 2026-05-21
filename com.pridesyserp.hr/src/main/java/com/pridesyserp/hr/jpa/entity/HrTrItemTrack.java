package com.pridesyserp.hr.jpa.entity;

import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.pridesyserp.core.model.Model;

@Entity
@Table(name = "TR_ITEM_TRACK")
public class HrTrItemTrack extends Model {
	@Id
	@Column(updatable = false)
	public Long TRACK_NO;

	@Column
	public String TRACK_ID;

	@Column
	public String REGISTRATION_NO;

	@Column
	public Long COST_NO;

	@Column
	public String BRAND;

	@Column
	public String MODEL;

	@Column
	public String COLOR;

	@Column
	public String CHASSIS_NO;

	@Column
	public String ENGINE_NO;

	@Column
	public Long MANUFAC_YEAR;

	@Column
	public Date PURCHASE_DATE;

	@Column
	public Long PURCHASE_VALUE;

	@Column
	public Long USED_KM;

	@Column
	public String FINANCE_COMPANY;

	@Column
	public Long OWN_COMPANY_NO;

	@Column
	public Long CUR_NO;

	@Column
	public Long EXCHANGE_RATE;

	@Column
	public Long TRANSPORT_TYPE;

	@Transient
	public List<HrTrItemAllocation> TR_ITEM_ALLOCATION;

}
