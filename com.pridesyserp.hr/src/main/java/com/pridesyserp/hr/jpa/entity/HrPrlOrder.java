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
@Table(name = "HR_PRL_ORDER")
public class HrPrlOrder extends Model {

    @Id
    @Column(updatable = false)
    public Long PRL_ORDER_NO;

    @TableId
    @Column(updatable = false)
    public String PRL_ORDER_ID;

    @Column
    public Date PRL_DATE;

    @Column
    public String PRL_FILE_NO;

    @Column
    public Long EMP_NO;

    @Column
    public String DESCR;

    @Column
    public String PRL_ORDER_STAT;

    @Column
    public Double STATUS_NO;

    @Column
    public Double NEXT_STATUS_NO;

    @Column
    public Long APPROVED_BY;

    @Column
    public Date APPROVED_DATE;

    @Column
    public Long APPROVED_BY_EMP_NO;

    @Column
    public Date APPROVED_BY_EMP_NO_DATE;

    @Column
    public String PRL_TYPE;

    @Column
    public String STATUS_NAME;

    @Column
    public Long SEND_APPROVAL;
    
    @Transient 
    public List<HrPrlOrderdtl> DTL_LIST;

}
