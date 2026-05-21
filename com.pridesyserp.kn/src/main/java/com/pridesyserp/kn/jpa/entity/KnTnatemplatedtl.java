package com.pridesyserp.kn.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_TNATEMPLATEDTL")
public class KnTnatemplatedtl extends Model {

    @Id
    @Column(updatable = false)
    public Long TNATEMPLATEDTL_NO;

    @Column
    public Long TNATEMPLATE_NO;

    @Column
    public Long TNAACTIVITY_NO;

    @Column
    public Long LEADING_DAY;

    @Column
    public Long DEPENDENT_TNAACTIVITY_NO;

    @Column
    public Long TTL_DAY;

    @Column
    public Long ORDER_SL;

    @Column
    public String DESCR;

    @Column
    public Long DEPENDENT_ON_SL;

    @Column
    public Long SET_NOTIFICATION;

    @Column
    public Long SEND_SMS;

    @Column
    public Long SEND_MAIL;

    @Column
    public Long SEND_MESSEGE_BOX;

    @Column
    public Long SEND_TO_MERCHAN;

    @Column
    public Long SEND_OPT;

}
