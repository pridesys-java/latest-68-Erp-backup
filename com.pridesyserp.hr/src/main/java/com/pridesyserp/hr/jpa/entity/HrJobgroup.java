package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_JOBGROUP")
public class HrJobgroup extends Model {

    @Id
    @Column(updatable = false)
    public Long JOBGROUP_NO;

    @Column
    public String JOBGROUP_NAME;

    @Column
    public String DSCR;

    @Column
    public Long ACTIVE;

    @Transient
    public List<HrJobgroupdtl> DTL_LIST;

}
