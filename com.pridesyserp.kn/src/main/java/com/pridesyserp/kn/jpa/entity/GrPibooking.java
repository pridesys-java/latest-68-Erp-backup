package com.pridesyserp.kn.jpa.entity;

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
@Table(name ="GR_PIBOOKING") 
public class GrPibooking extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PIBOOKING_NO;

	@Column
	public Long PI_NO;

	@Column
	public Long BOOKING_NO;

	@Column
	public Long KN_BOOKING_NO;

	//#IMPORT_SECTION#
} 
