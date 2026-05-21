
package com.pridesyserp.sa.dao;

import com.pridesyserp.sa.dto.SaCompanyDto;
import com.pridesyserp.sa.jpa.entity.SaOrganization;



public interface SA1001Dao extends BaseDao {
//    boolean deleteByData(SaOrganization data);
//    boolean saveSaOrganization(SaOrganization data);
//    boolean updateSaOrganization(SaOrganization data);
    SaCompanyDto deleteByData(SaCompanyDto data);
    SaCompanyDto saveSaCompany(SaCompanyDto data);
    SaCompanyDto updateSaCompany(SaCompanyDto data);
}
