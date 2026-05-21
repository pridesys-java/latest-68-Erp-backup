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
@Table(name ="GR_FLOORWISE_ACC_HOLDER") 
public class GrFloorwiseAccHolder extends Model{ 

	@Id
	@Column(updatable = false)
	public Long FLOORWISE_ACC_HOLDER_NO;

	@Column
	public Long FLOOR_COMPANY_NO;

	@Column
	public Long FLOOR_NO;

	@Column
	public Long ACC_HOLDER_NO;

	
    //#IMPORT_SECTION#

} 
