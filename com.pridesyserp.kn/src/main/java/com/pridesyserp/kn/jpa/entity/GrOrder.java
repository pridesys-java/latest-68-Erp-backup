package com.pridesyserp.kn.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_ORDER")
public class GrOrder extends Model {

    @Id
    @Column(updatable = false)
    public Long ORDER_NO;

    @Column
    public Long QTN_NO;

    @Column
    public Date ORDER_DATE;

    @Column
    public String ORDER_TYPE;

    @Column
    public Long BUYER_NO;

    @Column
    public Long GMT_ITEM_NO;

    @Column
    public Long QUANTITY;

    @Column
    public Long QTY_UNIT;

    @Column
    public String RATE_TYPE;

    @Column
    public Double RATE;

    @Column
    public String LC_BASIS;

    @Column
    public Date FIRST_DEL_DATE;

    @Column
    public String SPECIAL_NOTE;

    @Column
    public String ORDER_BASIS;

    @Column
    public Double CM_QUATED;

    @Column
    public Double CM_ESTIMATION;

    @Column
    public Double FOB_RATE;

    @Column
    public String FREIGHT_STATUS;

    @Column
    public Double FREIGHT_CHARGE;

    @Column
    public Double CANDF_RATE;

    @Column
    public String RATIO_TYPE;

    @Column
    public Double FAB_QUOTED;

    @Column
    public Double ACC_QUOTED;

    @Column
    public Double EXCHANGE_RATE;

    @Column
    public Long PACK_NO;

    @Column
    public Double LC_UNIT_PRICE;

    @Column
    public String LC_UNIT_PRICE_TYPE;

    @Column
    public Long PAYMENTTERM_NO;

    @Column
    public Double AGENT_F_COMM_PC;

    @Column
    public Double AGENT_F_COMM_AMT;

    @Column
    public Double AGENT_L_COMM_PC;

    @Column
    public Double AGENT_L_COMM_AMT;

    @Column
    public Double SPECAL_COMM_PC;

    @Column
    public Double SPECAL_COMM_AMT;

    @Column
    public Double ACC_COST;

    @Column
    public Long MERCHAN_USER_NO;

    @Column
    public String SEASON_CODE;

    @Column
    public Long BUYERSEASON_NO;

    @Column
    public Long YEAR;

    @Column
    public Long HOURLY_PROD;

    @Column
    public Double SAM;

    @Column
    public String GMT_TYPE;

    @Column
    public Long BUYERDEPT_NO;

    @Column
    public Long BUYERAGENTDEPT_NO;

    @Column
    public Long ACTIVE_FLAG;

    @Column
    public Long OUR_REF_NO;

    @Column
    public Long BUYERSTYLE_NO;

    @Column
    public Long EXTRA_CUT_PCT;

    @Column
    public Long IF_NOT_SYNC;

    @Column
    public Long RATE_UNIT;

    @Column
    public Long ORDERGROUP_NO;

    @Column
    public Long STYLEVERSION_NO;

    @Column
    public Long PROD_LEAD_DAY;

    @Column
    public Long BUYING_CASH_PCT;

    @Column
    public Long BUYING_LC_PCT;

    @Column
    public Long COMM_COST_PCT;

    @Column
    public Long PROD_COST_LINE_PCT;

    @Column
    public Long PER_CTN_YARN_QTY;

    @Column
    public String CTN_ROUND_OPT;

    @Column
    public Long AMENDMENT_NO;

    @Column
    public Long MIN_QTY_PER_CARTON;

    @Column
    public String YARN_CONSUM_OPT;

    @Column
    public Long LOCALAGENT_NO;

    @Column
    public Long ORDER_SOURCE_TYPE;

    @Column
    public String TOP_BOTTOM;

    @Column
    public Long REF_ORDER_NO;

    @Column
    public Long ACC_HOLDER_NO;

    @Column
    public Long BUYERSUBDEPT_NO;

    @Column
    public Long CUFF_PCT;

    @Column
    public Long CONSUM_UOM;

    @Column
    public Long CM_UOM;

    @Column
    public Long CURRENCY_NO;

    @Column
    public Long EXCHANGE_RATE_USD;

    @Column
    public Date CLOSE_DATE;

    @Column
    public Long CLOSE_BY;

    @Column
    public Long BUDGETED_MP;

    @Column
    public Double PROD_EFFICIENCY;

    @Column
    public Long BUYERSTYLE_CATEGORY_NO;

    @Column
    public String PROCESS_TYPE;

    @Column
    public Long GMTTYPE_NO;
    
    @Column
    public Long ORDERPI_NO;
    
    
    @Transient
    public List<GrOrderdtl> GR_ORDERDTL;
    
    @Transient
    public List<GrOrderinstruction> GR_ORDERINSTRUCTION;
    
    @Transient
    public List<GrOrderprocess> GR_ORDERPROCESS;




    //#IMPORT_SECTION#

}
