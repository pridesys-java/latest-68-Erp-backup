package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_EMP_TRANSPORT")
public class HrEmpTransport extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long EMP_TRANSPORT_NO;

	@Column
	public Long EXCLUDE_LATE;

	@Column
	public Long EMP_NO;

	@Column
	public Long PAYMENT_FLAG;

	@Column
	public Long PICK_POINT;

	@Column
	public Long DEST_POINT;

	@NotNull
	@Column
	public Date ST_DATE;

	@Column
	public Date END_DATE;

	@Column
	public Long ACTIVE_STAT;

	@Column
	public String VEHICLE_NO;

	@Column
	public String VEHICLE_TYPE;

	@Transient
	public String DEST_POINT_NAME;
	@Transient
	public String EMP_NAME_ID;
	@Transient
	public String PICK_POINT_NAME;

}
