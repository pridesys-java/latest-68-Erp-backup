package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="HR_PENSION_ELEMENT") 
public class HrPensionElement extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PENSION_ELEMENT_NO;

	@Column
	public String PENSION_ELEMENT_ID;

	@Column
	public String PENSION_ELEMENT_NAME;

	@Column
	public String PENSION_ELEMENT_ID_NLS;

	@Column
	public String PENSION_ELEMENT_NAME_NLS;

	@Column
	public String ELEMENT_BEHAVE;

	@Column
	public Long IS_BASIC;

	@Column
	public Long ACTIVE_STAT;

	@Column
	public Long SL_NO;

	@Column
	public Long EFFECT_TYPE;

	@Column
	public Long ARREAR_ELEMENT;
        
        @Column
      	public String PENSION_ELEMENT_ID_NLS_UNI;

        @Column
      	public String PENSION_ELEMENT_NAME_NLS_UNI;
	
    //#IMPORT_SECTION#

} 
