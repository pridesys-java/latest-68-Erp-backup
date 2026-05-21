package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_SERVICE_ITEM")
public class HrServiceItem extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long SERVICE_ITEM_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public String ITEM_NAME;

	@Column
	public Long SL_NO;

	@Column
	public String REMARKS;

	@Column
	public Long SERVICE_TYPE_NO;

	@Transient
	public Long SERVICES_NO;

	@Transient
	public Long STATUS_NO;

	@Transient
	public Long BU_NO;
	
	@Transient
	public Long REQ_FROM;

	@Transient
	public String EMP_MOBILE;
	
	@Transient
	public Long APPROV_AMT;
	
	@Transient
	public Long APPROVED_QTY;
	
	@Transient
	public Long REQUIRED_QTY;
	
	@Transient
	public String MOBILE_NUMBER;

}
