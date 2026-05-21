package com.pridesyserp.hr.jpa.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_OTREQDTL")
public class HrOtreqdtl extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long REQDTL_NO;

	@Column
	public Long REQ_NO;

	@Column
	public Long LINE_NO;

	@Column
	public Long JOBTITLE_NO;

	@Column
	public Long ZONE_NO;

	@Column
	// @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSZZZZ")
	public Date START_TIME;

	@Column
	// @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSZZZZ")
	public Date END_TIME;

	@Column
	public Long REQ_PERSON;

	@Column
	public Long APPROVED_PERSON;

	@Column
	public Long PRESENT_MP;

	@Column
	public Long PERSON_HOUR;

	@Column
	public Long OT_TYPE;

	@Column
	public Long NO_OF_TIFIN;

	@Column
	public Long TIFIN_TYPE;

	@Column
	public String DESCR;

	@Column
	public Long MGT_APRV_MP;

	@Column
	public Long JOBTITLE_GROUP_NO;

	@Column
	public String ZONE_NAME;

	@Transient
	public List<HrOtemp> DTL_LIST;
	
	@Transient
	public String JOBTITLE_GROUP;
	
	@Transient
	public String LINE_NAME;

	@Transient
	public Long MAN_HOUR;

}
