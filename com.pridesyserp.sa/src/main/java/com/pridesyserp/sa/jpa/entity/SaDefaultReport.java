
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SA_DEFAULT_REPORT")
public class SaDefaultReport extends Model{
    @Id
    @Column(updatable = false)
    public Long DEFAULT_REPORT_NO;

    @Column
    public String DEFAULT_REPORT_ID;
    
    @Column
    public Long SUBMENU_NO;

    @Column
    public String DEFAULT_FORMAT;
    
    @Column
    public String REPORT_FOR_ITEM;
    
    
}
