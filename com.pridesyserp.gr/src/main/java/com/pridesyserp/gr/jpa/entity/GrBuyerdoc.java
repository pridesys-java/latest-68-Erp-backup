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
@Table(name ="GR_BUYERDOC") 
public class GrBuyerdoc extends Model{ 

	@Id
	@Column(updatable = false)
	public Long BUYERDOC_NO;

	@Column
	public Long BUYER_NO;

	@Column
	public Long DOC_SL;

	@Column
	public String DOC_NAME;

	
    //#IMPORT_SECTION#

} 
