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
@Table(name ="GR_TENOR") 
public class GrTenor extends Model{ 

	@Id
	@Column(updatable = false)
	public Long TENOR_NO;

	@Column
	public String TENOR_NAME;

	@Column
	public Long PI_GROUP;

	@Column
	public Long BBLC_TYPE;

	
    //#IMPORT_SECTION#

} 
