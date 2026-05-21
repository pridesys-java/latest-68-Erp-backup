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
@Table(name ="GR_CUT_COMPANY_PRIV") 
public class GrCutCompanyPriv extends Model{ 

	@Id
	@Column(updatable = false)
	public Long CUT_COMPANY_PRIV_NO;

	@Column
	public Long USER_NO;

	@Column
	public Long CUT_COMPANY_NO;

	    @Transient
    public List<GrFloorPriv> GR_FLOOR_PRIV;

    //#IMPORT_SECTION#

} 
