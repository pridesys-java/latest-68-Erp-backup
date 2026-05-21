package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_ATTN_EXCEPTION")
public class HrAttnException extends Model {

    @Id
    @Column(updatable = false)
    public Long ATTN_EXCEPTION_NO;

    @Column
    public Long EMP_NO;

    @Column
    public Date EXCEPTION_DATE;

    @Column
    public Long ATTN_EXCEPTION_MST_NO;

    @Column
    public String REMARKS;

    @Transient
    public String BU_NAME;

    @Transient
    public String JOBTITLE;

    @Transient
    public String EMP_NAME;

    @Transient
    public String EMP_ID;

}
