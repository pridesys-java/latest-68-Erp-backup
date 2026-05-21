
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="BM_CALENDAR") 

public class SaBmCalendar extends Model{
    
    @Id
    @Column(updatable = false)
    public Long CAL_NO;
    
    @Column
    public Date CAL_DT;

    @Column
    public Date AFFECTED_DATE;

    @Column
    public Long PERIOD_NO;
    
    @Column
    public String YYYYMM;

    @Column
    public String DD_STATUS;

    @Column
    public String CLOSURE_REASON;
    
    @Column
    public String WEEK_STRARTDAY_FLAG;

    @Column
    public String EVENT;

    @Column
    public String DD_STATUS_ALTERNET;
    
}
