package com.pridesyserp.mk.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "MK_ORG_PROJ_CAT")
public class MkOrgProjCat extends Model {

	@Id
	@Column(updatable = false)
    public Long CAT_NO;
        
    @Column
    public String CAT_ID;
       
    @Column
    public String CAT_NAME;
       
    @Column
    public Long ORDER_SL;
        
    @Column
    public Long ACTIVE_FLAG;
        
    @Column
    public String TYPE_CODE;
       


}
