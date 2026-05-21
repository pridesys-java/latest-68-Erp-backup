package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_SP_AWARD")
public class HrSpAward extends Model {

    @Id
    @Column(updatable = false)
    public Long SP_AWARD_NO;

    @Column
    public Long PERIOD_NO;

    @Column
    public Long SP_AWARD_SETUP_NO;

    @Column
    public Long EMP_NO;

    @Column
    public Long AWARD_AMT;

    @Column
    public Long DED_AMT;

    @Transient
    public Long AWARD_AMT_CHANGE;

}
