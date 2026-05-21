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
@Table(name ="GR_USER_PRODCOMPANY") 
public class GrUserProdcompany extends Model{ 

	@Id
	@Column(updatable = false)
	public Long USER_PRODCOMPANY_NO;

	@Column
	public Long PLAN_USER_NO;

	@Column
	public Long PLAN_COMPANY_NO;

	    @Transient
    public List<GrUserProdline> GR_USER_PRODLINE;

    //#IMPORT_SECTION#

} 
