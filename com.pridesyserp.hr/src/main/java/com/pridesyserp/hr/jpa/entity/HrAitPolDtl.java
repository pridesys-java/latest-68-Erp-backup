package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author rajuan
 */
@Entity
@Table(name = "HR_AIT_POL_DTL")
public class HrAitPolDtl extends Model {

    @Id
    @Column(updatable = false)
    public Long AIT_POL_DTL_NO;

    @Column
    public String AIT_POL_DTL_ID;

    @Column
    public Long AIT_POL_NO;

    @Column
    public Long RANGE_FROM;

    @Column
    public Long RANGE_TO;

    @Column
    public Long FIXED_AMT;

    @Column
    public Long PCT;

    @Column
    public String PCTON;
}
