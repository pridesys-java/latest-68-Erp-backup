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
@Table(name = "HR_ATTN_EXCEPTION_MST")
public class HrAttnExceptionMst extends Model {

    @Id
    @Column(updatable = false)
    public Long ATTN_EXCEPTION_MST_NO;

    @Column
    public Long TRAN_NO;

    @Column
    public String TRAN_ID;

    @Column
    public Date TRAN_DATE;

    @Column
    public Date EFFECTIVE_DATE;

    @Transient
    public List<HrAttnException> DTL_LIST;
    
     @Transient
    public String BU_NAME;
       @Transient
    public String JOBTYPE;

}
