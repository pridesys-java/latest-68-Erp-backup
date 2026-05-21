package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_PENSION_BANK_BRANCH")
public class HrPensionBankBranch extends Model {

    @Id
    @Column(updatable = false)
    public Long PENSION_BANK_BRANCH_NO;

    @Column
    public Long PENSION_BANK_NO;

    @Column
    public String BRANCH_NAME;

    @Column
    public String BRANCH_CODE;

    @Column
    public String DISTRICT;

    @Column
    public String ROUTING_NO;

    @Column
    public Long ACTIVE_STAT;

    //#IMPORT_SECTION#
}
