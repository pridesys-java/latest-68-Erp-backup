package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_EXITCHECKLIST")
public class HrExitchecklist extends Model {

	@Id
	@Column(updatable = false)
	public Long EXITCHECKLIST_NO;

	@Column
	public String EXITCHECKLIST_NAME;

	@Column
	public Long RESPONSIBLE_BU_NO;

	@Column
	public Long ORDER_SL;

}
