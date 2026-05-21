package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_PUREGPDTL")
public class InPuregpdtl extends Model {

    @Id
    @Column(updatable = false)
    public Long PEGPDTL_NO;

    @Column
    public Long PEGP_NO;

    @Column
    public Long PEGPTASK_NO;

    @Column
    public Date PLAN_ST_DATE;

    @Column
    public Date PLAN_END_DATE;

    @Column
    public Date ACT_DATE;

    @Column
    public String DESCR;

    @Transient
    public String PEGPTASK_NAME;
    


}
