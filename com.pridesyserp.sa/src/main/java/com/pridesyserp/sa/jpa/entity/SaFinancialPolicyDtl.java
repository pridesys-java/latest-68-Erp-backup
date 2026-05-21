
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.sa.common.DateRange;

import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author rajuan
 */
@Entity
@Table(name = "SA_FINANCIAL_POLICY_DTL")
public class SaFinancialPolicyDtl extends Model implements DateRange{

    @Id
    @Column(updatable = false)
    public Long FINANCIALDTL_NO;

    @Column
    public Long FINANCIAL_NO;

    @Column
    public Date EFECTIVE_FROM_DATE;
    
    @Column
    public Date EFECTIVE_TO_DATE;

    @Column
    public Double EFECTIVE_RATE;

	public SaFinancialPolicyDtl() {
		super();
	}
	
	public SaFinancialPolicyDtl(Date eFECTIVE_FROM_DATE, Date eFECTIVE_TO_DATE) {
		super();
		EFECTIVE_FROM_DATE = eFECTIVE_FROM_DATE;
		EFECTIVE_TO_DATE = eFECTIVE_TO_DATE;
	}
	
	public SaFinancialPolicyDtl(Long fINANCIALDTL_NO, Long fINANCIAL_NO, Date eFECTIVE_FROM_DATE, Date eFECTIVE_TO_DATE,
			Double eFECTIVE_RATE) {
		super();
		FINANCIALDTL_NO = fINANCIALDTL_NO;
		FINANCIAL_NO = fINANCIAL_NO;
		EFECTIVE_FROM_DATE = eFECTIVE_FROM_DATE;
		EFECTIVE_TO_DATE = eFECTIVE_TO_DATE;
		EFECTIVE_RATE = eFECTIVE_RATE;
	}

	@Override
	public Date getFromDate() {
		return EFECTIVE_FROM_DATE;
	}

	@Override
	public Date getToDate() {
		return EFECTIVE_TO_DATE;
	}
    
}
