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
@Table(name ="GR_TNATEMPLATE_USER") 
public class KnTnatemplateUser extends Model{ 

	@Id
	@Column(updatable = false)
	public Long TNATEMPLATE_USER_NO;

	@Column
	public Long TNATEMPLATEDTL_NO;

	@Column
	public Long EMP_NO;

	
    //#IMPORT_SECTION#

} 
