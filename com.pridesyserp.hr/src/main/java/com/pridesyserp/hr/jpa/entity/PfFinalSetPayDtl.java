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
@Table(name = "PF_FINAL_SET_PAY_DTL")
public class PfFinalSetPayDtl extends Model {

    @Id
    @Column(updatable = false)
    public Long FINAL_SET_PAY_DTL_NO;

    @Column
    public Long FINAL_SET_PAY_MST_NO;

    @Column
    public Long EMP_NO;

    @Column
    public String REMARKS;

    @Column
    public Long AMT;

    @Column
    public String FINAL_SET_PAY_DTL_ID;

    //#IMPORT_SECTION#
}
