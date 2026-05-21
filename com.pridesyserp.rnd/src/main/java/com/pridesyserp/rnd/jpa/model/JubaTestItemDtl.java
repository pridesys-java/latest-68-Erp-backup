package com.pridesyserp.rnd.jpa.model;
import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name ="JUBA_TEST_ITEM_DTL") 
public class JubaTestItemDtl   extends  Model{ 

@Id
@Column(updatable = false)
public Long TEST_DTL_NO;


@Column(updatable = false)
public Long TEST_NO;

@Column
public String TEST_DTL_NAME;

@Transient
public String TEST_META;
    

} 
