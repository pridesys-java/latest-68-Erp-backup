package com.pridesyserp.hr.jpa.entity;

/**
 *
 * @author masum
 */
import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_SP_AWARD_SETUP")
public class HrSpecialAwardSetup extends Model {

    @Id
    @Column(updatable = false)
    public Long SP_AWARD_SETUP_NO;

    @Column
    public Date TRANS_DATE;

    @Column
    public Long PROCESS_WITH_SAL;

    @Column
    public Long PERIOD_NO;

    @Column
    public Long PAID_FLAG;

    @Column
    public Long NO_OF;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Long BONUS_ON;

    @Transient
    public String ELEMENT_NAME;

    @Transient
    public String PERIOD;

}
