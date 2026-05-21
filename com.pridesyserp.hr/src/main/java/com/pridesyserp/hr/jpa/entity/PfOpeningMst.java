package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author rajuan
 */
@Entity
@Table(name = "PF_OPENING_MST")
public class PfOpeningMst extends Model {

    @Id
    @Column(updatable = false)
    public Long OPENING_MST_NO;

    @Column
    public Date TRAN_DATE;

    @Column
    public String TRAN_ID;

    @Column
    public Long PERIOD_NO;

    @Column
    public Long INTEREST_RATE;

    @Column
    public Long PRINCIPAL_ADJUST;

    @Column
    public Long INTEREST_ADJUST;
    
    @Column
    public Long LOAN_ADJUST;

    @Column
    public Long PROFIT_DISTRIBUTION;

    @Column
    public Long CLOSING_STATUS;
    
    @Transient
    public Long P_STATUS;
    
    @Transient
    public Long P_OPENING_DTL_SELECT;

    @Transient
    public List<PfOpeningDtl> PfOpeningDtl;

}
