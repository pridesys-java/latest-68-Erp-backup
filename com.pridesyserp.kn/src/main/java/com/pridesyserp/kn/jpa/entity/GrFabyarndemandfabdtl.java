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
@Table(name ="GR_FABYARNDEMANDFABDTL") 
public class GrFabyarndemandfabdtl extends Model{ 

	@Id
	@Column(updatable = false)
	public Long FABYARNDEMANDFABDTL_NO;

	@Column
	public Long FABYARNDEMANDITEM_NO;

	@Column
	public Long ORDERSIZEDTL_NO;

	@Column
	public Long ORDERFAB_NO;

	@Column
	public Long USEDPLACE_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long UOM_NO;

	@Column
	public String ITEM_COLOR;

	@Column
	public String GMT_SIZE;

	@Column
	public String ITEM_SIZE;

	@Column
	public Long GMT_QTY;

	@Column
	public Long REQUIRED_QTY;

	@Column
	public Long ORDER_NO;

	@Column
	public Long FABYARNDEMANDORDER_NO;

        @Column
	public Long DIA;
        
        @Column
	public Long FORMATION_TYPE;
        
        @Column
	public Long GSM;
        
        @Column
	public Long DYEING_TYPE;
        
        @Column
	public Double MARKET_RATE;
        
        @Column
	public Double UNIT_CONVERSION;
	
    //#IMPORT_SECTION#

} 
