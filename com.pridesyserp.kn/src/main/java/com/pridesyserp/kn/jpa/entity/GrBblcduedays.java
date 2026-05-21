package com.pridesyserp.kn.jpa.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.pridesyserp.core.model.Model;

@Entity
@Table(name ="GR_BBLCDUEDAYS") 
public class GrBblcduedays extends Model{ 

	@Id
	@Column(updatable = false)
	public Long BBLCDUEDAYS_NO;

	@Column
	public Date EFECTIVE_FROM_DATE;

	@Column
	public Date EFECTIVE_TO_DATE;

	@Column
	public Long EFECTIVE_DAYS;

	@Column
	public String MATURITY_TYPE;

	
    //#IMPORT_SECTION#

} 
