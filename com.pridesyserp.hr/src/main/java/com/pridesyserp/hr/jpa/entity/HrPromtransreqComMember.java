package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_PROMTRANSREQ_COM_MEMBER")
public class HrPromtransreqComMember extends Model {

    @Id
    @Column(updatable = false)
    public Long PROMTRANSREQ_COMMITE_MEMBER_NO;

    @Column
    public Long PROMTRANSREQ_COM_NO;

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


    //#IMPORT_SECTION#

}
