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
@Table(name ="GR_ART_FLOOR_PRIV") 
public class GrArtFloorPriv extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ART_FLOOR_PRIV_NO;

	@Column
	public Long ATRWORK_COM_PRIV_NO;

	@Column
	public Double FLOOR_NO;

	//#IMPORT_SECTION#
} 
