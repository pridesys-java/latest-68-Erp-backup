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
@Table(name ="GR_DHUUSER") 
public class GrDhuuser extends Model{ 

	@Id
	@Column(updatable = false)
	public Long DHUUSER_NO;

	@Column
	public Long PROCESS_NO;

	@Column
	public Long USER_NO;

	@Column
	public Long DEFAULT_FLAG;

	    @Transient
    public List<GrDhubuyer> GR_DHUBUYER;

    @Transient
    public List<GrDhucuttable> GR_DHUCUTTABLE;

    @Transient
    public List<GrDhufloor> GR_DHUFLOOR;

    


    //#IMPORT_SECTION#


} 
