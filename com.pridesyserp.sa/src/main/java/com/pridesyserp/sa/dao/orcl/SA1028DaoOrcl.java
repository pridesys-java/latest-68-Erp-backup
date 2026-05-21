package com.pridesyserp.sa.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.sa.dao.SA1028Dao;
import com.pridesyserp.sa.jpa.entity.SaUser;
import com.pridesyserp.sa.jpa.repo.SaUserRepo;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class SA1028DaoOrcl implements SA1028Dao {

    private final NamedParameterJdbcTemplate db;
    
    @Autowired
    SpRepo spRepo;
    
    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;

    @Autowired
    SaUserRepo dtlRepo;

    @Autowired
    public SA1028DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public boolean saveUpdate(Map<String, Object> data) {
        Optional<SaUser> userData = dtlRepo.findById(ParserUtils.getLong(data, "INT_EMP_NO"));

        SaUser thisUser=new SaUser();
        boolean userExists = true;
        try{
            thisUser = userData.get();
        }catch (Exception e){
            userExists=false;
        }
        Map<String, Object> params = new HashMap<>();
        params.put("P_USER_NAME", ParserUtils.getString(data, "USER_NAME"));
        params.put("P_CONFIRM_PASSWORD", ParserUtils.getString(data, "PASSWORD"));
        if(userExists){
        String sqldtl = " UPDATE SA_USER " +
                        " SET USER_PWD = f_Password (UPPER(:P_USER_NAME), :P_CONFIRM_PASSWORD) " +
                        " WHERE UPPER(USER_NAME) = UPPER(:P_USER_NAME) ";
        db.update(sqldtl, params);
        } else {
                Map<String,Object> userParams = new HashMap<>();
                
                thisUser.COMPANY_NO = auth.getCompanyNo();
                thisUser.SS_CREATOR =  auth.getUserNo();
                thisUser.ACTIVE_STAT =  ParserUtils.getLong(data, "ACTIVE_STAT");
                thisUser.INT_EMP_NO = ParserUtils.getLong(data, "INT_EMP_NO");
                thisUser.USER_NAME = ParserUtils.getString(data, "USER_NAME");
                thisUser.USER_NO = ParserUtils.getLong(data, "INT_EMP_NO");
                thisUser.USER_ID = ParserUtils.getString(data, "INT_EMP_ID");
                Map<String,Object> pwd = spRepo.callFunctionMap("FG_SA1028_PASSWORD", params);
                thisUser.USER_PWD = ParserUtils.getString(pwd, "PASSWORD");
                thisUser.SQL_STATE = Model.SQL_STATE_UPDATE;
                
                userParams.put("COMPANY_NO", auth.getCompanyNo());
                userParams.put("SS_CREATOR", auth.getUserNo());
                userParams.put("ACTIVE_STAT", ParserUtils.getLong(data, "ACTIVE_STAT"));
                userParams.put("INT_EMP_NO", ParserUtils.getLong(data, "INT_EMP_NO"));
                userParams.put("USER_NAME", ParserUtils.getString(data, "USER_NAME"));
                userParams.put("PASSWORD", ParserUtils.getString(data, "PASSWORD"));
                userParams.put("USER_ID", ParserUtils.getString(data, "INT_EMP_ID"));
                userParams.put("USER_NO", ParserUtils.getLong(data, "INT_EMP_NO"));
                
//            thisUser = modelService.save(dtlRepo, thisUser); 
            String sqldtl = "INSERT INTO BMS.SA_USER ( " +
                "   COMPANY_NO, SS_OG_NO, SS_CREATED_ON, SS_CREATOR,  " +
                "   ACTIVE_STAT, INT_EMP_NO, USER_PWD,  " +
                "   USER_NAME, USER_ID, USER_NO)  " +
                " VALUES ( :COMPANY_NO, :COMPANY_NO, TO_CHAR(SYSDATE,'DD-MON-RRRR HH24:MI:SS'), :SS_CREATOR,  " +
                "   :ACTIVE_STAT, :INT_EMP_NO, f_Password (UPPER(:USER_NAME), :PASSWORD),  " +
                "   :USER_NAME, :USER_ID, :USER_NO )";
            db.update(sqldtl, userParams); 
        }
        
        return true;

    }

}
