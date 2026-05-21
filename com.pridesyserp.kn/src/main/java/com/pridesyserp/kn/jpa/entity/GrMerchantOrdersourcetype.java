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
@Table(name ="GR_MERCHANT_ORDERSOURCETYPE") 
public class GrMerchantOrdersourcetype extends Model{ 

	@Id
	@Column(updatable = false)
	public Long MERCHANT_ORDERSOURCETYPE_NO;

	@Column
	public Long MERCHAN_USER_NO;

	@Column
	public Long ORDERSOURCETYPE_NO;

	@Column
	public Long ACTIVE_FLAG;

	
    //#IMPORT_SECTION#

} 
