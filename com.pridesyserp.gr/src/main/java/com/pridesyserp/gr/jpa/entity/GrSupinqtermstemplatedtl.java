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
@Table(name ="GR_SUPINQTERMSTEMPLATEDTL") 
public class GrSupinqtermstemplatedtl extends Model{ 

	@Id
	@Column(updatable = false)
	public Long SUPINQTERMSTEMPLATEDTL_NO;

	@Column
	public Long SUPINQTERMSTEMPLATE_NO;

	@Column
	public String TERMS_DESC;

	@Column
	public Long ORDER_SL;

	//#IMPORT_SECTION#
} 
