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
@Table(name ="IN_ITEMCOMPOSITION") 
public class InItemcomposition extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ITEMCOMPOSITION_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long COMPOSITION_NO;

	@Column
	public Double USED_PCT;

	@Column
	public String DESCR;

	@Column
	public Long RM_ITEM_NO;

	
    
    
    //#IMPORT_SECTION#



} 
