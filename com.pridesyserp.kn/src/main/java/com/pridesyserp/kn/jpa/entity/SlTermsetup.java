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
@Table(name ="SL_TERMSETUP") 
public class SlTermsetup extends Model{ 

	@Id
	@Column(updatable = false)
	public Long TERM_NO;

	@Column
	public String TNAME;

	@Column
	public String DESCRIPTION;

	
    //#IMPORT_SECTION#

} 
