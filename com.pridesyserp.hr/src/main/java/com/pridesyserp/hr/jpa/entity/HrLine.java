package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_LINE")
public class HrLine extends Model {

	@Id
	@Column(updatable = false)
	public Long LINE_NO;

	@Column
	public String LINE_ID;

	@Column
	public Long BU_TYPE_NO;

	@Column
	public String LINE_NAME;

	@Column
	public Long UNIT_ID;

	@Column
	public Long FLOOR_NO;

	@Column
	public String REMARKS;

	@Column
	public String POSITION;

	@Column
	public Long OPERATOR;

	@Column
	public Long HELPER;

	@Column
	public Long IRONMAN;

	@Column
	public Long OTHERS;

	@Column
	public Long UNIT_GROUP;

	@Column
	public String NLS_LINE_NAME;

	@Column
	public Long LINE_SL;

	@Column
	public String LINE_ALIAS;

	@Column
	public Long SUBLINE_OF;
	@Column
	public String GROUP_FLAG;
	
	@Column
	public Long BU_NO;
	
	@Column
	public String NLS_FLOOR_NAME;
	
	@Column
	public Long EXCLUDE_FLOOR_NAME;
	
	@Column
	public Long FLOOR_SL;

	@Transient
	public String LINE_TYPE;
	@Transient
	public String FLOOR_NAME;

	@Transient
	public String COMPANY_NAME;
	@Transient
	public String COMPANY_ALIAS;

	@Transient
	public String BU_NAME;

}
