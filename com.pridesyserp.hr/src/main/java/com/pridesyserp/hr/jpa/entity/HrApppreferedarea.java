package com.pridesyserp.hr.jpa.entity;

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
@Table(name ="HR_APPPREFEREDAREA") 
public class HrApppreferedarea extends Model{ 

	@Column
	public Long PREFEREDAREA_NO;

	@Column
	public Long APP_NO;

	@Column
	public Long PREFERENCE_SL;

	@Id
	@Column(updatable = false)
	public Long APPPREFEREDAREA_NO;

	
    //#IMPORT_SECTION#

} 
