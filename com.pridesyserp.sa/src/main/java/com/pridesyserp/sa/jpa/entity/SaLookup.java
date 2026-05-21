
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SA_LOOKUP")
public class SaLookup extends Model {
    
    @Id
    @Column(updatable = false)
    public Long LOOKUP_NO;

    @Column(updatable = false)
    public String LOOKUP_NAME; 
    
    @Column(updatable = false)
    public String DESCR;

    @Column(updatable = false)
    public Long CAN_CHANGE;

    @Transient
     public List<SaLookupdtl> SaLookupdtl;
   
    
}
