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
@Table(name ="GR_PIPAYMENTCHARGE") 
public class GrPipaymentcharge extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PIPAYMENTCHARGE_NO;

	@Column
	public Long PI_NO;

	@Column
	public Long PAYMENTCHARGE_NO;

	@Column
	public Double AMOUNT;

	@Column
	public String NOTE;

	//#IMPORT_SECTION#
} 
