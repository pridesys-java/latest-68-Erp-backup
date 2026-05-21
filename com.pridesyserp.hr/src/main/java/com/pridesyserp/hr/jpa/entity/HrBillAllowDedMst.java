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
 * @author Asif Ahmed on April 21, 2022
 */
@Entity
@Table(name = "HR_BILL_ALLOW_DED_MST")
public class HrBillAllowDedMst extends Model {

    @Id
    @Column(updatable = false)
    public Long BILL_ALLOW_DED_MST_NO;

    @Column
    public String TRAN_ID;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Date TRAN_DATE;

    @Column
    public Date EFFECTIVE_DATE;

    @Column
    public String MEMO_NO;
    
    @Column
    public Long BU_NO;

    @Transient
    public List<HrBillAllowDedDtl> HrBillAllowDedDtl;

}
