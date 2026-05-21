package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.util.Date; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="GR_MACHINE") 
public class GrMachine extends Model{ 

	@Id
	@Column(updatable = false)
	public Long MACHINE_NO;

	@Column
	public String MACHINE_NAME;

	@Column
	public String MACHINE_ALIAS;

	@Column
	public Long MACHINE_TYPE;

	@Column
	public Long ITEM_NO;

	@Column
	public Long PROCESS_NO;

} 
