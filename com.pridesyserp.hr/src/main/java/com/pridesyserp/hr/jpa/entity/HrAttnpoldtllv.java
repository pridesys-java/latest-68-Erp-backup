package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_ATTNPOLDTLLV")
public class HrAttnpoldtllv extends Model {

	@Id
	@Column(updatable = false)
	public Long ATTNPOLDTLLV_NO;

	@Column
	public Long ATTNPOLDTL_NO;

	@Column
	public Long LV_CNT_FROM;

	@Column
	public Long LV_CNT_TO;

	@Column
	public Long PCT;

	@Column
	public String CAL_ON;

	@Column
	public Long FIX_AMT;

}
