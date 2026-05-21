package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.util.Date; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="GR_PARTS") 
public class GrParts extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PARTS_NO;

	@Column
	public String PARTS_NAME;

	@Column
	public String PARTS_ALIAS;

	@Column
	public Long ORDER_SL;

} 
