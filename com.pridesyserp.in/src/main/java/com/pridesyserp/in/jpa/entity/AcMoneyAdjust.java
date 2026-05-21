package com.pridesyserp.in.jpa.entity;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import com.pridesyserp.core.model.Model;

@Entity
@Table(name = "AC_MONEYADJUST")
public class AcMoneyAdjust extends Model{
	@Id
    @Column(updatable = false)
    public Long MONEYADJUST_NO;
        
    @Column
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
    public Long ADJUST_VALUE;

    @Column
    public String STAT;

    @Column
    public Long STATUS_NO;

    @Column
    public Long NEXT_STATUS_NO;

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
