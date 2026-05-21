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
@Table(name ="KN_DEMANDITEM") 
public class KnDemanditem extends Model{ 

	@Id
	@Column(updatable = false)
	public Long DEMANDITEM_NO;

	@Column
	public Long DEMAND_NO;

	@Column
	public Long ORDERFAB_NO;

	@Column
	public Double WASTAGE_PCT;

	@Column
	public Double UNIT_CONSUM;

} 
