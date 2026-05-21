package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_IMPORT")
public class GrImport extends Model {

    @Id
    @Column(updatable = false)
    public Long IMPORT_NO;

    @TableId
    @Column(updatable = false)
    public String IMPORT_ID;

    @Column
    public Long CURRENT_STATUS;

    @Column
    public Date ENTRY_DATE;

    @Column
    public Long SUPPLIER_NO;

    @Column
    public String CI_NO;

    @Column
    public Date CI_DATE;

    @Column
    public Double CI_VALUE;

    @Column
    public String BILL_TYPE;

    @Column
    public String BILL_NO;

    @Column
    public Date BILL_DATE;

    @Column
    public Double BILL_AMOUNT;

    @Column
    public Long BBLC_NO;

    @Column
    public Date SHIP_DATE;

    @Column
    public Date DEPARTURE;

    @Column
    public Long LOADING_PORT_NO;

    @Column
    public String VSL_NAME;

    @Column
    public String SHIPPING_LINE;

    @Column
    public Long SHIP_TYPE;

    @Column
    public Long TRANS_SHIP_PORT_NO;

    @Column
    public String BL_NO;

    @Column
    public String CONTAINER_NR;

    @Column
    public String FEEDER_VSL;

    @Column
    public String ROTATION_NR;

    @Column
    public String SHIPPING_LINE2;

    @Column
    public Long FORWARDER_NO;

    @Column
    public Date OUTER;

    @Column
    public Long NR_OF_TRUCK;

    @Column
    public String CHALAN_NO;

    @Column
    public Date CHALAN_DATE;

    @Column
    public Long PACK_QTY;

    @Column
    public Long DISCHARGE_PORT_NO;

    @Column
    public Date ETA_BERTHING;

    @Column
    public Date BERTHING;

    @Column
    public Date TPORT_ARRIVAL;

    @Column
    public Date TPORT_DEP;

    @Column
    public Date UNLOAD;

    @Column
    public Date UNSTUFF;

    @Column
    public Date ASSESSMENT;

    @Column
    public Date DELIVERY;

    @Column
    public String PACK_LOCATION;

    @Column
    public String REMARKS;

    @Column
    public Date FACTORY;

    @Column
    public Long CNF_AGENT_NO;

    @Column
    public String LAST_COMMENT;

    @Column
    public Long ATTACHMENT_COUNT;

    @Column
    public Long COMMENT_STATUS;

    @Column
    public String BILL_OF_ENTRY_NO;

    @Column
    public Date BILL_OF_ENTRY_DATE;

    @Column
    public String IF_SINGLE_LC;

    @Column
    public String PAYMENT_MODE;

    @Column
    public String CARIER;

    @Column
    public String ACCEPTANCE_TYPE;

    @Column
    public Double RCV_QTY;

    @Column
    public Long RCV_STATUS;

    @Column
    public Date ACCEPTANCE_DATE;

    @Column
    public Double ACCEPTANCE_VALUE;

    @Column
    public Long DUE_DAY;

    @Column
    public String MATURITY_TYPE;

    @Column
    public Date MATURITY_DATE;

    @Column
    public Date PAYMENT_DATE;

    @Column
    public Date BANK_ACCEPT_DATE;

    @Column
    public Long V_NO;

    @Column
    public Date GL_POSTDATE;

    @Column
    public Double GROSS_WEIGHT;

    @Column
    public Long CBM;

    @Column
    public Long ACC_NO;

    @Column
    public Double ITEM_QTY;

    @Column
    public Long UOM_NO;

    @Column
    public String PKG_MODE;

    @Column
    public String CONTAINER_SIZE;

    @Column
    public Long PACK_UOM_NO;

    @Column
    public Long DEL_COMPANY_NO;

    @Column
    public String ABP_NO;

    @Column
    public Long DELMODE_NO;

    @Column
    public Double DISCOUNT_AMT;
    
    @Column
    public String LCAF_NO;

    @Column
    public String UD_NO;
    
    @Column
    public Long CHK_ADVANCE;

    @Transient
    public List<GrImportactivitiy> DTL_LIST_Importactivitiy;

    @Transient
    public List<GrImportdoc> DTL_LIST_Importdoc;

    @Transient
    public List<GrImportaddicol> DTL_LIST_Importaddicol;

    @Transient
    public List<GrImportaddicolhead> DTL_LIST_Importaddicolhead;

    @Transient
    public List<GrPiDiscount> DTL_LIST_DISCOUNT;

    @Transient
    public List<GrImportpi> DTL_LIST_IMPORTPI;

    @Transient
    public Long GL_POSTING;

    @Transient
    public String ACC_NAME;

    @Transient
    public Date POST_DATE;

    @Transient
    public Long ORIG_SQL_STATE;

    @Transient
    public String UNIT_SHORT_NAME;

    @Transient
    public String UNIT_NAME;
    @Transient
    public String TRANS_SHORT_NAME;
    @Transient
    public String LOAD_SHORT_NAME;
    @Transient
    public String DISCHARGE_SHORT_NAME;
    @Transient
    public String CNF_AGENT_NAME;
    @Transient
    public String AGENT_SHORT_NAME;
    @Transient
    public String V_ID;
    @Transient
    public String UOM_NAME;
    @Transient
    public String TS_PORT_NAME;
    @Transient
    public String TOLERANCE_PCT;
    @Transient
    public String TENOR;

    @Transient
    public String SYMBOL;

    @Transient
    public String SUPPLIER_NAME;
    @Transient
    public String ORIGIN_NAME;

    @Transient
    public String READ_COMMENTS;
    @Transient
    public String PRE_CI_VALUE;
    @Transient
    public String CURRENCY_SYMBOL;

    @Transient
    public String BBLC_MATURITY_TYPE;

    @Transient
    public String BBLC_ID;

    @Transient
    public String BBLC_DATE;
    

}
