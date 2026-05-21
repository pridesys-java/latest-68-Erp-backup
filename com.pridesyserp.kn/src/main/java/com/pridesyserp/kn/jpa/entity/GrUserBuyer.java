package com.pridesyserp.kn.jpa.entity;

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
@Table(name = "GR_USER_BUYER")
public class GrUserBuyer extends Model {

    @Id
    @Column(updatable = false)
    public Long USER_BUYER_NO;

    @Column
    public Long USER_NO;

    @Column
    public Long BUYER_NO;

    @Column
    public String REMARKS;

    @Column
    public Long BUYER_DEPT_ID;

    @Transient
    public List<GrUserBuyerDept> GR_USER_BUYER_DEPT;

    
    
    //#IMPORT_SECTION#


}
