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
@Table(name = "GR_TNATEMPLATE")
public class KnTnatemplate extends Model {

    @Id
    @Column(updatable = false)
    public Long TNATEMPLATE_NO;

    @TableId
    @Column(updatable = false)
    public String TNATEMPLATE_ID;

    @Column
    public String TEMPLATE_NAME;

    @Column
    public Long TEMPLATE_DURATION;

    @Column
    public String DESCR;

    @Column
    public String CALCULATION_TYPE;

    @Column
    public Long BUYER_NO;
    
    @Transient
    public List<KnTnatemplatedtl> GR_TNATEMPLATEDTL;

}
