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
@Table(name ="GR_ORDERFAB_SERVICE") 
public class GrOrderfabService extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ORDERFAB_SERVICE_NO;

	@Column
	public Long ORDERFAB_NO;

	@Column
	public Long SERVICE_NO;

	@Column
	public Long SL_NO;

	
    //#IMPORT_SECTION#

} 
