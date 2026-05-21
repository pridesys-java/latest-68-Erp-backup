package com.pridesyserp.mk.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "MK_ORG_ADDRESS")
public class MkOrgAddress extends Model {

	@Id
	@Column(updatable = false)
	public Long ORG_ADDRESS_NO;

	@Column
	public Long ORG_NO;

	@Column
	public Long ADDRESS_TYPE_NO;

	@Column
	public String ADDRESS;

	@Column
	public String ADD_DETAIL;

	@Column
	public Long ADD_UNION;

	@Column
	public Long ADD_THANA;

	@Column
	public Long ADD_DISTRICT;

	@Column
	public Long ADD_DIVISION;

	@Column
	public Long ADD_PROVINCE;

	@Column
	public Long ADD_COUNTRY;

	@Column
	public String ADD_LATITUDE;

	@Column
	public String ADD_LONGITUDE;

	@Column
	public Long DISTANCE;

	@Column
	public Long ACTIVE_FLAG;

}
