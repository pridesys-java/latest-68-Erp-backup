package com.pridesyserp.kn.jpa.entity;

import com.pridesyserp.core.model.Model; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="GR_COUNTRY") 
public class GrCountry extends Model{ 

	@Id
	@Column(updatable = false)
	public Long COUNTRY_NO;

	@Column
	public String COUNTRY_NAME;

	@Column
	public String COUNTRY_ALIAS;

	@Column
	public String COUNTRY_CODE;

	
    //#IMPORT_SECTION#

} 
