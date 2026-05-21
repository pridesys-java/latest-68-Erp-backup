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
@Table(name = "HR_LOANADVREQ_DOCVER_MEM")
public class HrLoanAdvReqDocVerMem extends Model {

    @Id
    @Column(updatable = false)
    public Long LOANADVREQ_DOCVER_MEM_NO;

    @Column
    public Long LOANADVREQ_NO;

    @Column
    public Long EMP_TYPE;

    @Column
    public Long EMP_NO;

    @Column
    public Long MEMBER_TYPE;

    @Column
    public Date MSG_DATE;

    @Column
    public Long MSG_TO;

    @Column
    public String MSG_TYPE;

    @Column
    public String MSG_SUBJECT;

    @Column
    public String MSG_BODY;

    @Column
    public Long WRITTEN_BY;

    @Column
    public Long MESSAGE_SEND;

    @Column
    public String EMP_NAME;

    @Column
    public String JOBTITLE;

    @Column
    public String BU_NAME;

    @Column
    public Long DOC_VERIFY;

    @Column
    public Long DOCVERIFIER_NO;

    @Column
    public Date DOC_VERIFY_DATE;

    @Column
    public Long APPSET_TEMPLATE_NO;

}
