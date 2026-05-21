package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_BANK")
public class SlBank extends Model {

    @Id
    @Column(updatable = false)
    public Long BANK_NO;

    @Column
    public String BRANCH_NAME;

    @Column
    public String BRANCH_ADDR;

    @Column
    public String PHONE1;

    @Column
    public String PHONE2;

    @Column
    public String PHONE3;

    @Column
    public String PHONE4;

    @Column
    public Long DIST_STATE;

    @Column
    public String FAX;

    @Column
    public String EMAIL;

    @Column
    public String WEB;

    @Column
    public String DESCR;

    @Column
    public String ALIAS;

    @Column
    public String SWIFT_CODE;

    @Column
    public String TELEX;

    @Column
    public Long SUBBANK_OF;

    @Column
    public Long CUSTOMER_NO;

    @Transient
    public List<SlBankdtl> DTL_LIST;

}
