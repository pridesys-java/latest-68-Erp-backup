package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;

import javax.persistence.*;
import java.sql.Date;
import java.util.List;

@Entity
@Table(name = "PR_SAMPLEDYING")
public class PrSampleDying extends Model {

    @Id
    @Column(updatable = false)
    public Long SAMPLEDYING_NO;

    @Column
    public String SAMPLEDYING_ID;

    @Column
    public Long SAMPLE_REQ_NO;

    @Column
    public Date DYING_DATE;

    @Column
    public String FABRIC_TYPE;

    @Column
    public Long FAB_ANALYSIS_NO;

    @Column
    public String DYING_TYPE;

    @Column
    public String WARP_SHRIK_PCT;

    @Column
    public String WEFT_SHRINK_PCT;

    @Column
    public String WEAVE;

    @Column
    public Long GRAYSAMPLE_PROD_NO;

    @Column
    public Long FINISH_EPI;

    @Column
    public Long PPI;

    @Column
    public Long WEIGHT_BW;

    @Column
    public Long WEIGHT_AW;

    @Column
    public Long CUSTOMER_NO;

    @Column
    public String FINISH_CONST;

    @Column
    public Long FINISH_WIDTH;

    @Column
    public String PRINT_TYPE;

    @Column
    public String SCREEN;

    @Column
    public Long PRCESS_COMPANY_NO;

    @Column
    public Double STATUS_NO;

    @Column
    public Double NEXT_STATUS_NO;

    @Column
    public Long APPROVE_FLAG;

    @Column
    public String APPROVE_STATUS;

    @Transient
    public List<PrSampleDyingMachine> PR_SAMPLEDYING_MACHINE;

    @Transient
    public List<PrSampleDyingReceipe> PR_SAMPLEDYING_RECEIPE;

    @Transient
    public List<PrSampleDyingTestreport> PR_SAMPLEDYING_TESTREPORT;
    
    @Transient
    public List<PrSampledyingSpecialFinish> PR_SAMPLEDYING_SPECIAL_FINISH;

    @Transient
    public List<PrSampledyingProcess> PR_SAMPLEDYING_PROCESS;
}

