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
@Table(name ="GR_PLANNER") 
public class GrPlanner extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PLANNER_NO;

	@Column
	public Long PLAN_USER_NO;

	@Column
	public Long PLAN_COMPANY_NO;

	    @Transient
    public List<GrPlannerdtl> GR_PLANNERDTL;

    //#IMPORT_SECTION#

} 
