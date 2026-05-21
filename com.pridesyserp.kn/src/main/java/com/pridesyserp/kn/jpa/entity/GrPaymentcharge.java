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
@Table(name ="GR_PAYMENTCHARGE") 
public class GrPaymentcharge extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PAYMENTCHARGE_NO;

	@Column
	public String CHARGE_TERM;

	@Column
	public String CHARGE_DESC;

	@Column
	public Long CHARGE_ACC_NO;

	
    //#IMPORT_SECTION#

} 
