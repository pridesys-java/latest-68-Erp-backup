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
@Table(name = "HR_TRAINING")
public class HrTraining extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long APPTRAINING_NO;

	@Column
	public String TITLE;

	@Column
	public String INSTITUTE;

	@Column
	public Date FROM_DATE;

	@Column
	public Date TO_DATE;

	@Column
	public String LOCATION;

	@Column
	public Long EMP_NO;

	@Column
	public Long APP_NO;

	@Column
	public Date NEXT_SCHEDULE_DATE;

	@Column
	public Long TRN_LOOKUPDTL_NO;

	@Column
	public Long TRAINING_NO;

	@Column
	public Long TRAINING_TYPE;

	@Column
	public String COUNTRY;

	@Column
	public String FINANCE_BY;

	@Column
	public Long AMOUNT;

	@Column
	public Long YEAR;

	@Column
	public String DURATION;

	@Column
	public String GRADE;

	@Column
	public Long CAND_TRAINING_NO;

	@Transient
	public String TRAINING;

}
