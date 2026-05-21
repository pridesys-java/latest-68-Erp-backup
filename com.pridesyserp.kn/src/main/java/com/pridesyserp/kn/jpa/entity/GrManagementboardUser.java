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
@Table(name ="GR_MANAGEMENTBOARD_USER") 
public class GrManagementboardUser extends Model{ 

	@Id
	@Column(updatable = false)
	public Long MANAGEMENTBOARD_USER_NO;

	@Column
	public Long USER_NO;

	@Column
	public Long GRAPH_NO;

	@Column
	public Long ORDER_SL;

	
    //#IMPORT_SECTION#

} 
