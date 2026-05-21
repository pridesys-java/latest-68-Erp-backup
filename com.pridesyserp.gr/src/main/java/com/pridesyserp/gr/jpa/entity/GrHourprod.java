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
@Table(name ="GR_HOURPROD") 
public class GrHourprod extends Model{ 

	@Id
	@Column(updatable = false)
	public Long HOURPROD_NO;

	@Column
	public Date EFFECTIVE_DATE;

	    @Transient
    public List<GrHourproddtl> GR_HOURPRODDTL;

    //#IMPORT_SECTION#

} 
