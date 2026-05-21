package com.pridesyserp.kn.jpa.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.pridesyserp.core.model.Model;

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
