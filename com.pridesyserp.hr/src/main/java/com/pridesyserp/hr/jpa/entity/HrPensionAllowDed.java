package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model; 
import java.util.Date; 
import java.util.List; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name ="HR_PENSION_ALLOW_DED") 
public class HrPensionAllowDed extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PENSION_ALLOW_DED_NO;

	@Column
	public Long PENSION_ELEMENT_NO;

	@Column
	public Date TRAN_DATE;

	@Column
	public String TRAN_ID;

	@Column
	public String REMARKS;

	@Column
	public Date EFFECTIVE_DATE;

	@Column
	public Long AMT;

	@Column
	public Long PCT;

	@Column
	public String PCT_ON;

	@Column
	public Long WITH_SAL;

	@Transient
        public List<HrPensionAllowDedDtl> HrPensionAllowDedDtl;

    //#IMPORT_SECTION#

} 
