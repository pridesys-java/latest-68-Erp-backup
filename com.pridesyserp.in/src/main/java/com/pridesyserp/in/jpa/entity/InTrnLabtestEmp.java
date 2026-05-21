
package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author rajuanul
 */
@Entity
@Table(name = "IN_TRN_LABTEST_EMP")
public class InTrnLabtestEmp extends Model{
    
    @Id
    @Column(updatable = false)
    public Long TRN_LABTEST_EMP_NO;
            
    @Column
    public Long TRN_NO;
            
    @Column
    public Long EMP_NO;
            
    @Transient
    public String EMP_NAME_ID;
            
    @Column
    public String JOBTITLE;
            
    @Column
    public String BU_NAME;
            
    @Column
    public String TRN_LABTEST_EMP_NAME;
    
}
