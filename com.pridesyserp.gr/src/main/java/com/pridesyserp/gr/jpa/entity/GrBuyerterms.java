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
@Table(name ="GR_BUYERTERMS") 
public class GrBuyerterms extends Model{ 

	@Id
	@Column(updatable = false)
	public Long BUYERTERMS_NO;

	@Column
	public Long BUYER_NO;

	@Column
	public Long TERM_SL;

	@Column
	public String TERMS_DESC;

	
    //#IMPORT_SECTION#

} 
