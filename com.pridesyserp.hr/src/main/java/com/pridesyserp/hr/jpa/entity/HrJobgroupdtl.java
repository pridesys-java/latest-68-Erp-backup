package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_JOBGROUPDTL")
public class HrJobgroupdtl extends Model {

    @Id
    @Column(updatable = false)
    public Long GROUPDTL_NO;

    @Column
    public Long EMP_NO;

    @Column
    public Long JOBGROUP_NO;

    @Column
    public Long POS_SLNO;

    @Column
    public String DESCR;

    @Transient
    public String EMP_NAME;

    @Transient
    public String JOBTITLE;

    @Transient
    public String EMP_ID;

    @Transient
    public String DEFAULT_SHIFT;
    
    @Transient
    public String BU_NAME;

}
