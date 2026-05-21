package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_SHIFT")
public class HrShift extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long SHIFT_NO;

	@Column
	public String SHIFT_ID;

	@Column
	public Long DEFAULT_SHIFT;

	@Column
	public String SHIFT_ID_NLS;

	@Transient
	public List<HrShiftdtl> DTL_LIST;

}
