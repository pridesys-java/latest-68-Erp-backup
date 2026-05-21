package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_IND_CONDITION")
public class SlIndCondition extends Model {

	@Id
	@Column(updatable = false)
    public Long IND_OCONDITION_NO;
        
    @Column
    public Long CONDITION_NO;
        
    @Column
    public String DESCRIPTION;
       
    @Column
    public String CONDITION_ID;
       

}
