package com.pridesyserp.ac.jpa.entity;
import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.sql.Date; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="AC_MONEYADJUST") 
public class AcMoneyadjust   extends Model{ 

    @Id
    @Column(updatable = false)
    public Long MONEYADJUST_NO;

    @TableId
    @Column(updatable = false)
    public String MONEYADJUST_ID;

    @Column
    public Date MONEYADJUST_DATE;

    @Column
    public Long MONEYSCHEDULE_NO;

    @Column
    public Long BILL_NO;

    @Column
    public Long V_NO;

    @Column
    public Double ADJUST_VALUE;

    @Column
    public String STAT;

    @Column
    public Double STATUS_NO;

    @Column
    public Double NEXT_STATUS_NO;

    @Column
    public Long APPSET_NO;

    @Column
    public Long APPROVE_BY;

    @Column
    public Date APPROVE_DATE;

    @Column
    public Long APPROVE_FLAG;

    @Column
    public Long MONEYREQ_NO;

    @Column
    public Long MONEYADJUST_MSTR_NO;

}
