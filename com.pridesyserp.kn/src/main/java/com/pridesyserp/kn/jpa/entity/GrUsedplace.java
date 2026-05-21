package com.pridesyserp.kn.jpa.entity;

import com.pridesyserp.core.model.Model; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="GR_USEDPLACE") 
public class GrUsedplace extends Model{ 

	@Id
	@Column(updatable = false)
	public Long USEDPLACE_NO;

	@Column
	public String USEDPLACE_ID;

	@Column
	public String USEDPLACE_NAME;

	@Column
	public String DESCR;

	@Column
	public Long ACTIVE_STATUS;

	@Column
	public String USEDPLACE_ALIAS;

	@Column
	public String USEDPLACE_TYPE;

	@Column
	public Long COSTHEAD_NO;

	@Column
	public String KNIT_RATE_UOM_TYPE;

	@Column
	public Long KNIT_CONSUM_TYPE;

} 
