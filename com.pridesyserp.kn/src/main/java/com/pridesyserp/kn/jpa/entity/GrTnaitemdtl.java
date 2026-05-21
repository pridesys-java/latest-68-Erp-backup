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
@Table(name = "GR_TNAITEMDTL")
public class GrTnaitemdtl extends Model {

    @Id
    @Column(updatable = false)
    public Long TNAITEMDTL_NO;

    @Column
    public Long TNAJOBDTL_NO;

    @Column
    public Long ITEM_NO;

    @Column
    public String ITEM_DESC;

    @Column
    public Long ORDERACC_NO;

    @Column
    public Long ORDERFAB_NO;

    @Column
    public Date ACTUAL_DATE;

    
    
    //#IMPORT_SECTION#


}
