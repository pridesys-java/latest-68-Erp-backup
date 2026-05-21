package com.pridesyserp.kn.jpa.entity;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.util.Date; 
import java.util.List; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name ="PR_SETUP_PROCESS") 
public class PrSetupProcess extends Model{

	@Id
	@Column(updatable = false)
	public Long USED_PLACE;

	@Column
	public String PROCESS_NAME;

	@Column
	public Long ACTIVE_STAT;

	@Column
	public String DESCR;

	@Column
	public Long RATE;

	@Column
	public Long EXCHANGE_RATE;

	@Column
	public Long CUR_NO;

	@Column
	public Date EFFECTIVE_DATE;

	@Column
	public Long WEIGHT_FROM;

	@Column
	public Long WEIGHT_TO;

	//#IMPORT_SECTION#
} 
