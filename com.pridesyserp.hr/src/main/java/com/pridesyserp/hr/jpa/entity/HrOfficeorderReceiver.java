package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.util.Date; 
import java.util.List; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name ="HR_OFFICEORDER_RECEIVER") 
public class HrOfficeorderReceiver extends Model{ 

	@Id
	@Column(updatable = false)
	public Long OFFICEORDER_RECEIVER_NO;

	@Column
	public Long EMP_NO;

	@Column
	public Long JOBTITLE_NO;

	@Column
	public String JOBTITLE;

	@Column
	public Long BU_NO;

	@Column
	public String BU_NAME;

	@Column
	public Long SL;

	@Column
	public Long APP_PROCESSTYPE_NO;

	@Column
	public Long REF_ORDER_NO;

	@Column
	public Long OFFICE_ORDER_TEXT_NO;

	//#IMPORT_SECTION#
} 
