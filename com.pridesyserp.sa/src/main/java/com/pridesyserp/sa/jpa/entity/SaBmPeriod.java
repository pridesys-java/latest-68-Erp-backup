
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "BM_PERIOD")
public class SaBmPeriod extends Model{

    @Id
    @Column(updatable = false)
    public Long PERIOD_NO;
    
    @Column
    public Date START_PERIOD_DATE;

    @Column
    public Date END_PERIOD_DATE;

    @Column
    public Long LEAVE_CLOSE_FLAG;
    
    @Transient
    public List<SaBmCalendar> BmCalendar;

}
