package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

import com.pridesyserp.gr.jpa.entity.GrPort;
import com.pridesyserp.gr.jpa.repo.GrPortRepo;
import com.pridesyserp.gr.jpa.entity.GrPort;
import com.pridesyserp.gr.jpa.repo.GrPortRepo;
import com.pridesyserp.gr.jpa.entity.GrRejectcause;
import com.pridesyserp.gr.jpa.repo.GrRejectcauseRepo;
import com.pridesyserp.gr.jpa.entity.GrPiecerateperiod;
import com.pridesyserp.gr.jpa.repo.GrPiecerateperiodRepo;
import com.pridesyserp.gr.jpa.entity.GrCountry;
import com.pridesyserp.gr.jpa.repo.GrCountryRepo;
import com.pridesyserp.gr.jpa.entity.GrUsedplace;
import com.pridesyserp.gr.jpa.repo.GrUsedplaceRepo;
import com.pridesyserp.gr.jpa.entity.GrArtworktype;
import com.pridesyserp.gr.jpa.repo.GrArtworktypeRepo;
import com.pridesyserp.gr.jpa.repo.GrArtworkuserRepo;
import com.pridesyserp.gr.jpa.repo.GrArtworktypebuRepo;
import com.pridesyserp.gr.jpa.repo.GrArtworksubtypeRepo;
import com.pridesyserp.gr.jpa.entity.GrCentralplanner;
import com.pridesyserp.gr.jpa.repo.GrCentralplannerRepo;
import com.pridesyserp.gr.jpa.entity.GrCosthead;
import com.pridesyserp.gr.jpa.repo.GrCostheadRepo;
import com.pridesyserp.gr.jpa.entity.GrAllowBookcompany;
import com.pridesyserp.gr.jpa.repo.GrAllowBookcompanyRepo;
import com.pridesyserp.gr.jpa.entity.GrMerchantOrdersourcetype;
import com.pridesyserp.gr.jpa.repo.GrMerchantOrdersourcetypeRepo;
import com.pridesyserp.gr.jpa.entity.GrConsumptionrate;
import com.pridesyserp.gr.jpa.repo.GrConsumptionrateRepo;
import com.pridesyserp.gr.jpa.entity.GrCuttingtable;
import com.pridesyserp.gr.jpa.entity.GrDhucuttable;
import com.pridesyserp.gr.jpa.repo.GrCuttingtableRepo;
import com.pridesyserp.gr.jpa.repo.GrLayermanlistRepo;
import com.pridesyserp.gr.jpa.entity.GrUomrelation;
import com.pridesyserp.gr.jpa.repo.GrUomrelationRepo;
import com.pridesyserp.gr.jpa.entity.GrInstructionlist;
import com.pridesyserp.gr.jpa.repo.GrInstructionlistRepo;
import com.pridesyserp.gr.jpa.entity.GrFixedcost;
import com.pridesyserp.gr.jpa.repo.GrFixedcostRepo;
import com.pridesyserp.gr.jpa.entity.GrKnitcosthead;
import com.pridesyserp.gr.jpa.repo.GrKnitcostheadRepo;
import com.pridesyserp.gr.jpa.entity.GrPaymentcharge;
import com.pridesyserp.gr.jpa.repo.GrPaymentchargeRepo;
import com.pridesyserp.gr.jpa.entity.InItem;
import com.pridesyserp.gr.jpa.repo.GrItemRepo;
import com.pridesyserp.gr.jpa.entity.GrTeam;
import com.pridesyserp.gr.jpa.repo.GrTeamRepo;
import com.pridesyserp.gr.jpa.entity.GrProdSmsCompany;
import com.pridesyserp.gr.jpa.repo.GrProdSmsCompanyRepo;
import com.pridesyserp.gr.jpa.entity.GrCommission;
import com.pridesyserp.gr.jpa.repo.GrCommissionRepo;
import com.pridesyserp.gr.jpa.entity.GrBuyerstyleCategory;
import com.pridesyserp.gr.jpa.repo.GrBuyerstyleCategoryRepo;
import com.pridesyserp.gr.jpa.entity.GrProcess;
import com.pridesyserp.gr.jpa.repo.GrProcessRepo;
import com.pridesyserp.gr.jpa.entity.GrAdditionalMerchant;
import com.pridesyserp.gr.jpa.repo.GrAdditionalMerchantRepo;
import com.pridesyserp.gr.jpa.entity.GrMarkerplanlevel;
import com.pridesyserp.gr.jpa.repo.GrMarkerplanlevelRepo;
import com.pridesyserp.gr.jpa.entity.GrGmttype;
import com.pridesyserp.gr.jpa.repo.GrGmttypeRepo;
import com.pridesyserp.gr.jpa.entity.GrPaymentterm;
import com.pridesyserp.gr.jpa.repo.GrPaymenttermRepo;
import com.pridesyserp.gr.jpa.entity.GrTenor;
import com.pridesyserp.gr.jpa.repo.GrTenorRepo;
import com.pridesyserp.gr.jpa.entity.GrEmbcosthead;
import com.pridesyserp.gr.jpa.repo.GrEmbcostheadRepo;
import com.pridesyserp.gr.jpa.entity.GrPrintcosthead;
import com.pridesyserp.gr.jpa.repo.GrPrintcostheadRepo;
import com.pridesyserp.gr.jpa.entity.GrHourprod;
import com.pridesyserp.gr.jpa.repo.GrHourprodRepo;
import com.pridesyserp.gr.jpa.repo.GrHourproddtlRepo;
import com.pridesyserp.gr.jpa.entity.InComposition;
import com.pridesyserp.gr.jpa.repo.GrCompositionRepo;
import com.pridesyserp.gr.jpa.entity.GrCostheadBulletin;
import com.pridesyserp.gr.jpa.repo.GrCostheadBulletinRepo;
import com.pridesyserp.gr.jpa.entity.GrFloorwiseAccHolder;
import com.pridesyserp.gr.jpa.repo.GrFloorwiseAccHolderRepo;
import com.pridesyserp.gr.jpa.entity.GrEmpskillgrade;
import com.pridesyserp.gr.jpa.repo.GrEmpskillgradeRepo;
import com.pridesyserp.gr.jpa.entity.GrCutcausegroup;
import com.pridesyserp.gr.jpa.repo.GrCutcausegroupRepo;
import com.pridesyserp.gr.jpa.entity.GrHour;
import com.pridesyserp.gr.jpa.repo.GrHourRepo;
import com.pridesyserp.gr.jpa.entity.GrProdhourtemp;
import com.pridesyserp.gr.jpa.repo.GrProdhourtempRepo;
import com.pridesyserp.gr.jpa.repo.GrProdhourtempdtlRepo;
import com.pridesyserp.gr.jpa.entity.GrBblcduedays;
import com.pridesyserp.gr.jpa.repo.GrBblcduedaysRepo;
import com.pridesyserp.gr.jpa.entity.GrDhufloor;
import com.pridesyserp.gr.jpa.repo.GrDhufloorRepo;
import com.pridesyserp.gr.jpa.repo.GrDhubuyerRepo;
import com.pridesyserp.gr.jpa.repo.GrDhucuttableRepo;
import com.pridesyserp.gr.jpa.repo.GrDhufloorRepo;
import com.pridesyserp.gr.jpa.entity.GrDhuline;
import com.pridesyserp.gr.jpa.repo.GrDhulineRepo;
import com.pridesyserp.gr.jpa.repo.GrDhulineRepo;
import com.pridesyserp.gr.jpa.entity.GrDhuuser;
import com.pridesyserp.gr.jpa.repo.GrDhuuserRepo;
import com.pridesyserp.gr.jpa.entity.GrDhuuser;
import com.pridesyserp.gr.jpa.repo.GrDhuuserRepo;
import com.pridesyserp.gr.jpa.entity.GrDhufloor;
import com.pridesyserp.gr.jpa.repo.GrDhufloorRepo;
import com.pridesyserp.gr.jpa.entity.GrHour;
import com.pridesyserp.gr.jpa.repo.GrHourRepo;
import com.pridesyserp.gr.jpa.entity.GrDhuline;
import com.pridesyserp.gr.jpa.repo.GrDhulineRepo;
//#IMPORT_SECTION#

@Service
public class GR1101Service {

    @Autowired
    ModelService modelService;

    @Autowired
    GrPortRepo grPortRepo;

    @Autowired
    GrRejectcauseRepo grRejectcauseRepo;

    @Autowired
    GrPiecerateperiodRepo grPiecerateperiodRepo;

    @Autowired
    GrCountryRepo grCountryRepo;

    @Autowired
    GrUsedplaceRepo grUsedplaceRepo;

    @Autowired
    GrArtworktypeRepo grArtworktypeRepo;

    @Autowired
    GrArtworkuserRepo grArtworkuserRepo;

    @Autowired
    GrArtworktypebuRepo grArtworktypebuRepo;

    @Autowired
    GrArtworksubtypeRepo grArtworksubtypeRepo;

    @Transactional
    public List<Map<String, Object>> grPortList(List<Map<String, Object>> request) {
        List<Map<String, Object>> response = modelService.saveDtl(grPortRepo, request, GrPort.class);
        return response;
    }

    @Transactional
    public List<Map<String, Object>> grRejectcauseList(List<Map<String, Object>> request) {
        List<Map<String, Object>> response = modelService.saveDtl(grRejectcauseRepo, request, GrRejectcause.class);
        return response;
    }

    @Transactional
    public List<GrPiecerateperiod> grPiecerateperiodList(List<GrPiecerateperiod> data) {
        return modelService.saveDtls(grPiecerateperiodRepo, data);
    }

    @Transactional
    public List<GrCountry> grCountryList(List<GrCountry> data) {
        return modelService.saveDtls(grCountryRepo, data);
    }

    @Transactional
    public List<GrUsedplace> grUsedplaceList(List<GrUsedplace> data) {
        return modelService.saveDtls(grUsedplaceRepo, data);
    }

    @Transactional
    public GrArtworktype grArtworktypeSingle(GrArtworktype data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grArtworktypeRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grArtworktypeRepo, data);
        }
        if (data.GR_ARTWORKUSER != null) {
            data.GR_ARTWORKUSER = modelService.saveDtls(grArtworkuserRepo, data, data.GR_ARTWORKUSER);
        }
        if (data.GR_ARTWORKTYPEBU != null) {
            data.GR_ARTWORKTYPEBU = modelService.saveDtls(grArtworktypebuRepo, data, data.GR_ARTWORKTYPEBU);
        }
        if (data.GR_ARTWORKSUBTYPE != null) {
            data.GR_ARTWORKSUBTYPE = modelService.saveDtls(grArtworksubtypeRepo, data, data.GR_ARTWORKSUBTYPE);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grArtworktypeRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Autowired
    GrCentralplannerRepo grCentralplannerRepo;

    @Transactional
    public List<GrCentralplanner> grCentralplannerList(List<GrCentralplanner> data) {
        return modelService.saveDtls(grCentralplannerRepo, data);
    }

    @Autowired
    GrCostheadRepo grCostheadRepo;

    @Transactional
    public List<GrCosthead> grCostheadList(List<GrCosthead> data) {
        return modelService.saveDtls(grCostheadRepo, data);
    }

    @Autowired
    GrAllowBookcompanyRepo grAllowBookcompanyRepo;

    @Transactional
    public List<GrAllowBookcompany> grAllowBookcompanyList(List<GrAllowBookcompany> data) {
        return modelService.saveDtls(grAllowBookcompanyRepo, data);
    }

    @Autowired
    GrMerchantOrdersourcetypeRepo grMerchantOrdersourcetypeRepo;

    @Transactional
    public List<GrMerchantOrdersourcetype> grMerchantOrdersourcetypeList(List<GrMerchantOrdersourcetype> data) {
        return modelService.saveDtls(grMerchantOrdersourcetypeRepo, data);
    }

    @Autowired
    GrConsumptionrateRepo grConsumptionrateRepo;

    @Transactional
    public List<GrConsumptionrate> grConsumptionrateList(List<GrConsumptionrate> data) {
        return modelService.saveDtls(grConsumptionrateRepo, data);
    }

    @Autowired
    GrCuttingtableRepo grCuttingtableRepo;

    @Autowired
    GrLayermanlistRepo grLayermanlistRepo;

    @Transactional
    public GrCuttingtable grCuttingtableSingle(GrCuttingtable data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grCuttingtableRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grCuttingtableRepo, data);
        }
        if (data.GR_LAYERMANLIST != null) {
            data.GR_LAYERMANLIST = modelService.saveDtls(grLayermanlistRepo, data, data.GR_LAYERMANLIST);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grCuttingtableRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Autowired
    GrUomrelationRepo grUomrelationRepo;

    @Transactional
    public List<GrUomrelation> grUomrelationList(List<GrUomrelation> data) {
        return modelService.saveDtls(grUomrelationRepo, data);
    }

    @Autowired
    GrInstructionlistRepo grInstructionlistRepo;

    @Transactional
    public List<GrInstructionlist> grInstructionlistList(List<GrInstructionlist> data) {
        return modelService.saveDtls(grInstructionlistRepo, data);
    }

    @Autowired
    GrFixedcostRepo grFixedcostRepo;

    @Transactional
    public List<GrFixedcost> grFixedcostList(List<GrFixedcost> data) {
        return modelService.saveDtls(grFixedcostRepo, data);
    }

    @Autowired
    GrKnitcostheadRepo grKnitcostheadRepo;

    @Transactional
    public List<GrKnitcosthead> grKnitcostheadList(List<GrKnitcosthead> data) {
        return modelService.saveDtls(grKnitcostheadRepo, data);
    }

    @Autowired
    GrPaymentchargeRepo grPaymentchargeRepo;

    @Transactional
    public List<GrPaymentcharge> grPaymentchargeList(List<GrPaymentcharge> data) {
        return modelService.saveDtls(grPaymentchargeRepo, data);
    }

    @Autowired
    GrItemRepo grItemRepo;

    @Transactional
    public List<InItem> inItemList(List<InItem> data) {
        return modelService.saveDtls(grItemRepo, data);
    }

    @Autowired
    GrTeamRepo grTeamRepo;

    @Transactional
    public List<GrTeam> grTeamList(List<GrTeam> data) {
        return modelService.saveDtls(grTeamRepo, data);
    }

    @Autowired
    GrProdSmsCompanyRepo grProdSmsCompanyRepo;

    @Transactional
    public List<GrProdSmsCompany> grProdSmsCompanyList(List<GrProdSmsCompany> data) {
        return modelService.saveDtls(grProdSmsCompanyRepo, data);
    }

    @Autowired
    GrCommissionRepo grCommissionRepo;

    @Transactional
    public List<GrCommission> grCommissionList(List<GrCommission> data) {
        return modelService.saveDtls(grCommissionRepo, data);
    }

    @Autowired
    GrBuyerstyleCategoryRepo grBuyerstyleCategoryRepo;

    @Transactional
    public List<GrBuyerstyleCategory> grBuyerstyleCategoryList(List<GrBuyerstyleCategory> data) {
        return modelService.saveDtls(grBuyerstyleCategoryRepo, data);
    }

    @Autowired
    GrProcessRepo grProcessRepo;

    @Transactional
    public List<GrProcess> grProcessList(List<GrProcess> data) {
        return modelService.saveDtls(grProcessRepo, data);
    }

    @Autowired
    GrAdditionalMerchantRepo grAdditionalMerchantRepo;

    @Transactional
    public List<GrAdditionalMerchant> grAdditionalMerchantList(List<GrAdditionalMerchant> data) {
        return modelService.saveDtls(grAdditionalMerchantRepo, data);
    }

    @Autowired
    GrMarkerplanlevelRepo grMarkerplanlevelRepo;

    @Transactional
    public List<GrMarkerplanlevel> grMarkerplanlevelList(List<GrMarkerplanlevel> data) {
        return modelService.saveDtls(grMarkerplanlevelRepo, data);
    }

    @Autowired
    GrGmttypeRepo grGmttypeRepo;

    @Transactional
    public List<GrGmttype> grGmttypeList(List<GrGmttype> data) {
        return modelService.saveDtls(grGmttypeRepo, data);
    }

    @Autowired
    GrPaymenttermRepo grPaymenttermRepo;

    @Transactional
    public List<GrPaymentterm> grPaymenttermList(List<GrPaymentterm> data) {
        return modelService.saveDtls(grPaymenttermRepo, data);
    }

    @Autowired
    GrTenorRepo grTenorRepo;

    @Transactional
    public List<GrTenor> grTenorList(List<GrTenor> data) {
        return modelService.saveDtls(grTenorRepo, data);
    }

    @Autowired
    GrEmbcostheadRepo grEmbcostheadRepo;

    @Transactional
    public List<GrEmbcosthead> grEmbcostheadList(List<GrEmbcosthead> data) {
        return modelService.saveDtls(grEmbcostheadRepo, data);
    }

    @Autowired
    GrPrintcostheadRepo grPrintcostheadRepo;

    @Transactional
    public List<GrPrintcosthead> grPrintcostheadList(List<GrPrintcosthead> data) {
        return modelService.saveDtls(grPrintcostheadRepo, data);
    }

    @Autowired
    GrHourprodRepo grHourprodRepo;

    @Autowired
    GrHourproddtlRepo grHourproddtlRepo;

    @Transactional
    public GrHourprod grHourprodSingle(GrHourprod data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grHourprodRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grHourprodRepo, data);
        }
        if (data.GR_HOURPRODDTL != null) {
            data.GR_HOURPRODDTL = modelService.saveDtls(grHourproddtlRepo, data, data.GR_HOURPRODDTL);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grHourprodRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Autowired
    GrCompositionRepo grCompositionRepo;

    @Transactional
    public List<InComposition> inCompositionList(List<InComposition> data) {
        return modelService.saveDtls(grCompositionRepo, data);
    }

    @Autowired
    GrCostheadBulletinRepo grCostheadBulletinRepo;

    @Transactional
    public List<GrCostheadBulletin> grCostheadBulletinList(List<GrCostheadBulletin> data) {
        return modelService.saveDtls(grCostheadBulletinRepo, data);
    }

    @Autowired
    GrFloorwiseAccHolderRepo grFloorwiseAccHolderRepo;

    @Transactional
    public List<GrFloorwiseAccHolder> grFloorwiseAccHolderList(List<GrFloorwiseAccHolder> data) {
        return modelService.saveDtls(grFloorwiseAccHolderRepo, data);
    }

    @Autowired
    GrEmpskillgradeRepo grEmpskillgradeRepo;

    @Transactional
    public List<GrEmpskillgrade> grEmpskillgradeList(List<GrEmpskillgrade> data) {
        return modelService.saveDtls(grEmpskillgradeRepo, data);
    }

    @Autowired
    GrCutcausegroupRepo grCutcausegroupRepo;

    @Transactional
    public List<GrCutcausegroup> grCutcausegroupList(List<GrCutcausegroup> data) {
        return modelService.saveDtls(grCutcausegroupRepo, data);
    }

    @Autowired
    GrHourRepo grHourRepo;

    @Transactional
    public List<GrHour> grHourList(List<GrHour> data) {
        return modelService.saveDtls(grHourRepo, data);
    }

    @Autowired
    GrProdhourtempRepo grProdhourtempRepo;

    @Autowired
    GrProdhourtempdtlRepo grProdhourtempdtlRepo;

    @Transactional
    public GrProdhourtemp grProdhourtempSingle(GrProdhourtemp data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grProdhourtempRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grProdhourtempRepo, data);
        }
        if (data.GR_PRODHOURTEMPDTL != null) {
            data.GR_PRODHOURTEMPDTL = modelService.saveDtls(grProdhourtempdtlRepo, data, data.GR_PRODHOURTEMPDTL);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grProdhourtempRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Autowired
    GrBblcduedaysRepo grBblcduedaysRepo;

    @Transactional
    public List<GrBblcduedays> grBblcduedaysList(List<GrBblcduedays> data) {
        return modelService.saveDtls(grBblcduedaysRepo, data);
    }

    @Autowired
    GrDhuuserRepo grDhuuserRepo;

    @Autowired
    GrDhubuyerRepo grDhubuyerRepo;

    @Autowired
    GrDhucuttableRepo grDhucuttableRepo;

    @Autowired
    GrDhufloorRepo grDhufloorRepo;

    @Transactional
    public GrDhuuser grDhuuserSingle(GrDhuuser data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grDhuuserRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grDhuuserRepo, data);
        }
        if (data.GR_DHUBUYER != null) {
            data.GR_DHUBUYER = modelService.saveDtls(grDhubuyerRepo, data, data.GR_DHUBUYER);
        }
        if (data.GR_DHUCUTTABLE != null) {
            data.GR_DHUCUTTABLE = modelService.saveDtls(grDhucuttableRepo, data, data.GR_DHUCUTTABLE);
        }
        if (data.GR_DHUFLOOR != null) {
            data.GR_DHUFLOOR = modelService.saveDtls(grDhufloorRepo, data, data.GR_DHUFLOOR);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grDhuuserRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Autowired
    GrDhulineRepo grDhulineRepo;

    @Transactional
    public List<GrDhuline> grDhulineList(List<GrDhuline> data) {
        return modelService.saveDtls(grDhulineRepo, data);
    }

	public Object grCuttableList(List<GrDhucuttable> data) {
		return modelService.saveDtls(grDhucuttableRepo, data);
	}

    //#API_SECTION#
}
