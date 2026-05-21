package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.util.Date; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="GR_ACCDEFSIZE") 
public class GrAccdefsize extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ACCDEFSIZE_NO;

	@Column
	public Long BUYERSTYLE_NO;

	@Column
	public String GMT_SIZE;

	@Column
	public Long CATEGORY_NO;

	@Column
	public String ITEM_SIZE;

	@Column
	public String DESCR;

	@Column
	public String REMARKS;

	@Column
	public Long MARKET_RATE;

	@Column
	public Long BU_NO;

} 
