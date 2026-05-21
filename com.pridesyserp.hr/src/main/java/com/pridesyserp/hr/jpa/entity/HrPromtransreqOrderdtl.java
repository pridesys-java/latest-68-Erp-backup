package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_PROMTRANSREQ_ORDERDTL")
public class HrPromtransreqOrderdtl extends Model {

    @Id
    @Column(updatable = false)
    public Long PROMTRANSREQ_ORDERDTL_NO;

    @Column
    public Long PROMTRANSREQ_ORDER_NO;

    @Column
    public Long PROMTRANSREQ_NO;

}
