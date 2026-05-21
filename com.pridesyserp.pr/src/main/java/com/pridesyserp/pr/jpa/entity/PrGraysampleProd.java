package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;

import javax.persistence.*;
import java.sql.Date;
import java.util.List;

@Entity
@Table(name = "PR_GRAYSAMPLE_PROD")
public class PrGraysampleProd extends Model {

    @Id
    @Column(updatable = false)
    public Long GRAYSAMPLE_PROD_NO;

    @Column
    public String GRAYSAMPLE_PROD_ID;

    @Column
    public Long SAMPLE_REQ_NO;

    @Column
    public String STATUS;

    @Column
    public String REF_FABRIC_CODE;

    @Column
    public Long FAB_ANALYSIS_NO;

    @Column
    public Date RECEIVED_DATE;

    @Column
    public String WEAVE_TYPE;

    @Column
    public String FINISH_CONSTRUCTION;

    @Column
    public Double REQUIRED_FINISH_WIDTH;

    @Column
    public Long WEAVING_UNIT_NO;

    @Column
    public String GRAY_CONSTRUCTION;

    @Column
    public Double REQUIRED_GREIGE_WIDTH;

    @Column
    public String FABRIC_COMPOSITION;

    @Column
    public Long CUSTOMER_NO;

    @Column
    public Double SAMPLE_QTY;

    @Column
    public String LOOM_TYPE;

    @Column
    public Double LOOM_RPM;

    @Column
    public Double LOOM_EFF;

    @Column
    public Long SALES_EMP_NO;

    @Column
    public Double WEAVE_TOTAL_END;

    @Column
    public Double WEAVE_READCOUNT_START;
    
    @Column
    public Double WEAVE_READCOUNT_END;

    @Column
    public Double WEAVE_REED_SPACE;

    @Column
    public Double WEAVE_TAIL_WIDTH;

    @Column
    public Double WEAVE_ON_LOOM_WIDTH;

    @Column
    public Double WEAVE_NO_OF_FRAME;

    @Column
    public Double WEAVE_TENSION;

    @Column
    public Double WEAVE_COVER_FACTOR;

    @Column
    public Double WEAVE_FRAME_HIGHT;

    @Column
    public Double WEAVE_LEVER_HIGHT;

    @Column
    public Double WEAVE_REST_HIGHT;

    @Column
    public Double WEAVE_SHADE_ANGLE;

    @Column
    public Double WEAVE_WRAP_BREAK;

    @Column
    public Double WEAVE_WEFT_BREAK;

    @Column
    public Double WEAVE_DROP_THICK;

    @Column
    public Double GREIGE_EPI;

    @Column
    public Double GREIGE_PPI;

    @Column
    public Double GREIGE_MONITOR_PICK;

    @Column
    public Double GREIGE_ACTUAL_WIDTH;

    @Column
    public String GREIGE_GSM;

    @Column
    public Double GREIGE_SAL_WIDTH;

    @Column
    public Double GREIGE_TTL_SAL_END;

    @Column
    public Double GREIGE_SAL_DENT;

    @Column
    public Double GREIGE_END;

    @Column
    public Double GREIGE_BOIL_OFF_WIDTH;

    @Column
    public Double GREIGE_WARP_TEAR;

    @Column
    public Double GREIGE_WEFT_TEAR;

    @Column
    public Double GREIGE_WARP_TENSILE;

    @Column
    public Double GREIGE_WEFT_TENSILE;

    @Column
    public String GREIGE_WARP_SHRINK_PCT;

    @Column
    public String GREIGE_WEFT_SHRINK_PCT;

    @Column
    public Double GREIGE_GROWTH_PCT;

    @Column
    public Double GREIGE_ELONGATION_PCT;

    @Column
    public Double GREIGE_RECOVERY_PCT;

    @Column
    public Double WARP_SLUB_LENGTH;

    @Column
    public Double WARP_PAUSE_LENGTH;

    @Column
    public Double WARP_DIA;

    @Column
    public Double WARP_NO_OF_FILAMENT;

    @Column
    public Double WEFT_SLUB_LENGTH;

    @Column
    public Double WEFT_PAUSE_LENGTH;

    @Column
    public Double WEFT_DIA;

    @Column
    public Double WEFT_NO_OF_FILAMENT;

    @Column
    public Double WARP_VISCOSITY_SEC;

    @Column
    public Double WARP_RF_PCT;

    @Column
    public Double WARP_PICK_UP_PCT;

    @Column
    public Double WARP_BATH_TEMP;

    @Column
    public Double WARP_TENTION;

    @Column
    public String WARPING_MC_TYPE;

    @Column
    public Double WARP_NO_OF_BEAM;

    @Column
    public Double WARP_BEAM_LENGTH;

    @Column
    public Double WARP_NO_OF_CREEL;

    @Column
    public Double WARP_MC_SPEED;

    @Column
    public String SPECIAL_NOTE;

    @Column
    public Double STATUS_NO;

    @Column
    public Double NEXT_STATUS_NO;

    @Column
    public Long APPROVE_FLAG;

    @Column
    public String APPROVE_STATUS;

    @Transient
    public List<PrGraysampleProdDtl> PR_GRAYSAMPLE_PROD_DTL;

    @Transient
    public List<PrGraysampleYarnDtl> PR_GRAYSAMPLE_YARN_DTL;

    @Transient
    public List<PrWeavingReceipe> PR_WEAVING_RECEIPE;

}

