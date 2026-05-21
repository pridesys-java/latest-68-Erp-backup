package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_LOANADVREQ_COM")
public class HrLoanAdvReqCom extends Model {

    @Id
    @Column(updatable = false)
    public Long LOANADVREQ_COM_NO;

    @Column
    public String LOANADVREQ_COM_ID;

    @Column
    public Date LOANADVREQ_COM_DATE;

    @Column
    public Long STATUS_NO;

    @Column
    public Long NEXT_STATUS_NO;

    @Column
    public String LOANADVREQCOM_STAT;

    @Column
    public String STATUS_NAME;

    @Column
    public Long APPROVED_BY;

    @Column
    public Date APPROVED_DATE;

    @Column
    public String HEADER;

    @Column
    public String BODY;

    @Column
    public String FOOTER;

    @Transient
    public List<HrAdvReqApprovalMember> MEMBER_LIST;

    @Transient
    public List<HrLoanadvreq> APPLICATION_LIST;

}
