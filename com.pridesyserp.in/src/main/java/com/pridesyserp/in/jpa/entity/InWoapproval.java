package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_WOAPPROVAL")
public class InWoapproval extends Model {

    @Id
    @Column(updatable = false)
    public Long APPROVAL_NO;

    @Column
    public Long EMP_NO;

    @Column
    public String APRV_FLAG;

    @Column
    public String DESCR;

    @Column
    public Long WO_NO;

    @Column
    public Date APPROVE_DATE;

    @Column
    public Long APP_NO;

    @Column
    public Long LEVEL_SEQ;

    @Column
    public Double STATUS_NO;

    @Column
    public String STATUS_NAME;

    @Transient
    public String APP_BY_NAME;
    @Transient
    public String STATUS;

}
