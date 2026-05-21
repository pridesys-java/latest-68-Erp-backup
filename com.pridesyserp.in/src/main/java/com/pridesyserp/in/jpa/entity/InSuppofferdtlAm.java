package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_SUPPOFFERDTL_AM")
public class InSuppofferdtlAm extends Model {

	@Id
	@Column(updatable = false)
    public Long SUPPOFFER_AMDTL_NO;
        
    @Column
    public Long SUPPOFFER_AM_NO;
        
    @Column
    public Long SUPPOFFERDTL_NO;
        
    @Column
    public Long SUPPOFFER_NO;
        
    @Column
    public Long ITEM_NO;
        
    @Column
    public Long QTY;
        
    @Column
    public Long PRICE;
        
    @Column
    public Long UOM_NO;
        
    @Column
    public String DESCRIPTION;
       
    @Column
    public String SUPPOFFER_HS_CODE;
       
    @Column
    public String COL1;
       
    @Column
    public String COL2;
       
    @Column
    public String COL3;
       
    @Column
    public String COL4;
       
    @Column
    public String COL5;
       
    @Column
    public String COL6;
       
    @Column
    public String COL7;
       
    @Column
    public String COL8;
       
    @Column
    public String COL9;
       
    @Column
    public String COL10;
       
    @Column
    public String ITEM_COLOR;
       
    @Column
    public String MODEL_INFO;
       
    @Column
    public Long BRAND_NO;
        
    @Column
    public Long ORIGIN_NO;
        
    @Column
    public Long WODTL_NO;
        
    @Column
    public Long PACK_UOM_NO;
        
    @Column
    public Long PREQDTL_NO;
        
    @Column
    public Long UNIT_RATE;
        
    @Column
    public Long ITEM_DISCOUNT;
        
    @Column
    public Long UNIT_CONVERSION;
        
    @Column
    public Long PACK_QTY;
        
    @Column
    public Long ACT_UNIT_PRICE;
        
    @Column
    public String HS_CODE;
       
    @Column
    public Long CSDTL_NO;
        

}
