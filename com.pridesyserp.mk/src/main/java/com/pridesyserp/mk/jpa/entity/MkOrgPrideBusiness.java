package com.pridesyserp.mk.jpa.entity;

import com.pridesyserp.core.model.Model;

import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "MK_ORG_PRIDE_BUSINESS")
public class MkOrgPrideBusiness extends Model {

	@Id
	@Column(updatable = false)
	public Long ORG_PRIDE_BUSINESS_NO;

	@Column
	public Long ORG_NO;

	@Column
	public Long BUSINESS_WING_NO;

	@Column
	public Long PRIDE_PROD_NO;

	@Column
	public Long MODULE_NO;

	@Column
	public String DESCRIPTION;

	@Column
	public Long ACTIVE_FLAG;

	@Column
	public Long SOLUTION_EXIST_FLAG;

	@Column
	public String SOLUTION_PROD;

	@Column
	public String SOLUTION_COMPANY;

	@Column
	public Date LAUNCH_DATE;

	@Column
	public Long CHANGE_FLAG;

	@Column
	public String CHANGE_REQUEST_BY;

	@Column
	public String CHANGE_REQUEST_REASON;

}
