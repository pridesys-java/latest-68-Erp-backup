 
package com.pridesyserp.sa.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sa.dao.SA1006Dao;
import com.pridesyserp.sa.dto.SaConfigurationsDto;
import com.pridesyserp.sa.jpa.entity.SaApConfig;
import com.pridesyserp.sa.jpa.entity.SaCustomAttr;
import com.pridesyserp.sa.jpa.entity.SaReportFormat;
import com.pridesyserp.sa.jpa.entity.SaReportServer;
import com.pridesyserp.sa.jpa.repo.ApConfigRepo;
import com.pridesyserp.sa.jpa.repo.SaCustomAttrDataRepo;
import com.pridesyserp.sa.jpa.repo.SaCustomAttrRepo;
import com.pridesyserp.sa.jpa.repo.SaFlileAttachLocRepo;
import com.pridesyserp.sa.jpa.repo.SaReportFormatRepo;
import com.pridesyserp.sa.jpa.repo.SaReportServerRepo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SA1006Service {
    
    
    @Autowired
    AuthService auth;
    
    @Autowired
    ModelService modelService;
    
    @Autowired
    SaReportFormatRepo masterRepo;
    
    @Autowired
    SaReportServerRepo masterRepo2;
    
    @Autowired
    SaCustomAttrRepo masterRepo3;
    
    
    @Autowired
    ApConfigRepo masterRepo4;
    
    @Autowired
    SaFlileAttachLocRepo masterRepo5;
    
    @Autowired
    SaCustomAttrDataRepo masterRepo6;
    
    @Autowired
    SpRepo spRepo;

    @Autowired
    SA1006Dao dao;

    @Autowired
    KeyDao keyDao;
    

    
    
    
    public SaConfigurationsDto updateSaConfig(SaConfigurationsDto data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data.SS_MODIFIER = auth.getUserNo();
            data = dao.updateSaConfig(data);
        }
        // Long saFileAttachNo = data.SA_FILE_ATTACH_NO;
        //  Long companyNo = data.COMPANY_NO
        
  
       SaApConfig apConfig = new SaApConfig(data.AP_CONFIG_NO, data.AP_LOCAL_IP, data.AP_LOCAL_PORT, data.AP_LOCALREALIP_FLAG, data.AP_PATH, data.AP_PROTOCOL,
             data.AP_REAL_IP, data.AP_REAL_PORT);

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            apConfig = modelService.save(masterRepo4, apConfig);
        }
       
        if (!data.SaFileAttachLoc.isEmpty()) {
            data.SaFileAttachLoc.forEach(
                    ld -> {
                        if (ld.SQL_STATE == Model.SQL_STATE_INSERT) {
                        modelService.bindAccessInfoWithNoWhenInsert(ld);
                        ld.COMPANY_NO = auth.getCompanyNo();
                        ld = modelService.save(masterRepo5, ld);
                        }
                        
                        if (ld.SQL_STATE == Model.SQL_STATE_UPDATE ){
                            ld.SS_MODIFIER = auth.getUserNo();
                            ld.COMPANY_NO = ld.COMPANY_NO!=null?ld.COMPANY_NO:auth.getCompanyNo();
                            dao.updateSaFileAttachLoc(ld);
                        }
                     
                        if (ld.SQL_STATE == Model.SQL_STATE_DELETE) {
                          masterRepo5.deleteById(ld.pickNo());
                         }
                   
                    }
            );
        }
 
        return data;
    }
    
    
    public List<SaReportFormat> saveSaReportFormat(List<SaReportFormat> data) {
        
        data.forEach(saReportFormat ->{
        if (saReportFormat.SQL_STATE == Model.SQL_STATE_UPDATE) {
            saReportFormat = modelService.save(masterRepo, saReportFormat);
        }
        if (saReportFormat.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(saReportFormat);
            saReportFormat = modelService.save(masterRepo, saReportFormat);
        }

        if (saReportFormat.SQL_STATE == Model.SQL_STATE_DELETE) {
             masterRepo.deleteById(saReportFormat.pickNo());
        }
        });

        return (List<SaReportFormat>) data;
         
    }
    
    
    public List<SaReportServer> saveSaReportServer(List<SaReportServer> data) {
        
        data.forEach(SaReportServer ->{
        if (SaReportServer.SQL_STATE == Model.SQL_STATE_UPDATE) {
            SaReportServer = modelService.save(masterRepo2, SaReportServer);
        }
        if (SaReportServer.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(SaReportServer);
            SaReportServer = modelService.save(masterRepo2, SaReportServer);
        }

        if (SaReportServer.SQL_STATE == Model.SQL_STATE_DELETE) {
             masterRepo2.deleteById(SaReportServer.pickNo());
        }
        });
        
        return (List<SaReportServer>) data;
    }
    
    
    public boolean updateSaCustomAttr(SaCustomAttr data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data.SS_MODIFIER = auth.getUserNo();
            data = modelService.save(masterRepo3, data);
        }



       // Long attrNo = data.ATTR_NO;
       // Long companyNo = data.COMPANY_NO;
//           if (data.SaCustomAttrData != null)
        if (!data.SaCustomAttrData.isEmpty() && data.SaCustomAttrData.size()>0) 
        {
               
//         data.SaCustomAttrData=modelService.saveDtls(masterRepo, data.SaCustomAttrData);
            data.SaCustomAttrData.forEach(
                    ld -> {

                        if (ld.SQL_STATE == Model.SQL_STATE_UPDATE ){
                            ld.SS_MODIFIER = auth.getEmpNo();
                            dao.updateSaCustomAttrData(ld);
                        
                        }
                       
                    }
            );
        }
        
        return true;
    }
}    
//        if (data.SaCustomAttrData != null)
 //  data.SaCustomAttrData=modelService.saveDtls(masterRepo6, data.SaCustomAttrData);   
 //   @Transactional
 //   public boolean delete(Long id) {
 //          masterRepo.deleteById(id);
 //          return true;
 //   }
    
 //   @Transactional
 //   public boolean delete2(Long id) {
 //          masterRepo2.deleteById(id);
 //          return true;
 //   }

