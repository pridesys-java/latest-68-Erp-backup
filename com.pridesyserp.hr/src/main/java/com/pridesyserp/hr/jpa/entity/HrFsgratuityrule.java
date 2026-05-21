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
@Table(name = "HR_FSGRATUITYRULE")
public class HrFsgratuityrule extends Model {

	@Id
	@Column(updatable = false)
	public Long GRATUITYRULE_NO;

	@Column
	public Long ELEMENT_NO;

	@Column
	public Long MIN_SERV_PERIOD_MNTH_FROM;

	@Column
	public Long DAYS;

	@Column
	public Long LOOKUPDTL_NO;

	@Column
	public String DURATION_CAL_TYPE;

	@Column
	public Double MIN_AMT;

	@Column
	public Double PER;

	@Column
	public String PERON;

	@Column
	public Double MAX_AMT;

	@Column
	public Long FS_NO;

	@Column
	public Long JOBTITLE_NO;

	@Column
	public Long MIN_SERV_PERIOD_MNTH_TO;
	
	@Transient
	public List<HrFsgratutyruleDuraSlab> HR_FSGRATUITYRULE_DURA_SLAB;

}
