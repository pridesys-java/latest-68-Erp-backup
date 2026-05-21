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
@Table(name = "HR_PROCERTIFICATE")
public class HrProcertificate extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long CERTIFICATE_NO;

	@Column
	public String INSTITUTE;

	@Column
	public Date FROM_DATE;

	@Column
	public Date TO_DATE;

	@Column
	public String LOCATION;

	@Column
	public Long APP_NO;

	@Column
	public Long EMP_NO;

	@Column
	public String TITLE;

	@Column
	public String TITLE_NO;

	@Column
	public Long CAND_PROCERTIFICATE_NO;

	@Transient
	public String COURCE_TITLE;

}
