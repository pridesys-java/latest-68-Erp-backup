package com.pridesyserp.hr.jpa.entity;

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
@Table(name = "HR_DISCIP_CLAIM_APPROVAL")
public class HrDiscipClaimApproval extends Model {

    @Id
    @Column(updatable = false)
    public Long APPROVAL_NO;

    @Column
    public Long DISCIP_CLAIM_NO;

    @Column
    public Long EMP_NO;

    @Column
    public Date APPROVE_DATE;

    @Column
    public String APRV_FLAG;

    @Column
    public String DESCR;

    @Column
    public Double STATUS_NO;

    @Column
    public String STATUS_NAME;

    @Column
    public Long APPSET_TEMPLATE_NO;

    @Column
    public Long MENDATORY_FLAG;

    @Column
    public Long APP_PROCESSTYPE_NO;
    
    @Column
    public String JOBTITLE;

    @Column
    public String BU_NAME;

    //#IMPORT_SECTION#
}
