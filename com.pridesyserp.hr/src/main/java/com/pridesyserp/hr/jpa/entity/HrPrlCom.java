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
@Table(name = "HR_PRL_COM")
public class HrPrlCom extends Model {

    @Id
    @Column(updatable = false)
    public Long PRL_COM_NO;

    @Column
    public String PRL_COM_ID;

    @Column
    public Date PRL_COM_DATE;

    @Column
    public Long STATUS_NO;

    @Column
    public Long NEXT_STATUS_NO;

    @Column
    public String PRL_STAT;

    @Column
    public String STATUS_NAME;

    @Column
    public Long APPROVED_BY;

    @Column
    public Date APPROVED_DATE;

    @Transient 
    public List<HrPrlComMember> DTL_LIST;
}
