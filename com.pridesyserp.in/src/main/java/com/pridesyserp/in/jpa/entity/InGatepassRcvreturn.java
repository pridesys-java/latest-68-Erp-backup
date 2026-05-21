package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_GATEPASS_RCVRETURN")
public class InGatepassRcvreturn extends Model {

	@Id
	@Column(updatable = false)
	public Long GATEPASS_RCVRETURN_NO;

	@Column
	public String GATEPASS_RCVRETURN_ID;

	@Column
	public Date GATEPASS_RCVRETURN_DATE;

	@Column
	public Long GATEPASS_RCV_NO;

	@Column
	public String REMARKS;

	@Column
	public Long VEHICLE_TYPE;

	@Column
	public String LICENSE_NO;

	@Column
	public String CONTACT_PERSON;

	@Column
	public String BEARER;

	@Column
	public String DRIVER_NAME;

	@Column
	public String CONTACT_PERSON_PHONE;

	@Column
	public String BEARER_PHONE_NO;

	@Column
	public String PHONE_NO;

	@Column
	public String TRUCK_NO;

	@Column
	public Long SETTLED;

	@Transient
	public List<InGatepassRcvreturndtl> IN_GATEPASS_RCVRETURNDTL;

}
