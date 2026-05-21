package com.pridesyserp.gr.jpa.entity;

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
@Table(name ="GR_BUYERSEASON") 
public class GrBuyerseason extends Model{ 

	@Id
	@Column(updatable = false)
	public Long BUYERSEASON_NO;

	@Column
	public Long BUYER_NO;

	@Column
	public String SEASON_CODE;

	@Column
	public String SEASON_NAME;

	@Column
	public String SEASON_DETAIL;

	@Column
	public Long ACTIVE_FLAG;

	//#IMPORT_SECTION#
} 
