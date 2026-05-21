/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.sa.dao;


import com.pridesyserp.sa.dto.SaConfigurationsDto;
import com.pridesyserp.sa.jpa.entity.SaCustomAttr;
import com.pridesyserp.sa.jpa.entity.SaCustomAttrData;
import com.pridesyserp.sa.jpa.entity.SaFileAttachLoc;
import com.pridesyserp.sa.jpa.entity.SaReportFormat;
import com.pridesyserp.sa.jpa.entity.SaReportServer;
import java.util.List;


public interface SA1006Dao extends BaseDao {
    public SaFileAttachLoc updateSaFileAttachLoc(SaFileAttachLoc data);
    public SaConfigurationsDto updateSaConfig(SaConfigurationsDto data);
    public boolean deleteSaReportServer(SaReportServer data);
    public List<SaReportServer> saveSaReportServer(SaReportServer data);
    public List<SaReportServer> updateSaReportServer(SaReportServer data);
    public boolean deleteSaReportFormat(SaReportFormat data);
    public List<SaReportFormat> saveSaReportFormat(SaReportFormat data);
    public List<SaReportFormat> updateSaReportFormat(SaReportFormat data);
    public boolean updateSaCustomAttr(SaCustomAttr data);
    public boolean updateSaCustomAttrData(SaCustomAttrData data);
    
    
    
}
