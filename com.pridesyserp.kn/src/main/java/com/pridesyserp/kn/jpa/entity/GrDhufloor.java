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
@Table(name ="GR_DHUFLOOR") 
public class GrDhufloor extends Model{ 

	@Id
	@Column(updatable = false)
	public Long DHUFLOOR_NO;

	@Column
	public Long DHUUSER_NO;

	@Column
	public Long FLOOR_NO;

	    @Transient
    public List<GrDhubuyer> GR_DHUBUYER;

    @Transient
    public List<GrDhucuttable> GR_DHUCUTTABLE;


        @Transient
    public List<GrDhuline> GR_DHULINE;

    //#IMPORT_SECTION#


} 
