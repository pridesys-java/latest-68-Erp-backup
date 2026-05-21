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
@Table(name = "HR_NOC_ORDER")
public class HrNocOrder extends Model {

    @Id
    @Column(updatable = false)
    public Long NOC_ORDER_NO;

    @TableId
    @Column(updatable = false)
    public String NOC_ORDER_ID;

    @Column
    public Long NOC_NO;

    @Column
    public Date NOC_ORDER_DATE;

    @Column
    public String NOC_ORDER_FILE_NO;

    @Column
    public Long EMP_NO;

    @Column
    public String NOC_ORDER_STAT;

    @Column
    public Long APPROVED_BY;

    @Column
    public Date APPROVED_DATE;
    
    @Transient 
    public List<HrNocOrderLcc> DTL_LIST;

}
