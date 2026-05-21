package com.pridesyserp.hr.jpa.entity;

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
@Table(name ="HR_PENSION_ELEMENT_POL_MST") 
public class HrPensionElementPolMst extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ELEMENT_POL_MST_NO;

	@Column
	public String ELEMENT_POL_MST_ID;

	@Column
	public Long PENSION_ELEMENT_NO;

	@Column
	public Date EFFECTIVE_DATE;

	@Column
	public Long PROCESS_WITH_SALARY;

	@Column
	public Long LOOKUPDTL_NO;

	@Transient
        public List<HrPensionElementPolDtl> HrPensionElementPolDtl;

    //#IMPORT_SECTION#

} 
