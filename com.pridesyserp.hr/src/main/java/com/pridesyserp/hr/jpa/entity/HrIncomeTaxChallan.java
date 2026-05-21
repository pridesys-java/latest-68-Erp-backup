package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_INCOME_TAX_CHALLAN")
public class HrIncomeTaxChallan extends Model {

    @Id
    @Column(updatable = false)
    public Long INCOME_TAX_CHALLAN_NO;

    @Column
    public Long BANK_NO;

    @Column
    public String CHEQUE_NO;

    @Column
    public Date SALEND_DATE;

    @Column
    public Date SALSTART_DATE;

    @Column
    public Date CHEQUE_DATE;

    @Column
    public Long AMOUNT;

    //#IMPORT_SECTION#
}
