package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_REQAPPROVAL")
public class InReqapproval extends Model {

	@Id
	@Column(updatable = false)
	public Long APPROVAL_NO;

	@Column
	public Long EMP_NO;

	@Column
	public String APRV_FLAG;

	@Column
	public String DESCR;

	@Column
	public Long REQ_NO;

	@Column
	public Date APPROVE_DATE;

	@Column
	public Long APP_NO;

	@Column
	public Long LEVEL_SEQ;

	@Column
	public String DIRECT_FLAG;

	@Column
	public Long STATUS_NO;

	@Column
	public String NAME;

	@Column
	public Long APPSET_TEMPLATE_NO;

	@Column
	public Long MENDATORY_FLAG;

	@Transient
	public String STATUS_NAME;

	@Transient
	public String REQ_STATUS;

	@Transient
	public String STATUS;

	@Transient
	public Long APPROVE_FLAG;

}
