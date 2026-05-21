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
@Table(name ="GR_ATRWORK_COM_PRIV") 
public class GrAtrworkComPriv extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ATRWORK_COM_PRIV_NO;

	@Column
	public Long USER_NO;

	@Column
	public Long ATRWORK_COMPANY_NO;

	    @Transient
    public List<GrArtFloorPriv> GR_ART_FLOOR_PRIV;

    //#IMPORT_SECTION#

} 
