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
@Table(name ="GR_COSTHEAD_BULLETIN") 
public class GrCostheadBulletin extends Model{ 

	@Id
	@Column(updatable = false)
	public Long COSTHEAD_NO;

	@Column
	public String COSTHEAD_NAME;

	@Column
	public Double ORDER_SL;

	@Column
	public Long ACTIVE_STATUS;

	
    //#IMPORT_SECTION#

} 
