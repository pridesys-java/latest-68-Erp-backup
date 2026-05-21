package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_ATTN_REQ_MST")
public class HrAttnReqMst extends Model {

	@Id
	@Column(updatable = false)
	public Long ATTN_REQMST_NO;

	@Column
	public String ATTN_REQMST_ID;

	@Column
	public Date REQ_DATE;

	@Column
	public Date ATTN_START_DATE;

	@Column
	public Date ATTN_END_DATE;

	@Column
	public Long EMP_NO;

	@Column
	public Long SERVICE_TYPE_NO;

	@Column
	public String REQ_STATUS;

	@Column
	public Long STATUS_NO;

	@Column
	public String REMARKS;

	@Column
	public Long NEXT_STATUS_NO;

	@Column
	public Long BU_NO;

	@Column
	public Long FLOOR_NO;

	@Column
	public Long DEPARTMENT_NO;

	@Column
	public Long LINE_NO;

	@Column
	public Long SECTION_NO;

	@Transient
	public List<HrAttnReq> DTL_LIST;

	@Transient
	public String BU_NAME;

	@Transient
	public String EMP_ID;

	@Transient
	public String EMP_NAME;

	@Transient
	public String JOBTITLE;
}
