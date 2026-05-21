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
@Table(name = "GR_BUYERDEPT")
public class GrBuyerdept extends Model {

    @Id
    @Column(updatable = false)
    public Long BUYERDEPT_NO;

    @Column
    public Long BUYER_NO;

    @Column
    public String BUYERDEPT_NAME;

    @Column
    public String DEPT_HEAD;

    @Column
    public Long ACC_HOLDER_NO;

    @Column
    public String DEPT_CODE;

    @Column
    public Long ACTIVE_FLAG;

    @Column
    public Long IS_PREMIUM_BRAND;

    //#IMPORT_SECTION#
}
