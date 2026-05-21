package com.pridesyserp.rnd.jpa.model;

import com.pridesyserp.core.anotation.TableId;
import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "JUBA_TEST_ITEM" )
public class JubaTestItem extends Model {

    @Id
    @Column(updatable = false)
    public Long TEST_NO;

    @TableId
    @Column
    public String TEST_ID;

    @Column
    public String TEST_NAME;
    
    
    @Transient
    public String TEST_META;
    
    @Transient
    public List<JubaTestItemDtl>    DTL_LIST;

}
