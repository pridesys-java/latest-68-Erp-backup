package com.pridesyserp.kn.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_TNAUSERGROUP")
public class KnTnausergroup extends Model {

    @Id
    @Column(updatable = false)
    public Long TNAUSERGROUP_NO;

    @TableId
    @Column(updatable = false)
    public String TNAUSERGROUP_ID;

    @Column
    public String TNAUSERGROUP_NAME;

    @Column
    public Long GROUP_TYPE;

    @Transient
    public List<GrTnausergroupdtl> GR_TNAUSERGROUPDTL;
    
    //#IMPORT_SECTION#






}
