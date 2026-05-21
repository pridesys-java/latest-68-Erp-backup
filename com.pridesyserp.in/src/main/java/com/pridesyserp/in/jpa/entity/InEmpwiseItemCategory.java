package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="IN_EMPWISE_CATEGORY") 
public class InEmpwiseItemCategory extends Model{ 

	@Id
	@Column(updatable = false)
    public Long EMPWISECAT_NO;
        
    @Column
    public Long EMP_NO;
        
    @Column
    public Long CATEGORY_NO;
        
    @Column
    public Long STATUS;
        
    @Column
    public Long BU_NO;
        

} 
