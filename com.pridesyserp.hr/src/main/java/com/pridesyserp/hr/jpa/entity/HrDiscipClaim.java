package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Clob;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_DISCIP_CLAIM")
public class HrDiscipClaim extends Model {

    @Id
    @Column(updatable = false)
    public Long DISCIP_CLAIM_NO;

    @Column
    public String DISCIP_CLAIM_ID;

    @Column
    public String DISCIP_CLAIM_FILE_NO;

    @Column
    public Date DISCIP_CLAIM_DATE;

    @Column
    public Long EMP_NO;

    @Column
    public Long VARIFICATION_EMP_NO;

    @Column
    public Long VARIFICATION_EMP_CHECK;

    @Column
    public Date VARIFICATION_EMP_CHECK_DATE;

    @Column
    public Long VARIFICATION_CHECKED_EMP_NO;

    @Column
    public String DISCIP_CLAIM_STAT;

    @Column
    public Double STATUS_NO;

    @Column
    public Double NEXT_STATUS_NO;

    @Column
    public String STATUS_NAME;

    @Column
    public Long CLOSED_BY;

    @Column
    public Date CLOSED_DATE;

    @Column
    public Long VARIFICATION_REJECT;

    @Column
    public Long CURRENT_BU_NO;

    @Column
    public Long CURRENT_JOBTITLE_NO;
    
    @Column
    public Clob COMPLAINT;

    //#IMPORT_SECTION#
}
