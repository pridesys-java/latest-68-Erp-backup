package com.pridesyserp.fa.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_ITEM_CATEGORY")
public class FaInItemCategory extends Model {

    @Id
    @Column(updatable = false)
    public Long CATEGORY_NO;

    @Column
    public String CATEGORY_ID;

    @Column
    public String CATEGORY_NAME;

    @Column
    public Long SUBCATEGORY_OF;

    @Column
    public Long RATE_POLICY;

    @Column
    public Long MASTER_ITEM_NO;

    @Column
    public Long ACTIVE_STAT;

    @Column
    public Long COST_REQUIRED_IN_PI;
    
    @Column
    public Long ALLOCATE_EMP_FLAG;

    @Column
    public Long MATCHING_PCT;

    @Column
    public String CATEGORY_ALIAS;

    @Column
    public String SHORT_NAME;

    @Column
    public Long VAT_ITEM_CATEGORY_NO;

    @Column
    public Long DEPRECIATION_ACC_NO;

    @Column
    public String DEP_PERIOD;

    @Column
    public String DEP_METHOD;

    @Column
    public Long FA;

    @Column
    public Long OLD_CATEGORY_NO;

    @Column
    public Long EXPECTED_LIFE;
    
    @Column
    public Long CATEGORY_ACC_NO;

    @Column
    public Long DEP_RATE;
    
    @Column
    public Long ALLOCATEDT_WISE_DEPRE_FLAG;
            
    @Column
    public Long SALVAGE_VAL_PCT;

    @Transient
    public String CATEGORY_ACCOUNT_NAME;

    @Transient
    public String CATEGORY_GROUP_NAME;
    
}
