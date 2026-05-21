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
@Table(name ="GR_ADDITIONAL_MERCHANT") 
public class GrAdditionalMerchant extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ADDITIONAL_MERCHANT_NO;

	@Column
	public Long MERCHAN_USER_NO;

	
    //#IMPORT_SECTION#

} 
