package com.pridesyserp.hr.jpa.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.pridesyserp.core.model.Model;

@Entity
@Table(name = "TR_ITEM_ALLOCATION")
public class HrTrItemAllocation extends Model {
	@Id
	@Column(updatable = false)
	public Long ALLOCATION_NO;

	@Column
	public Date ALLOCATION_DATE;

	@Column
	public Long TRACK_NO;

	@Column
	public Long EMP_NO;

	@Column
	public Date START_DATE;

	@Column
	public Date END_DATE;

	@Column
	public String NOTE;

}
