package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Clob;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_DISCIP_CLAIM_ORDER")
public class HrDiscipClaimOrder extends Model {

    @Id
    @Column(updatable = false)
    public Long DISCIP_CLAIM_ORDER_NO;

    @Column
    public String DISCIP_CLAIM_ORDER_ID;

    @Column
    public Long DISCIP_CLAIM_NO;

    @Column
    public Date DISCIP_CLAIM_ORDER_DATE;

    @Column
    public String DISCIP_CLAIM_ORDER_FILE_NO;

    @Column
    public Long EMP_NO;

    @Column
    public String DISCIP_CLAIM_ORDER_STAT;

    @Column
    public Long APPROVED_BY;

    @Column
    public Date APPROVED_DATE;

    @Column
    public Long CURRENT_BU_NO;

    @Column
    public Long CURRENT_JOBTITLE_NO;

    @Column
    public Date EFFECT_DATE;
    
    @Column
    public Clob DESCR;

    @Column
    public Clob HEADER;

    @Column
    public Clob BODY;

    @Column
    public Clob FOOTER;

    //#IMPORT_SECTION#
}
