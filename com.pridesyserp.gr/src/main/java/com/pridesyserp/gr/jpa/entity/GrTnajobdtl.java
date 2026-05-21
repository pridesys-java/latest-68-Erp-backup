package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_TNAJOBDTL")
public class GrTnajobdtl extends Model {

    @Id
    @Column(updatable = false)
    public Long TNAJOBDTL_NO;

    @Column
    public Long TNAJOB_NO;

    @Column
    public Long TNAACTIVITY_NO;

    @Column
    public Long ORDER_SL;

    @Column
    public Long DEPENDENT_TNAACTIVITY_NO;

    @Column
    public Long LEADING_DAY;

    @Column
    public Date ACTUAL_DATE;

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
    public Date TARGET_DATE;

    @Column
    public Long LIABLE_USERGROUP_NO;

    @Column
    public Date INITIAL_PLAN_DATE;

    @Column
    public Date PROPOSED_PLAN_DATE;

    @Transient
    public List<GrTnaitemdtl> GR_TNAITEMDTL;

    //#IMPORT_SECTION#
}
