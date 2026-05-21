package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SA_CURRENCY")
public class SaCurrency extends Model {

    @Id
    @Column(updatable = false)
    public Long CUR_NO;

    @Column
    public String CUR_NAME;

    @TableId
    @Column(updatable = false)
    public String CUR_ID;

    @Column
    public String SYMBOL;

    @Column
    public String ISO_CODE;

    @Column
    public Long BASE_FLAG;

    @Column
    public String UNIT_NAME;

    @Column
    public Long BASE_FLAG_LC;
    
    @Transient 
    public List<SaCurrencydtl> DTL_LIST;

}
