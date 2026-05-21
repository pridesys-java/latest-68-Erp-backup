package com.pridesyserp.in.jpa.entity;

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
@Table(name = "SL_DELIVERY_CHALLAN")
public class SlDeliveryChallan extends Model {

    @Id
    @Column(updatable = false)
    public Long CHALLAN_NO;

    @TableId
    @Column(updatable = false)
    public String CHALLAN_ID;

    @Column
    public Date CHALLAN_DATE;

    @Column
    public Long CURR_BU;

    @Column
    public Long CONTRACT_NO;

    @Column
    public Long SALECONTRACT_NO;

    @Column
    public Long TRN_BY;

    @Column
    public String DESCR;

    @Column
    public String VEHICLE_NO;

    @Column
    public String DRIVER_NAME;

    @Column
    public String DRIVER_TEL;

    @Column
    public String STORE_USER_TEL;

    @Column
    public String PLACE_OF_LOADING;

    @Column
    public String PLACE_OF_DESTINATION;

    @Column
    public String DESTINATION_CONTRACT;

    @Column
    public Date DEPARTURE_TIME;

    @Column
    public String TRANSPORT_AGENCY;

    @Column
    public String VEHICLE_LICENSE_NO;

    @Column
    public Long GATE_ENTRY_NO;

    @Column
    public Date GATE_ENTRY_DATE;

    @Column
    public Long CUSTOMER_NO;

    @Column
    public Long SO_NO;

    @Column
    public Long CURRENCY_NO;

    @Column
    public Double EXCHANGE_RATE;

    @Column
    public Long PI_NO;

    @Column
    public Long V_NO;

    @Column
    public Date GL_POST_DATE;

    @Column
    public Double DISCOUNT_TOTAL;

    @Column
    public Double SALES_TOTAL;

    @Column
    public Double GRAND_TOTAL;

    @Column
    public Long SI_NO;

    @Column
    public String CHALLAN_TYPE;

    @Column
    public Long REF_CHALLAN_NO;

    @Column
    public String ITEM_TYPE;

    @Column
    public String REMARKS;

    @Column
    public Long PENDING_QTY;

    @Column
    public Long AC_VOUCHER_NO;

    @Column
    public Date GL_POSTDATE;

    @Column
    public Long ACC_NO;

    @Column
    public String BEARER;

    @Transient
    public List<SlDeliveryChallandtl> DTL_LIST;

    @Transient
    public Date REF_CHALLAN_DATE;

    @Transient
    public Date ORDER_DATE;

    @Transient
    public String ADDRESS;

    @Transient
    public String SO_ID;

    @Transient
    public Double REQ_QNTY;
    @Transient
    public Double RATE;
    @Transient
    public String REF_CHALLAN_ID;

    @Transient
    public String CUSTOMER_NAME;

    @Transient
    public String TRN_LIST;

   

}
