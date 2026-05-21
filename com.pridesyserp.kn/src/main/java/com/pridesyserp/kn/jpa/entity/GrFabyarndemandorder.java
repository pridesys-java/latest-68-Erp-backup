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
@Table(name ="GR_FABYARNDEMANDORDER") 
public class GrFabyarndemandorder extends Model{ 

	@Id
	@Column(updatable = false)
	public Long FABYARNDEMANDORDER_NO;

	@Column
	public Long FABYARNDEMANDITEM_NO;

	@Column
	public Long ORDERSIZEDTL_NO;

	@Column
	public Long STATUS;

	@Column
	public String NOTE;

	@Column
	public Long DEMANDORDER_QTY;

	
    
    //#IMPORT_SECTION#


} 
