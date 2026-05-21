
package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.anotation.TableId;
import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author rajuan
 */
@Entity
@Table(name = "HR_APPINFO_COM")
public class HrAppInfoCom extends Model{
    
    @Id
    @Column(updatable=false)
    public Long APPINFO_COM_NO;
    
    @TableId
    @Column
    public String APPINFO_COM_ID;
    
    @Column
    public Date APPINFO_COM_DATE;
    
    @Column
    public Long JOBNOTICEDTL_NO;

}
