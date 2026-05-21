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
@Table(name ="GR_BOOKINGTERMSTEMPLATEDTL") 
public class GrBookingtermstemplatedtl extends Model{ 

	@Id
	@Column(updatable = false)
	public Long BOOKINGTERMSTEMPLATEDTL_NO;

	@Column
	public Long BOOKINGTERMSTEMPLATE_NO;

	@Column
	public String TERMS_DESC;

	@Column
	public Long ORDER_SL;

	//#IMPORT_SECTION#
} 
