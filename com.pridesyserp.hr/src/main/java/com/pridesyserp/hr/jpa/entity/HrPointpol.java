package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_POINTPOL")
public class HrPointpol extends Model {

    @Id
    @Column(updatable = false)
    public Long POINTPOL_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Double LATE_MIN_SLAVE;

    @Column
    public String LATE_CAL_MODE;

    @Column
    public Double EARLYEXIT_MIN_SLAVE;

    @Column
    public String EARLYEXIT_CAL_MODE;

    @Column
    public Double EXTRAWORK_MIN_SLAVE;

    @Column
    public String EXTRAWORK_CAL_MODE;

    @Column
    public Long ACTIVE_STAT;
    
     @Column
    public Long ABSENT_DAY_SLAVE;

     @Column
    public String ABSENT_DAY_CAL_MODE;
     
     
    @Transient
    public String ELEMENT_NAME;
    
    
    @Transient
    public String COMPANY_NAME;
}
