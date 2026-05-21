package com.pridesyserp.sa.jpa.entity;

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
@Table(name = "SA_THANA")
public class SaThana extends Model {

    @Id
    @Column(updatable = false)
    public Long THANA_NO;

    @TableId
    @Column(updatable = false)
    public String THANA_ID;

    @Column
    public String THANA_NAME;

    @Column
    public String NLS_THANA_NAME;

    @Column
    public String REMARKS;

    @Column
    public Long DISTRICT_NO;

    @Column
    public Long SL_NO;

    @Transient
    public List<SaPostOffice> DTL_PO_LIST;

    
    
    @Transient
    public List<SaUnion> DTL_UNION_LIST;

//@Transient
// public List<SaVillage> DTL_VILLAGE_LIST;
//
//
}
