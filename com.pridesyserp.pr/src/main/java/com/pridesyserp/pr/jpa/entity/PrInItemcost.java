package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_ITEMCOST")
public class PrInItemcost extends Model {

	@Id
	@Column(updatable = false)
    public Long ITEMCOST_NO;
        
    @Column
    public Long ITEM_NO;
        
    @Column
    public String ITEMCOST_DESCR;
       
    @Column
    public Long PURCONTRACT_NO;
        
    @Column
    public Long TRN_NO;
        
    @Column
    public Long WO_NO;
        
    @Column
    public Long BOM_NO;
        
    @Column
    public Long MACHINEFG_NO;
        
    @Column
    public Long RATE;
        
    @Column
    public Long COSTCATEGORY_NO;
        
    @Column
    public Long CURRENCY_NO;
        
    @Column
    public Long EXCHANGE_RATE;
        
    @Column
    public Long BILL_NO;
        


}
