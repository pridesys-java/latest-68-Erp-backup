package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_PROMTRANSREQ_ACTION")
public class HrPromtransreqAction extends Model {

    @Id
    @Column(updatable = false)
    public Long ACTION_NO;

    @Column
    public Long PROMTRANSREQ_NO;

    @Column
    public Long EMP_NO;

    @Column
    public String APRV_FLAG;

    @Column
    public Date APPROVE_DATE;

    @Column
    public String DESCR;

    @Column
    public Double STATUS_NO;

    @Column
    public String STATUS_NAME;

    @Column
    public Long APPSET_TEMPLATE_NO;

    @Column
    public Long APP_NO;

    @Column
    public Number PROMTRANSREQ_COM_NO;

}
