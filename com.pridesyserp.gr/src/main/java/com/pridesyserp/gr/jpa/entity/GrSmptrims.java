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
@Table(name ="GR_SMPTRIMS") 
public class GrSmptrims extends Model{ 

	@Id
	@Column(updatable = false)
	public Long SMPTRIMS_NO;

	@Column
	public Long SMP_NO;

	@Column
	public Long SMPTRIMSHEAD_NO;

	@Column
	public String DESCRIPTION;

	@Column
	public Long SMPSTYLE_NO;

	@Column
	public String ITEM_QTY;

	@Column
	public String ITEM_CHOOSE_OPTION;

	@Column
	public Long USEDPLACE_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long UOM_NO;

	@Column
	public Long COSTHEAD_NO;

	@Column
	public String USED_PLACE;

	
    //#IMPORT_SECTION#

} 
