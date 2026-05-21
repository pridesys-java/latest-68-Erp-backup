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
@Table(name ="GR_BUYERSTYLE_CATEGORY") 
public class GrBuyerstyleCategory extends Model{ 

	@Id
	@Column(updatable = false)
	public Long BUYERSTYLE_CATEGORY_NO;

	@Column
	public String BUYERSTYLE_CATEGORY_ID;

	@Column
	public String BUYERSTYLE_CATEGORY_NAME;

	
    //#IMPORT_SECTION#

} 
