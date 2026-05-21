/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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

/**
 *
 * @author Md. Muhaiminul Islam
 */
@Entity
@Table(name ="KN_DEMAND_QAINFO_TEMP")
public class KnDemandQainfoTemp extends Model{
    
        @Id
	@Column(updatable = false)
	public Long QAINFO_TEMP_NO;

	@Column
	public String TEMP_NAME;
        
        @Transient
        public List<KnDemandQainfoTempDtl> KnDemandQainfoTempDtl;
    
}
