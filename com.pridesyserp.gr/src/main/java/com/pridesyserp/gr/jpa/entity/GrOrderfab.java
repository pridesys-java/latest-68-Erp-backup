package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import javax.persistence.Transient;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_ORDERFAB")
public class GrOrderfab extends Model {

    @Id
    @Column(updatable = false)
    public Long ORDERFAB_NO;

    @Column
    public Long ORDER_NO;

    @Column
    public Long FABRIC_NO;

    @Column
    public Long ITEM_NO;

    @Column
    public String NOTE;

    @Column
    public Double WIDTH;

    @Column
    public Double RATE;

    @Column
    public String NOMINEE_STATUS;

    @Column
    public Long SUPPLIER_NO;

    @Column
    public Double UNIT_CONVERSION;

    @Column
    public Long PACK_UOM_NO;

    @Column
    public Long UOM_NO;

    @Column
    public Double CONSUMPTION_TYPE;

    @Column
    public Double UNIT_CONSUM;

    @Column
    public Double CONSUM_UNIT;

    @Column
    public Double WASTAGE_PCT;

    @Column
    public Double BULK_CONSUM;

    @Column
    public Double BULK_WASTAGE_PCT;

    @Column
    public Long BUDGET_ITEM_NO;

    @Column
    public Long CURRENCY_NO;

    @Column
    public Long USEDPLACE_NO;

    @Column
    public String COLOR_FACT_TYPE;

    @Column
    public String DEFAULT_FAB_COLOR;

    @Column
    public Double APPROVE_FLAG;

    @Column
    public Double APPROVE_BY;

    @Column
    public Date APPROVE_DATE;

    @Column
    public Double SUBMIT_BY;

    @Column
    public Date SUBMIT_DATE;

    @Column
    public Long ORDERBUDGETDTL_NO;

    @Column
    public Long STATUS_NO;

    @Column
    public Double SEND_BACK_STATUS_NO;

    @Column
    public Long ALLOCATION_NO;

    @Column
    public Double COLORGROUP_FLAG;

    @Column
    public Double FAB_PCT;

    @Column
    public String S_1;

    @Column
    public String S_2;

    @Column
    public String S_3;

    @Column
    public String S_4;

    @Column
    public String S_5;

    @Column
    public String S_6;

    @Column
    public String S_7;

    @Column
    public String S_8;

    @Column
    public String S_9;

    @Column
    public String S_10;

    @Column
    public String S_11;

    @Column
    public String S_12;

    @Column
    public String S_13;

    @Column
    public String S_14;

    @Column
    public String S_15;

    @Column
    public String S_16;

    @Column
    public String S_17;

    @Column
    public String S_18;

    @Column
    public String S_19;

    @Column
    public String S_20;

    @Column
    public String S_21;

    @Column
    public String S_22;

    @Column
    public String S_23;

    @Column
    public String S_24;

    @Column
    public String S_25;

    @Column
    public String S_26;

    @Column
    public String S_27;

    @Column
    public String S_28;

    @Column
    public String S_29;

    @Column
    public String S_30;

    @Column
    public String S_31;

    @Column
    public String S_32;

    @Column
    public String S_33;

    @Column
    public String S_34;

    @Column
    public String S_35;

    @Column
    public String S_36;

    @Column
    public String S_37;

    @Column
    public String S_38;

    @Column
    public String S_39;

    @Column
    public String S_40;

    @Column
    public String S_41;

    @Column
    public String S_42;

    @Column
    public String S_43;

    @Column
    public String S_44;

    @Column
    public String S_45;

    @Column
    public String S_46;

    @Column
    public String S_47;

    @Column
    public String S_48;

    @Column
    public String S_49;

    @Column
    public String S_50;

    @Column
    public Double GSM;

    @Column
    public Double FAB_OPT;

    @Column
    public String PO_FACT;

    @Column
    public Long AMENDMENT_NO;

    @Column
    public Date AMENDMENT_DATE;

    @Column
    public Double CONSUM_PCS;

    @Column
    public String S_51;

    @Column
    public String S_52;

    @Column
    public String S_53;

    @Column
    public String S_54;

    @Column
    public String S_55;

    @Column
    public String S_56;

    @Column
    public String S_57;

    @Column
    public String S_58;

    @Column
    public String S_59;

    @Column
    public String S_60;

    @Column
    public String S_61;

    @Column
    public String S_62;

    @Column
    public String S_63;

    @Column
    public String S_64;

    @Column
    public String S_65;

    @Column
    public String S_66;

    @Column
    public String S_67;

    @Column
    public String S_68;

    @Column
    public String S_69;

    @Column
    public String S_70;

    @Column
    public String S_71;

    @Column
    public String S_72;

    @Column
    public String S_73;

    @Column
    public String S_74;

    @Column
    public String S_75;

    @Column
    public String S_76;

    @Column
    public String S_77;

    @Column
    public String S_78;

    @Column
    public String S_79;

    @Column
    public String S_80;

    @Column
    public String S_81;

    @Column
    public String S_82;

    @Column
    public String S_83;

    @Column
    public String S_84;

    @Column
    public String S_85;

    @Column
    public String S_86;

    @Column
    public String S_87;

    @Column
    public String S_88;

    @Column
    public String S_89;

    @Column
    public String S_90;

    @Column
    public String S_91;

    @Column
    public String S_92;

    @Column
    public String S_93;

    @Column
    public String S_94;

    @Column
    public String S_95;

    @Column
    public String S_96;

    @Column
    public String S_97;

    @Column
    public String S_98;

    @Column
    public String S_99;

    @Column
    public String S_100;

    @Column
    public Double APPROVED_FLAG;

    @Column
    public Long ORDERDTL_NO;

    @Column
    public Double DYEING_TYPE;

    @Column
    public Date EXPECTED_DATE;
    
    @Column
    public Long PAYMENTTERM_NO;
            
    @Column
    public Long AFFECTED_QTY;

    @Transient
    public List<GrOrderfabcolor> GR_ORDERFABCOLOR;

    @Transient
    public List<GrOrderfabpo> GR_ORDERFABPO;

    @Transient
    public List<GrOrderfabdtl> GR_ORDERFABDTL;
}
