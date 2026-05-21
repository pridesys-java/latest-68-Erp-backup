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
@Table(name ="IN_ITEM_CONSUMPTION") 
public class InItemConsumption extends Model{ 

	@Id
	@Column(updatable = false)
	public Long CONS_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long USED_PLACE;

	@Column
	public Long RM_ITEM_NO;

	@Column
	public String REF_CODE;

	@Column
	public Long USED_PC;

	@Column
	public Long CONSUMPTION_QTY;

	@Column
	public String TYPE;

	@Column
	public String DESCR;

	@Column
	public Long ACTUAL;

	@Column
	public String YARN_TYPE;

	@Column
	public String ITEM_TYPE;

	@Column
	public Long SUB_PROCESS_NO;

	@Column
	public String COLOR;

	@Column
	public Long DYEING_FLAG;

	@Column
	public String SHORT_NAME;

	@Column
	public Long GSM_MAX;

	@Column
	public Long GSM_MIN;

	@Column
	public String COLOR_CODE;

	@Column
	public Long ITEMCOLORGROUP_NO;

	@Column
	public Long PROCESS_NO;

	@Column
	public Long USED_PCT;

	
    //#IMPORT_SECTION#

} 
