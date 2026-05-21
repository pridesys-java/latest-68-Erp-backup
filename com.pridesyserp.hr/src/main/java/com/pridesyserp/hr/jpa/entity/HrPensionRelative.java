package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="HR_PENSION_RELATIVE") 
public class HrPensionRelative extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PENSION_RELATIVE_NO;

	@Column
	public Long PPO_NO;

	@Column
	public String RELATIVE_NAME;

	@Column
	public Long RELATIONSHIP_NO;

	@Column
	public String CONTACT_NO;

	
    //#IMPORT_SECTION#

} 
