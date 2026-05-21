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
@Table(name ="GR_ORDERFABDTL") 
public class GrOrderfabdtl extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ORDERFABDTL_NO;

	@Column
	public Long ORDERFAB_NO;

	@Column
	public String SIZE_GRP;

	@Column
	public Double UNIT_CONSUM;

	@Column
	public Double CONSUM_UNIT;

	@Column
	public Double WASTAGE_PCT;

	@Column
	public Double BULK_CONSUM;

	@Column
	public Double BULK_WASTAGE_PCT;

	@Column
	public String GMT_SIZE;

	
    //#IMPORT_SECTION#

} 
