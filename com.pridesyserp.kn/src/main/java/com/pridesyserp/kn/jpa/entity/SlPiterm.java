package com.pridesyserp.kn.jpa.entity;

import com.pridesyserp.core.model.Model; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="SL_PITERM") 
public class SlPiterm extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PITERM_NO;

	@Column
	public String TNAME;

	@Column
	public String DESCRIPTION;

	@Column
	public Long PI_NO;
        
        @Column
	public Long ORDER_SL;

	
    //#IMPORT_SECTION#

} 
