package com.pridesyserp.hr.jpa.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_MOVEMENT")
public class HrMovement extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long MOVEMENT_NO;

	@Column
	public Long EMP_NO;

	@Column
	@JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSZZZZ")
	public Date IN_TIME;

	@Column
	@JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSZZZZ")
	public Date OUT_TIME;

	@Column
	public Date MOVE_DATE;

	@Column
	public Long SHIFT_NO;

	@Column
	public Long ATND_NO;

	@Column
	public String OUT_REASON;

	@Column
	public Long APPROVED_BY;

	@Column
	public Long APPROVED;

	@Column
	public String PURPOSE;

	@Transient
	public String APPROVED_BY_NAME;

	@Transient
	public String DURATION;

}
