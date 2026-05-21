package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.anotation.TableId;
import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_BILL_ALLOW_DED_POL")
public class HrBillAllowDedPol extends Model {

    @Id
    @Column(updatable = false)
    public Long BILL_ALLOW_DED_POL_NO;

    @TableId
    @Column(updatable = false)
    public String BILL_ALLOW_DED_POL_ID;

    @Column
    public Long ELEMENT_POL_DTL_NO;

    @Column
    public String CALC_ON;

    @Column
    public Long FIXED_AMT;

    @Column
    public Long PCT;

    @Column
    public String PCTON;

    @Column
    public String RATE_TYPE;

    @Column
    public Long RATE_FORMULA;

    @Column
    public Long STAMP_AMT;
    
    @Column
    public String MAX_AMT_BY;

    @Column
    public Long MAX_AMT;

}
