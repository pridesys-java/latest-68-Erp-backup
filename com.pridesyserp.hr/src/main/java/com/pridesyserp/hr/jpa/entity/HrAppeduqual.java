package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_APPEDUQUAL")
public class HrAppeduqual extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long APPEDUQUAL_NO;

	@Column
	public Long EDULEVEL_NO;

	@Column
	public Long EDUAREA_NO;

	@Column
	public Long EDUMAJOR_NO;

	@Column
	public Long INST_NO;

	@Column
	public Long CGPA;

	@Column
	public Long OUT_OF;

	@Column
	public Long EMP_NO;

	@Column
	public Long YEAR_OF_PASS;

	@Column
	public Long APP_NO;

	@Column
	public String RESULT_TYPE;

	@Column
	public String GRADE;

	@Column
	public Long LAST_QUAL_FLAG;

	@Column
	public String REMARKS;

	@Column
	public Long EDUBOARD_NO;

	@Column
	public Long ROLL_NO;

	@Column
	public Long COURSE_DURATION;

	@Column
	public Long CAND_EDUQUAL_NO;

	@Column
	public String EDUINST_NAME;

	@Column
	public String CERTIFICATE_FILE_PATH;

	@Column
	public String MARKSHEET_FILE_PATH;

	@Transient
	public String EDUMAJOR_NAME;

	@Transient
	public String EDULEVEL_NAME;

	@Transient
	public String EDUAREA_NAME;

	@Transient
	public String EDUBOARD_NAME;

}
