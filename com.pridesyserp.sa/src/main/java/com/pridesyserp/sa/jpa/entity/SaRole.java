package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SA_ROLE")
public class SaRole extends Model {

    @Id
    @Column(updatable = false)
    public Long ROLE_NO;

    @TableId
    @Column(updatable = false)
    public String ROLE_ID;

    @Column
    public String ROLE_NAME;

    @Column
    public String DESCR;

    @Column
    public Long ACTIVE_STAT;

    @Transient
    public List<SaRoledtl> DTL_LIST;

}
