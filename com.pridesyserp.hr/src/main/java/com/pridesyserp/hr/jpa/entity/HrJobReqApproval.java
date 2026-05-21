package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_REQ_APPROVAL")
public class HrJobReqApproval extends Model {

    @Id
    @Column(updatable = false)
    public Long APPROVAL_NO;

    @Column
    public Long REQ_NO;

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
    public Long HRREQ_COM_NO;

//    @Column
//    public Long APP_PROCESSTYPE_NO;

    @Column
    public String NLS_DESCR;

    @Column
    public String BU_NAME;

    @Column
    public String JOBTITLE;

    //#IMPORT_SECTION#
}
