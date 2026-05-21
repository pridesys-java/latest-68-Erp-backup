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
@Table(name = "IN_GENGATEPASS")
public class InGengatepass extends Model {

	@Id
	@Column(updatable = false)
	public Long GENGATEPASS_NO;

	@Column(updatable = false)
	public String GENGATEPASS_ID;

	@Column
	public Long GATEPASS_STATUS_NO;

	@Column
	public Long GATEPASS_TYPE;

	@Column
	public Date GENGATEPASS_DATE;

	@Column
	public Long FROM_BU_NO;

	@Column
	public String TO_BU_NAME;

	@Column
	public Long TO_COMPANY_NO;

	@Column
	public String TO_COMPANY_NAME;

	@Column
	public String TO_COMPANY_ADD;

	@Column
	public Long COMPANY_TYPE;

	@Column
	public String CONTACT_PERSON;

	@Column
	public String DRIVER_NAME;

	@Column
	public String PHONE_NO;

	@Column
	public String TRUCK_NO;

	@Column
	public String DESCRIPTION;

	@Column
	public Long GATEPASS_STAT;

	@Column
	public String BEARER;

	@Column
	public String BEARER_PHONE_NO;

	@Column
	public String CONTACT_PERSON_PHONE;

	@Column
	public Date EXPECTED_RETURN_DATE;

	@Column
	public Long FROM_COMPANY_NO;

	@Column
	public Long GATEPASS_ID_COUNT;

	@Column
	public Long GATEPASS_CANCEL;

	@Column
	public String AUTHORISE_BY;

	@Column
	public String OLD_ID;

	@Column
	public Long RESPONSIBLE_PERSON_NO;

	@Column
	public Long PREPARED_BY;

	@Column
	public Date RETURN_DATE;

	@Column
	public Long VEHICLE_TYPE;

	@Column
	public Long CANCEL_BY;

	@Column
	public Long SMP_NO;

	@Column
	public Long ENTRY_TYPE;

	@Column
	public Long STATUS_NO;

	@Column
	public Long NEXT_STATUS_NO;

	@Column
	public Long APPSET_NO;

	@Column
	public String APPROVE_STAT;

	@Column
	public Long APPROVE_BY;

	@Column
	public Date APPROVE_DATE;

	@Column
	public String CANCEL_NOTE;

	@Column
	public Long SETTLED;

	@Column
	public String SETTLE_NOTE;

	@Column
	public Long BU_NO;

	@Column
	public String LICENSE_NO;

	@Column
	public Long ACTIVE_FLAG;

	@Column
	public Long COMPANY_NO;

	@Transient
	public String GETPASS_STAT;

	@Transient
	public List<InGengatepassdtl> DTL_LIST;

	@Transient
	public String COMPANY_NAME;

	@Transient
	public String BU_NAME;

	@Transient
	public String TRN_LIST;

}
