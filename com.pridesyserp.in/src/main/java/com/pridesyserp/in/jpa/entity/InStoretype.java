
package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_STORETYPE")
public class InStoretype extends Model{
    
    @Id
    @Column(updatable = false)
    public Long STRTYPE_NO;

    @Column
    public String STRTYPE_NAME;
    
}
