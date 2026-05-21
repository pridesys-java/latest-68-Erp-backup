package com.pridesyserp.hr.jpa.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.pridesyserp.core.model.Model;

@Entity
@Table(name="HR_WORKER_SKILL")
public class HrWorkerSkill extends Model {
	@Id
	@Column(updatable = false)
	
	public Long WORKER_SKILL_NO; 
	
	@Column
	public Long EMP_NO;
	
	@Column
	public Long OPERATION_NO; 
	
	@Column
	public Long MACHINE_NO; 
	
	@Column
	public String GRADE;
	
	@Column
	public Long EFFICENCY;
	
	@Column
	public String DESCR;

}
