package com.pridesyserp.gr.jpa.entity;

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
@Table(name = "GR_PROD_SMS_COMPANY")
public class GrProdSmsCompany extends Model {

    @Id
    @Column(updatable = false)
    public Long PROD_SMS_COMPANY_NO;

    @Column
    public Long PROD_COMPANY_NO;

    @Column
    public Long WASH_COMPANY_NO;

    @Column
    public Long SMS_TIME;

    @Column
    public Long ACTIVE_FLAG;

    //#IMPORT_SECTION#
}
