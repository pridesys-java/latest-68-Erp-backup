package com.pridesyserp.ap.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Transient;

/**
 *
 * @author rajuan
 */
@Entity
public class Child_2 extends Model {

    @Id
    @Column(updatable = false)
    public Long Master_NO;

    @Column
    public String Master_NAME;
    
        
    @Transient
    public List<Child_21> child_21;
        
    @Transient
    public List<Child_22> child_22;

}
