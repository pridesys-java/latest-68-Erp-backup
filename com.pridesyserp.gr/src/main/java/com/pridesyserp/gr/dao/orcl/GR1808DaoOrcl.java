/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.gr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.exception.AppEx;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.gr.dao.GR1806Dao;
import com.pridesyserp.gr.dao.GR1808Dao;
import com.pridesyserp.gr.jpa.entity.GrImport;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class GR1808DaoOrcl implements GR1808Dao {

    private static Logger logger = LoggerFactory.getLogger(GR2702DaoOrcl.class);
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;

    @Autowired
    AuthService auth;
  

    @Autowired
    public GR1808DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public List<Map<String, Object>> getShipmentClearing(Map<String, Object> params) {

        long startTime = Calendar.getInstance().getTimeInMillis();
        
        StringBuilder sql = new StringBuilder();

        try {
            // append SQL query hduere 
            sql.append("  SELECT BBLC_ID BBLC_NO,");
            sql.append("            TRANS_SHIP_PORT_NO TRANS_SHIP_PORT_ID,");
            sql.append("            BBLC_TYPE,");
            sql.append("            TO_CHAR (ACTUAL_OUTER, 'DD-MON-RR') ACTUAL_OUTER,");
            sql.append("            ROTATION_NR,");
            sql.append("            PACK_QTY,");
            sql.append("            SHIPPING_LINE,");
            sql.append("            TO_CHAR (UNLOAD, 'DD-MON-RR') UNLOAD,");
            sql.append("            TO_CHAR (ACTUAL_DEPARTURE, 'DD-MON-RR') ACTUAL_DEPARTURE,");
            sql.append("            TO_CHAR (BILL_OF_ENTRY_DATE, 'DD-MON-RR') BILL_OF_ENTRY_DATE,");
            sql.append("            REMARKS,");
            sql.append("            RCV_STATUS_DTL,");
            sql.append("            BL_NO,");
            sql.append("            DISCHARGE_PORT_NO DISCHARGE_PORT_ID,");
            sql.append("            CURRENT_STATUS,");
            sql.append("            TO_CHAR (CHALAN_DATE, 'DD-MON-RR') CHALAN_DATE,");
            sql.append("            SHIP_VAL,");
            sql.append("            TO_CHAR (TPORT_DEP, 'DD-MON-RR') TPORT_DEP,");
            sql.append("            TO_CHAR (UNSTUFF, 'DD-MON-RR') UNSTUFF,");
            sql.append("            LAST_COMMENTS,");
            sql.append("            SHIP_LINE_FED_VSL,");
            sql.append("            CONTAINER_NR,");
            sql.append("            DISCHARGE_PORT,");
            sql.append("            TO_CHAR (ETA_OUTER, 'DD-MON-RR') ETA_OUTER,");
            sql.append("            TO_CHAR (ETA_BERTHING, 'DD-MON-RR') ETA_BERTHING,");
            sql.append("            TO_CHAR (DEPARTURE, 'DD-MON-RR') DEPARTURE,");
            sql.append("            CI_VALUE,");
            sql.append("            TENOR_NAME,");
            sql.append("            TO_CHAR (DOC_SEND_DATE, 'DD-MON-RR') DOC_SEND_DATE,");
            sql.append("            BILL_NO,");
            sql.append("            LAST_COMMENT_BY,");
            sql.append("            TO_CHAR (ETA_UNLOAD, 'DD-MON-RR') ETA_UNLOAD,");
            sql.append("            FORWARDER_NAME LOCAL_AGENT,");
            sql.append("            FORWARDER_NO FORWARDER_ID,");
            sql.append("            DOC_SEND_STATUS,");
            sql.append("            IMPORT_NO SHIPMENT_ID,");
            sql.append("            BILL_OF_ENTRY_NO,");
            sql.append("            VSL_NAME,");
            sql.append("            PACK_UNIT,");
            sql.append("            NO_OF_PI NPI,");
            sql.append("            TO_CHAR (BOE_DATE, 'DD-MON-RR') BOE_DATE,");
            sql.append("            TO_CHAR (TPORT_ARRIVAL, 'DD-MON-RR') TPORT_ARRIVAL,");
            sql.append("            RCV_STATUS,");
            sql.append("            TO_CHAR (CI_DATE, 'DD-MON-RR') CI_DATE,");
            sql.append("            DEL_PLACE, DEL_COMPANY_NO, ");
            sql.append("            SHIP_TYPE,");
            sql.append("            SUPPLIER,");
            sql.append("            TO_CHAR (CURRENT_STATUS_DATE, 'DD-MON-RR') CURRENT_STATUS_DATE,");
            sql.append("            TO_CHAR (DELIVERY, 'DD-MON-RR') DELIVERY,");
            sql.append("            SHIPPING_LINE2,");
            sql.append("            LOADING_PORT LADING_PORT,");
            sql.append("            BOE_NO,");
            sql.append("            TO_CHAR (BBLC_DATE, 'DD-MON-RR') BBLC_DT,");
            sql.append("            COMPANY_NO UNIT_DEPT_NO,");
            sql.append("            TO_CHAR (ETA_ASSESSMENT, 'DD-MON-RR') ETA_ASSESSMENT,");
            sql.append("            TO_CHAR (ETD_TPORT, 'DD-MON-RR') ETD_TPORT,");
            sql.append("            IMPORT_ID CONSIGN_NO,");
            sql.append("            CHALAN_NO,");
            sql.append("            TO_CHAR (BILL_DATE, 'DD-MON-RR') BILL_DATE,");
            sql.append("            TO_CHAR (SHIP_DATE, 'DD-MON-RR') SHIP_DATE,");
            sql.append("            TO_CHAR (OUTER, 'DD-MON-RR') OUTER,");
            sql.append("            TO_CHAR (FACTORY, 'DD-MON-RR') FACTORY,");
            sql.append("            PACK_LOCATION,");
            sql.append("            LOADING_PORT_NO LOADING_PORT_ID,");
            sql.append("            TO_CHAR (ETA_TPORT, 'DD-MON-RR') ETA_TPORT,");
            sql.append("            RCV_QTY,");
            sql.append("            CI_NO,");
            sql.append("            LOCAL_AGENT_NO LOCAL_AGENT_ID,");
            sql.append("            CURRENT_STATUS_NO,");
            sql.append("            SHIP_LINE_MOT_VSL,");
            sql.append("            TO_CHAR (ETD_DELIVERY, 'DD-MON-RR') ETD_DELIVERY,");
            sql.append("            MOTHER_VSL,PKG_MODE,CONTAINER_SIZE,");
            sql.append("            FEEDER_VSL,");
            sql.append("            TO_CHAR (BERTHING, 'DD-MON-RR') BERTHING,");
            sql.append("            TO_CHAR (ETA_FACTORY, 'DD-MON-RR') ETA_FACTORY,");
            sql.append("            TO_CHAR (ETA_UNSTUFF, 'DD-MON-RR') ETA_UNSTUFF,");
            sql.append("            TO_CHAR (ASSESSMENT, 'DD-MON-RR') ASSESSMENT");
            sql.append("  FROM GR_IMPORT_V");
            sql.append("	WHERE COMPANY_NO=:P_COMPANY_NO AND DEPARTURE BETWEEN TO_DATE(:P_START_DATE ,'DD/MM/RRRR') ");
            sql.append("	AND TO_DATE(:P_END_DATE ,'DD/MM/RRRR') ");
            
            if (params.get("CONSIGNMENT").toString().equals("PENDING_CONSIGNMENT")) {
                sql.append(" AND FACTORY IS NULL");
            } else if (params.get("CONSIGNMENT").toString().equals("CLEARED_CONSIGNMENT")) {
                sql.append(" AND FACTORY IS NOT NULL");
            }
            if (!params.get("PORT_ID").toString().isEmpty()) {
                sql.append(" AND DISCHARGE_PORT_NO = ':PORT_ID' ");
            }
            sql.append(" ORDER BY 1");


            return db.queryForList(sql.toString(), params);
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public int updateShipmentClearing(Map<String, Object> data) {

        long startTime = Calendar.getInstance().getTimeInMillis();
        
        StringBuilder sql = new StringBuilder();
try {
            sql.append("UPDATE GR_IMPORT SET");
            sql.append(" CURRENT_STATUS      = ':CURRENT_STATUS'");
            sql.append(", CONTAINER_NR      =  'CONTAINER_NR'");
            sql.append(", SHIPPING_LINE       =  'SHIPPING_LINE'");
            sql.append(", FORWARDER_NO        = 'FORWARDER_NO'");
            sql.append(", DEL_COMPANY_NO        = 'DEL_COMPANY_NO'");
            sql.append(", SHIP_DATE           =  'SHIP_DATE'");
            sql.append(", LOADING_PORT_NO     = 'LOADING_PORT_NO'");
            sql.append(", DEPARTURE           =  'DEPARTURE'");
            sql.append(", SHIP_TYPE           = 'SHIP_TYPE'");
            sql.append(", TRANS_SHIP_PORT_NO  = 'TRANS_SHIP_PORT_NO'");
            sql.append(", OUTER               =  'OUTER'");
            sql.append(", BERTHING            =  'BERTHING'");
            sql.append(", VSL_NAME          =  'VSL_NAME'");
            sql.append(", FEEDER_VSL          =  'FEEDER_VSL'");
            sql.append(", SHIPPING_LINE2      =  'SHIPPING_LINE2'");
            sql.append(", ROTATION_NR         =  'ROTATION_NR'");
            sql.append(", TPORT_ARRIVAL       =  'TPORT_ARRIVAL'");
            sql.append(", TPORT_DEP           =  'TPORT_DEP'");
            sql.append(", UNLOAD              =  'UNLOAD'");
            sql.append(", UNSTUFF             =  'UNSTUFF'");
            sql.append(", ASSESSMENT          =  'ASSESSMENT'");
            sql.append(", BILL_OF_ENTRY_NO    =  'BILL_OF_ENTRY_NO'");
            sql.append(", BILL_OF_ENTRY_DATE  =  'BILL_OF_ENTRY_DATE'");
            sql.append(", DELIVERY            =  'DELIVERY'");
            sql.append(", PACK_LOCATION       =  'PACK_LOCATION'");
            sql.append(", REMARKS             =  'REMARKS'");
            sql.append(", CHALAN_NO           =  'CHALAN_NO'");
            sql.append(", CHALAN_DATE         =  'CHALAN_DATE'");
            sql.append(", SS_MODIFIER         = 'SS_MODIFIER'");
            sql.append(", SS_MODIFIED_ON      = to_char(sysdate,'DD-MON-YYYY HH24:MI:SS')");
            sql.append("WHERE IMPORT_NO = IMPORT_NO" );
            db.update(sql.toString(), data);
            
            return 1;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public List<Map<String, Object>> shipmentDetails(Map<String, Object> params) {

        long startTime = Calendar.getInstance().getTimeInMillis();
        
        StringBuilder sql = new StringBuilder();

        try {
            sql.append(" SELECT d.IMPORTDOC_NO DOCS_ID, d.IMPORT_NO SHIPMENT_ID, d.IMPORTACTIVITY_NO ACTIVITY_ID, d.ACTUAL, d.DOC_STATUS STATUS,");
            sql.append(" TO_CHAR(d.SENT_DATE) SENT_DATE, TO_CHAR(d.REMARKS) REMARKS, TO_CHAR(d.RCV_DATE) RCV_DATE, a.ACTIVITY_NAME ACTIVITY_NAME");
            sql.append(" FROM GR_IMPORTDOC d, GR_IMPORTACTIVITYHEAD a");
            sql.append(" WHERE d.IMPORTACTIVITY_NO = a.IMPORTACTIVITYHEAD_NO(+)");
            sql.append(" AND d.IMPORT_NO = ':IMPORT_NO'");
            sql.append(" ORDER BY 1");


            return db.queryForList(sql.toString(), params);
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public int removeLogistic(Map<String, Object> data) {

        long startTime = Calendar.getInstance().getTimeInMillis();
        
        StringBuilder sql = new StringBuilder();
        try {
            sql.append(" DELETE FROM GR_IMPORTPORTDEL WHERE IMPORTPORTDEL_NO = :IMPORTPORTDEL_NO" );
            db.update(sql.toString(), data);
            
            return 1;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public List<Map<String, Object>> getCommentDetails(Map<String, Object> params) {

        long startTime = Calendar.getInstance().getTimeInMillis();
        
        StringBuilder sql = new StringBuilder();

        try {
            sql.append(" SELECT c.OBJECTNOTE_NO ID,");
            sql.append("   c.OBJECT_REF_NO OBJECT_REF_ID,");
            sql.append("   c.COMMENTS_REF_NO COMMENTS_REF_ID,");
            sql.append("   c.COMMENTS,");
            sql.append("   u.USER_NAME,");
            sql.append("   S.LAST_COMMENT_BY,");
            sql.append("   S.LAST_COMMENTS, ");
            sql.append("   TO_CHAR(c.COMMENTS_DATE,'dd-Mon-rr HH:MI AM') COMMENTS_DATE");
            sql.append(" FROM GR_OBJECTNOTE_V c,");
            sql.append("   SA_USER u , GR_IMPORT_V S");
            sql.append(" WHERE c.OBJECT_REF_NO = 3");
            sql.append(" AND c.SS_CREATOR      = u.USER_NO");
            sql.append(" AND c.COMMENTS_REF_NO = ':refId'");
            sql.append(" AND S.IMPORT_NO = ':refId'");
            sql.append(" ORDER BY c.COMMENTS_DATE DESC");


            return db.queryForList(sql.toString(), params);
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }


}
