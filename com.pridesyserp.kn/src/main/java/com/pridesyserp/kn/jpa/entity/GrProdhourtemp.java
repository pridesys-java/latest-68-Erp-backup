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
@Table(name ="GR_PRODHOURTEMP") 
public class GrProdhourtemp extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PRODHOURTEMP_NO;

	@Column
	public String HOURTEMP_NAME;

	@Column
	public Long SL_NO;

	@Column
	public Long ACTIVE_STATUS;

	    @Transient
    public List<GrProdhourtempdtl> GR_PRODHOURTEMPDTL;

    //#IMPORT_SECTION#

} 
