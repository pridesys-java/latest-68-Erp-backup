package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_PROMTRANSREQ_ORDER_LCC")
public class HrPromtransreqOrderLcc extends Model {

    @Id
    @Column(updatable = false)
    public Long CC_NO;

    @Column
    public Long PROMTRANSREQ_ORDER_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long BU_NO;

    @Column
    public Long EMP_NO;

}
