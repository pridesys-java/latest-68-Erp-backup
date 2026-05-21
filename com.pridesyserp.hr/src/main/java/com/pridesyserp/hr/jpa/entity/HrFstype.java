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
@Table(name = "HR_FSTYPE")
public class HrFstype extends Model {

	@Id
	@Column(updatable = false)
	public Long FS_NO;

	@Column
	public String FS_NAME;

	@Column
	public String DESCR;

	@Column
	public Long FS_MIN_PRESENT_DAY;

	@Transient
	public List<HrFseleaverule> LEAVERULE_LIST;

	@Transient
	public List<HrFsgratuityrule> GRATUITY_RULE_LIST;

	@Transient
	public List<HrFspfrule> HR_FSPFRULE;

	@Transient
	public List<HrFssalelement> HR_FSSALELEMENT;

	@Transient
	public List<HrFsnoticerule> HR_FSNOTICERULE;

	@Transient
	public List<HrFsfestivalrule> HR_FSFESTIVALRULE;

}
