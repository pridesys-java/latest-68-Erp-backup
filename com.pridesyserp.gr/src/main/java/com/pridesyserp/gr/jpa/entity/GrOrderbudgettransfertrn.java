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
@Table(name ="GR_ORDERBUDGETTRANSFERTRN") 
public class GrOrderbudgettransfertrn extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ORDERBUDGETTRANSFERTRN_NO;

	@Column
	public Long ORDERBUDGETTRANSFER_NO;

	@Column
	public Long TRN_NO;

	//#IMPORT_SECTION#
} 
