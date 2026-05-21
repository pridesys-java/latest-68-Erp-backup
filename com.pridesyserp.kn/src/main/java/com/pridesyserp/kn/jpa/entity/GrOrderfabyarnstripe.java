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
@Table(name ="GR_ORDERFABYARNSTRIPE") 
public class GrOrderfabyarnstripe extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ORDERFABYARNSTRIPE_NO;

	@Column
	public Long ORDERFABCONSUMDTL_NO;

	@Column
	public Long ORDERFAB_NO;

	@Column
	public String STRIPE_COLOR;

	@Column
	public Double RATIO;
        
        @Column
	public String STRIPE_MEASUREMENT;
                
        @Column
	public String NOTE;

	
    //#IMPORT_SECTION#

} 
