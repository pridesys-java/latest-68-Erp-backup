package com.pridesyserp.hr.jpa.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.pridesyserp.core.model.Model;

@Entity
@Table(name = "HR_EMPCARD_LIST")
public class HrEmpCardList extends Model {
	@Id
	@Column(updatable = false)
	public Long EMPCARD_LIST_NO;
	@Column
	public Long EMP_NO;
	@Column
	public String EMP_ID;
	@Column
	public String CARD_NO;
	@Column
	public Long ACTIVE_STAT;
}
