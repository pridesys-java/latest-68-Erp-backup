
package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author rajuan
 */
@Entity
@Table(name = "IN_BRAND")
public class InBrand extends Model{
    
    @Id
    @Column(updatable = false)
    public Long BRAND_NO;

    @Column
    public String BRAND_NAME;

    @Column
    public String BRAND_CODE;

    @Column
    public String BRAND_ALIAS;

    @Column
    public Long ACTIVE_FLAG;

    @Column
    public Long OLD_BRAND_NO;
    
    
    
}
