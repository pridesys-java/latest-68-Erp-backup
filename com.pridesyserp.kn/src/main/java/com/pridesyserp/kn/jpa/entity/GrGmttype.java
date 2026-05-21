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
@Table(name ="GR_GMTTYPE") 
public class GrGmttype extends Model{ 

	@Id
	@Column(updatable = false)
	public Long GMTTYPE_NO;

	@Column
	public String GMTTYPE_ID;

	@Column
	public String GMTTYPE_NAME;

	@Column
	public Long ORDER_SL;

	@Column
	public Long ACTIVE_FLAG;

	
    //#IMPORT_SECTION#

} 
