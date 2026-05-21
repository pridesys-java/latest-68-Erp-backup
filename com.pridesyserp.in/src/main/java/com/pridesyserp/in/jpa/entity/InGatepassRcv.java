package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_GATEPASS_RCV")
public class InGatepassRcv extends Model {

	@Id
	@Column(updatable = false)
    public Long GATEPASS_RCV_NO;
        
    @Column
    public String GATEPASS_RCV_ID;
       
    @Column
    public Date GATEPASS_RCV_DATE;
        
    @Column
    public Long GENGATEPASS_NO;
        
    @Column
    public String REMARKS;
       
    @Column
    public String LICENSE_NO;
       
    @Transient
	public List<InGatepassRcvdtl> IN_GATEPASS_RCVDTL;

}
