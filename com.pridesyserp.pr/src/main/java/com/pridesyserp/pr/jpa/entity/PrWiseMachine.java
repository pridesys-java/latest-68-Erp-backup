package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.util.Date; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="PR_WISE_MACHINE") 
public class PrWiseMachine extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PROCESSDTL_NO;

	@Column
	public Long SL_NO;

	@Column
	public Long PROCESS_NO;

	@Column
	public Long MACHINE_NO;

	@Column
	public Long ACTIVE_STAT;

} 
