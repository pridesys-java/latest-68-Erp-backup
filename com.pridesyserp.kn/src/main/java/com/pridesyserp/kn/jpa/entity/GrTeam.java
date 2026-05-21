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
@Table(name ="GR_TEAM") 
public class GrTeam extends Model{ 

	@Id
	@Column(updatable = false)
	public Long TEAM_NO;

	@Column
	public String TEAM_ID;

	@Column
	public String TEAM_NAME;

	@Column
	public Long ACC_HOLDER_NO;

	
    //#IMPORT_SECTION#

} 
