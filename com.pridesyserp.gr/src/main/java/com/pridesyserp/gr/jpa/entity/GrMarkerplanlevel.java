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
@Table(name ="GR_MARKERPLANLEVEL") 
public class GrMarkerplanlevel extends Model{ 

	@Id
	@Column(updatable = false)
	public Long MARKERPLANLEVEL_NO;

	@Column
	public String MARKERPLANLEVEL_NAME;

	@Column
	public Long ORDER_SL;

	@Column
	public Long ACTIVE_STATUS;

	
    //#IMPORT_SECTION#

} 
