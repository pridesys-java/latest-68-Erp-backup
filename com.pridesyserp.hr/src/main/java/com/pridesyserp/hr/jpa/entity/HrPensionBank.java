package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_PENSION_BANK")
public class HrPensionBank extends Model {

    @Id
    @Column(updatable = false)
    public Long PENSION_BANK_NO;

    @Column
    public String BANK_NAME;

    @Column
    public String BANK_CODE;

    @Column
    public Long ACTIVE_STAT;

    @Column
    public String BANK_ACC_NO;

    @Transient
    public List<HrPensionBankBranch> HrPensionBankBranch;

    //#IMPORT_SECTION#
}
