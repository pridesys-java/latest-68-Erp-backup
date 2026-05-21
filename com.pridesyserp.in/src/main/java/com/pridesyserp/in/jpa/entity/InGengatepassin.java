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
@Table(name = "IN_GENGATEPASSIN")
public class InGengatepassin extends Model {

	@Id
	@Column(updatable = false)
	public Long GENGATEPASSIN_NO;

	@Column(updatable = false)
	public String GENGATEPASSIN_ID;

	@Column
	public Date GATEPASS_DATE;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public String DESCRIPTION;

	@Column
	public String DRIVER_NAME;

	@Column
	public String VEHICLE_NO;

	@Column
	public String SUPPLIER_NAME;

	@Column
	public Long ENABLED_FLAG;

	@Column
	public String DEVICE_ID;

	@Column
	public Date SETTLE_DATE;

	@Column
	public Long SETTLE_BY;

	@Column
	public String SETTLE_DESCRIPTION;

	@Transient
	public List<InGengatepassindtl> IN_GENGATEPASSINDTL;

}
