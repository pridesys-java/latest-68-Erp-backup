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
@Table(name ="GR_BOOKINGTERMSTEMPLATE") 
public class GrBookingtermstemplate extends Model{ 

	@Id
	@Column(updatable = false)
	public Long BOOKINGTERMSTEMPLATE_NO;

	@Column
	public String BOOKINGTERMSTEMPLATE_ID;

	@Column
	public String TEMPLATE_NAME;

	    @Transient
    public List<GrBookingtermstemplatedtl> GR_BOOKINGTERMSTEMPLATEDTL;

    //#IMPORT_SECTION#

} 
