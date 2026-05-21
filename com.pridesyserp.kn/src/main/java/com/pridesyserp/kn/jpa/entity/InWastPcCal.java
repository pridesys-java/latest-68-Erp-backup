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
@Table(name ="IN_WAST_PC_CAL") 
public class InWastPcCal extends Model{ 

	@Id
	@Column(updatable = false)
	public Long WAST_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long PROCESS_NO;

	@Column
	public Double WASTAGE_PC;

	@Column
	public Long WEFT_PCT;

	@Column
	public Long NEW_WASTAGE_PCT;

	@Column
	public Long SL_NO;

	@Column
	public Long ITEMCOLORGROUP_NO;

	
    
    //#IMPORT_SECTION#


} 
