package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "AC_MONEYPAY")
public class AcMoneypay extends Model {

    @Id
    @Column(updatable = false)
    public Long MONEYPAY_NO;

    @TableId
    @Column(updatable = false)
    public String MONEYPAY_ID;

    @Column
    public Date PAY_DATE;

    @Column
    public String DESCR;

    @Column
    public Long V_NO;

    @Column
    public Date GL_POSTDATE;

    @Column
    public Long PAY_VTYPE_NO;

    @Column
    public String PAYMENT_FORM;

}
