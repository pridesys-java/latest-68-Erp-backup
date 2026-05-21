package com.pridesyserp.kn.service;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.kn.jpa.entity.GrAdditionalMerchant;
import com.pridesyserp.kn.jpa.entity.GrAllowBookcompany;
import com.pridesyserp.kn.jpa.entity.GrBblcduedays;
import com.pridesyserp.kn.jpa.entity.GrBuyerstyleCategory;
import com.pridesyserp.kn.jpa.entity.GrCentralplanner;
import com.pridesyserp.kn.jpa.entity.GrCommission;
import com.pridesyserp.kn.jpa.entity.GrConsumptionrate;
import com.pridesyserp.kn.jpa.entity.GrCosthead;
import com.pridesyserp.kn.jpa.entity.GrCostheadBulletin;
import com.pridesyserp.kn.jpa.entity.GrCountry;
import com.pridesyserp.kn.jpa.entity.GrCutcausegroup;
import com.pridesyserp.kn.jpa.entity.GrCuttingtable;
import com.pridesyserp.kn.jpa.entity.GrDhucuttable;
import com.pridesyserp.kn.jpa.entity.GrDhuline;
import com.pridesyserp.kn.jpa.entity.GrDhuuser;
import com.pridesyserp.kn.jpa.entity.GrEmbcosthead;
import com.pridesyserp.kn.jpa.entity.GrEmpskillgrade;
import com.pridesyserp.kn.jpa.entity.GrFixedcost;
import com.pridesyserp.kn.jpa.entity.GrFloorwiseAccHolder;
import com.pridesyserp.kn.jpa.entity.GrGmttype;
import com.pridesyserp.kn.jpa.entity.GrHour;
import com.pridesyserp.kn.jpa.entity.GrHourprod;
import com.pridesyserp.kn.jpa.entity.GrInstructionlist;
import com.pridesyserp.kn.jpa.entity.GrKnitcosthead;
import com.pridesyserp.kn.jpa.entity.GrMarkerplanlevel;
import com.pridesyserp.kn.jpa.entity.GrMerchantOrdersourcetype;
import com.pridesyserp.kn.jpa.entity.GrPaymentcharge;
import com.pridesyserp.kn.jpa.entity.GrPaymentterm;
import com.pridesyserp.kn.jpa.entity.GrPiecerateperiod;
import com.pridesyserp.kn.jpa.entity.GrPort;
import com.pridesyserp.kn.jpa.entity.GrPrintcosthead;
import com.pridesyserp.kn.jpa.entity.GrProcess;
import com.pridesyserp.kn.jpa.entity.GrProdSmsCompany;
import com.pridesyserp.kn.jpa.entity.GrProdhourtemp;
import com.pridesyserp.kn.jpa.entity.GrRejectcause;
import com.pridesyserp.kn.jpa.entity.GrTeam;
import com.pridesyserp.kn.jpa.entity.GrTenor;
import com.pridesyserp.kn.jpa.entity.GrUomrelation;
import com.pridesyserp.kn.jpa.entity.GrUsedplace;
import com.pridesyserp.kn.jpa.entity.InComposition;
import com.pridesyserp.kn.jpa.entity.InItem;
import com.pridesyserp.kn.jpa.entity.KnArtworktype;
import com.pridesyserp.kn.jpa.repo.KnAdditionalMerchantRepo;
import com.pridesyserp.kn.jpa.repo.KnAllowBookcompanyRepo;
import com.pridesyserp.kn.jpa.repo.KnArtworksubtypeRepo;
import com.pridesyserp.kn.jpa.repo.KnArtworktypeRepo;
import com.pridesyserp.kn.jpa.repo.KnArtworktypebuRepo;
import com.pridesyserp.kn.jpa.repo.KnArtworkuserRepo;
import com.pridesyserp.kn.jpa.repo.KnBblcduedaysRepo;
import com.pridesyserp.kn.jpa.repo.KnBuyerstyleCategoryRepo;
import com.pridesyserp.kn.jpa.repo.KnCentralplannerRepo;
import com.pridesyserp.kn.jpa.repo.KnCommissionRepo;
import com.pridesyserp.kn.jpa.repo.KnCompositionRepo;
import com.pridesyserp.kn.jpa.repo.KnConsumptionrateRepo;
import com.pridesyserp.kn.jpa.repo.KnCostheadBulletinRepo;
import com.pridesyserp.kn.jpa.repo.KnCostheadRepo;
import com.pridesyserp.kn.jpa.repo.KnCountryRepo;
import com.pridesyserp.kn.jpa.repo.KnCutcausegroupRepo;
import com.pridesyserp.kn.jpa.repo.KnCuttingtableRepo;
import com.pridesyserp.kn.jpa.repo.KnDhubuyerRepo;
import com.pridesyserp.kn.jpa.repo.KnDhucuttableRepo;
import com.pridesyserp.kn.jpa.repo.KnDhufloorRepo;
import com.pridesyserp.kn.jpa.repo.KnDhulineRepo;
import com.pridesyserp.kn.jpa.repo.KnDhuuserRepo;
import com.pridesyserp.kn.jpa.repo.KnEmbcostheadRepo;
import com.pridesyserp.kn.jpa.repo.KnEmpskillgradeRepo;
import com.pridesyserp.kn.jpa.repo.KnFixedcostRepo;
import com.pridesyserp.kn.jpa.repo.KnFloorwiseAccHolderRepo;
import com.pridesyserp.kn.jpa.repo.KnGmttypeRepo;
import com.pridesyserp.kn.jpa.repo.KnHourRepo;
import com.pridesyserp.kn.jpa.repo.KnHourprodRepo;
import com.pridesyserp.kn.jpa.repo.KnHourproddtlRepo;
import com.pridesyserp.kn.jpa.repo.KnInstructionlistRepo;
import com.pridesyserp.kn.jpa.repo.KnItemRepo;
import com.pridesyserp.kn.jpa.repo.KnKnitcostheadRepo;
import com.pridesyserp.kn.jpa.repo.KnLayermanlistRepo;
import com.pridesyserp.kn.jpa.repo.KnMarkerplanlevelRepo;
import com.pridesyserp.kn.jpa.repo.KnMerchantOrdersourcetypeRepo;
import com.pridesyserp.kn.jpa.repo.KnPaymentchargeRepo;
import com.pridesyserp.kn.jpa.repo.KnPaymenttermRepo;
import com.pridesyserp.kn.jpa.repo.KnPiecerateperiodRepo;
import com.pridesyserp.kn.jpa.repo.KnPortRepo;
import com.pridesyserp.kn.jpa.repo.KnPrintcostheadRepo;
import com.pridesyserp.kn.jpa.repo.KnProcessRepo;
import com.pridesyserp.kn.jpa.repo.KnProdSmsCompanyRepo;
import com.pridesyserp.kn.jpa.repo.KnProdhourtempRepo;
import com.pridesyserp.kn.jpa.repo.KnProdhourtempdtlRepo;
import com.pridesyserp.kn.jpa.repo.KnRejectcauseRepo;
import com.pridesyserp.kn.jpa.repo.KnTeamRepo;
import com.pridesyserp.kn.jpa.repo.KnTenorRepo;
import com.pridesyserp.kn.jpa.repo.KnUomrelationRepo;
import com.pridesyserp.kn.jpa.repo.KnUsedplaceRepo;

@Service
public class KN1033Service {

	@Autowired
    ModelService modelService;

    @Autowired
    KnPortRepo knPortRepo;

    @Autowired
    KnRejectcauseRepo knRejectcauseRepo;

    @Autowired
    KnPiecerateperiodRepo knPiecerateperiodRepo;

    @Autowired
    KnCountryRepo knCountryRepo;

    @Autowired
    KnUsedplaceRepo knUsedplaceRepo;

    @Autowired
    KnArtworktypeRepo knArtworktypeRepo;

    @Autowired
    KnArtworkuserRepo knArtworkuserRepo;

    @Autowired
    KnArtworktypebuRepo knArtworktypebuRepo;

    @Autowired
    KnArtworksubtypeRepo knArtworksubtypeRepo;

    @Transactional
    public List<GrPort> knPortList(List<GrPort> data) {
        return modelService.saveDtls(knPortRepo, data);
    }

    @Transactional
    public List<GrRejectcause> knRejectcauseList(List<GrRejectcause> data) {
        return modelService.saveDtls(knRejectcauseRepo, data);
    }

    @Transactional
    public List<GrPiecerateperiod> knPiecerateperiodList(List<GrPiecerateperiod> data) {
        return modelService.saveDtls(knPiecerateperiodRepo, data);
    }

    @Transactional
    public List<GrCountry> knCountryList(List<GrCountry> data) {
        return modelService.saveDtls(knCountryRepo, data);
    }

    @Transactional
    public List<GrUsedplace> knUsedplaceList(List<GrUsedplace> data) {
        return modelService.saveDtls(knUsedplaceRepo, data);
    }

    @Transactional
    public KnArtworktype knArtworktypeSingle(KnArtworktype data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(knArtworktypeRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(knArtworktypeRepo, data);
        }
        if (data.KN_ARTWORKUSER != null) {
            data.KN_ARTWORKUSER = modelService.saveDtls(knArtworkuserRepo, data, data.KN_ARTWORKUSER);
        }
        if (data.KN_ARTWORKTYPEBU != null) {
            data.KN_ARTWORKTYPEBU = modelService.saveDtls(knArtworktypebuRepo, data, data.KN_ARTWORKTYPEBU);
        }
        if (data.KN_ARTWORKSUBTYPE != null) {
            data.KN_ARTWORKSUBTYPE = modelService.saveDtls(knArtworksubtypeRepo, data, data.KN_ARTWORKSUBTYPE);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            knArtworktypeRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Autowired
    KnCentralplannerRepo knCentralplannerRepo;

    @Transactional
    public List<GrCentralplanner> knCentralplannerList(List<GrCentralplanner> data) {
        return modelService.saveDtls(knCentralplannerRepo, data);
    }

    @Autowired
    KnCostheadRepo knCostheadRepo;

    @Transactional
    public List<GrCosthead> knCostheadList(List<GrCosthead> data) {
        return modelService.saveDtls(knCostheadRepo, data);
    }

    @Autowired
    KnAllowBookcompanyRepo knAllowBookcompanyRepo;

    @Transactional
    public List<GrAllowBookcompany> knAllowBookcompanyList(List<GrAllowBookcompany> data) {
        return modelService.saveDtls(knAllowBookcompanyRepo, data);
    }

    @Autowired
    KnMerchantOrdersourcetypeRepo knMerchantOrdersourcetypeRepo;

    @Transactional
    public List<GrMerchantOrdersourcetype> knMerchantOrdersourcetypeList(List<GrMerchantOrdersourcetype> data) {
        return modelService.saveDtls(knMerchantOrdersourcetypeRepo, data);
    }

    @Autowired
    KnConsumptionrateRepo knConsumptionrateRepo;

    @Transactional
    public List<GrConsumptionrate> knConsumptionrateList(List<GrConsumptionrate> data) {
        return modelService.saveDtls(knConsumptionrateRepo, data);
    }

    @Autowired
    KnCuttingtableRepo knCuttingtableRepo;

    @Autowired
    KnLayermanlistRepo knLayermanlistRepo;

    @Transactional
    public GrCuttingtable knCuttingtableSingle(GrCuttingtable data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(knCuttingtableRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(knCuttingtableRepo, data);
        }
        if (data.GR_LAYERMANLIST != null) {
            data.GR_LAYERMANLIST = modelService.saveDtls(knLayermanlistRepo, data, data.GR_LAYERMANLIST);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            knCuttingtableRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Autowired
    KnUomrelationRepo knUomrelationRepo;

    @Transactional
    public List<GrUomrelation> knUomrelationList(List<GrUomrelation> data) {
        return modelService.saveDtls(knUomrelationRepo, data);
    }

    @Autowired
    KnInstructionlistRepo knInstructionlistRepo;

    @Transactional
    public List<GrInstructionlist> knInstructionlistList(List<GrInstructionlist> data) {
        return modelService.saveDtls(knInstructionlistRepo, data);
    }

    @Autowired
    KnFixedcostRepo knFixedcostRepo;

    @Transactional
    public List<GrFixedcost> knFixedcostList(List<GrFixedcost> data) {
        return modelService.saveDtls(knFixedcostRepo, data);
    }

    @Autowired
    KnKnitcostheadRepo knKnitcostheadRepo;

    @Transactional
    public List<GrKnitcosthead> knKnitcostheadList(List<GrKnitcosthead> data) {
        return modelService.saveDtls(knKnitcostheadRepo, data);
    }

    @Autowired
    KnPaymentchargeRepo knPaymentchargeRepo;

    @Transactional
    public List<GrPaymentcharge> knPaymentchargeList(List<GrPaymentcharge> data) {
        return modelService.saveDtls(knPaymentchargeRepo, data);
    }

    @Autowired
    KnItemRepo knItemRepo;

    @Transactional
    public List<InItem> inItemList(List<InItem> data) {
        return modelService.saveDtls(knItemRepo, data);
    }

    @Autowired
    KnTeamRepo knTeamRepo;

    @Transactional
    public List<GrTeam> knTeamList(List<GrTeam> data) {
        return modelService.saveDtls(knTeamRepo, data);
    }

    @Autowired
    KnProdSmsCompanyRepo knProdSmsCompanyRepo;

    @Transactional
    public List<GrProdSmsCompany> knProdSmsCompanyList(List<GrProdSmsCompany> data) {
        return modelService.saveDtls(knProdSmsCompanyRepo, data);
    }

    @Autowired
    KnCommissionRepo knCommissionRepo;

    @Transactional
    public List<GrCommission> knCommissionList(List<GrCommission> data) {
        return modelService.saveDtls(knCommissionRepo, data);
    }

    @Autowired
    KnBuyerstyleCategoryRepo knBuyerstyleCategoryRepo;

    @Transactional
    public List<GrBuyerstyleCategory> knBuyerstyleCategoryList(List<GrBuyerstyleCategory> data) {
        return modelService.saveDtls(knBuyerstyleCategoryRepo, data);
    }

    @Autowired
    KnProcessRepo knProcessRepo;

    @Transactional
    public List<GrProcess> knProcessList(List<GrProcess> data) {
        return modelService.saveDtls(knProcessRepo, data);
    }

    @Autowired
    KnAdditionalMerchantRepo knAdditionalMerchantRepo;

    @Transactional
    public List<GrAdditionalMerchant> knAdditionalMerchantList(List<GrAdditionalMerchant> data) {
        return modelService.saveDtls(knAdditionalMerchantRepo, data);
    }

    @Autowired
    KnMarkerplanlevelRepo knMarkerplanlevelRepo;

    @Transactional
    public List<GrMarkerplanlevel> knMarkerplanlevelList(List<GrMarkerplanlevel> data) {
        return modelService.saveDtls(knMarkerplanlevelRepo, data);
    }

    @Autowired
    KnGmttypeRepo knGmttypeRepo;

    @Transactional
    public List<GrGmttype> knGmttypeList(List<GrGmttype> data) {
        return modelService.saveDtls(knGmttypeRepo, data);
    }

    @Autowired
    KnPaymenttermRepo knPaymenttermRepo;

    @Transactional
    public List<GrPaymentterm> knPaymenttermList(List<GrPaymentterm> data) {
        return modelService.saveDtls(knPaymenttermRepo, data);
    }

    @Autowired
    KnTenorRepo knTenorRepo;

    @Transactional
    public List<GrTenor> knTenorList(List<GrTenor> data) {
        return modelService.saveDtls(knTenorRepo, data);
    }

    @Autowired
    KnEmbcostheadRepo knEmbcostheadRepo;

    @Transactional
    public List<GrEmbcosthead> knEmbcostheadList(List<GrEmbcosthead> data) {
        return modelService.saveDtls(knEmbcostheadRepo, data);
    }

    @Autowired
    KnPrintcostheadRepo knPrintcostheadRepo;

    @Transactional
    public List<GrPrintcosthead> knPrintcostheadList(List<GrPrintcosthead> data) {
        return modelService.saveDtls(knPrintcostheadRepo, data);
    }

    @Autowired
    KnHourprodRepo knHourprodRepo;

    @Autowired
    KnHourproddtlRepo knHourproddtlRepo;

    @Transactional
    public GrHourprod knHourprodSingle(GrHourprod data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(knHourprodRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(knHourprodRepo, data);
        }
        if (data.GR_HOURPRODDTL != null) {
            data.GR_HOURPRODDTL = modelService.saveDtls(knHourproddtlRepo, data, data.GR_HOURPRODDTL);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            knHourprodRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Autowired
    KnCompositionRepo knCompositionRepo;

    @Transactional
    public List<InComposition> inCompositionList(List<InComposition> data) {
        return modelService.saveDtls(knCompositionRepo, data);
    }

    @Autowired
    KnCostheadBulletinRepo knCostheadBulletinRepo;

    @Transactional
    public List<GrCostheadBulletin> knCostheadBulletinList(List<GrCostheadBulletin> data) {
        return modelService.saveDtls(knCostheadBulletinRepo, data);
    }

    @Autowired
    KnFloorwiseAccHolderRepo knFloorwiseAccHolderRepo;

    @Transactional
    public List<GrFloorwiseAccHolder> knFloorwiseAccHolderList(List<GrFloorwiseAccHolder> data) {
        return modelService.saveDtls(knFloorwiseAccHolderRepo, data);
    }

    @Autowired
    KnEmpskillgradeRepo knEmpskillgradeRepo;

    @Transactional
    public List<GrEmpskillgrade> knEmpskillgradeList(List<GrEmpskillgrade> data) {
        return modelService.saveDtls(knEmpskillgradeRepo, data);
    }

    @Autowired
    KnCutcausegroupRepo knCutcausegroupRepo;

    @Transactional
    public List<GrCutcausegroup> knCutcausegroupList(List<GrCutcausegroup> data) {
        return modelService.saveDtls(knCutcausegroupRepo, data);
    }

    @Autowired
    KnHourRepo knHourRepo;

    @Transactional
    public List<GrHour> knHourList(List<GrHour> data) {
        return modelService.saveDtls(knHourRepo, data);
    }

    @Autowired
    KnProdhourtempRepo knProdhourtempRepo;

    @Autowired
    KnProdhourtempdtlRepo knProdhourtempdtlRepo;

    @Transactional
    public GrProdhourtemp knProdhourtempSingle(GrProdhourtemp data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(knProdhourtempRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(knProdhourtempRepo, data);
        }
        if (data.GR_PRODHOURTEMPDTL != null) {
            data.GR_PRODHOURTEMPDTL = modelService.saveDtls(knProdhourtempdtlRepo, data, data.GR_PRODHOURTEMPDTL);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            knProdhourtempRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Autowired
    KnBblcduedaysRepo knBblcduedaysRepo;

    @Transactional
    public List<GrBblcduedays> knBblcduedaysList(List<GrBblcduedays> data) {
        return modelService.saveDtls(knBblcduedaysRepo, data);
    }

    @Autowired
    KnDhuuserRepo knDhuuserRepo;

    @Autowired
    KnDhubuyerRepo knDhubuyerRepo;

    @Autowired
    KnDhucuttableRepo knDhucuttableRepo;

    @Autowired
    KnDhufloorRepo knDhufloorRepo;

    @Transactional
    public GrDhuuser knDhuuserSingle(GrDhuuser data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(knDhuuserRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(knDhuuserRepo, data);
        }
        if (data.GR_DHUBUYER != null) {
            data.GR_DHUBUYER = modelService.saveDtls(knDhubuyerRepo, data, data.GR_DHUBUYER);
        }
        if (data.GR_DHUCUTTABLE != null) {
            data.GR_DHUCUTTABLE = modelService.saveDtls(knDhucuttableRepo, data, data.GR_DHUCUTTABLE);
        }
        if (data.GR_DHUFLOOR != null) {
            data.GR_DHUFLOOR = modelService.saveDtls(knDhufloorRepo, data, data.GR_DHUFLOOR);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            knDhuuserRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Autowired
    KnDhulineRepo grDhulineRepo;

    @Transactional
    public List<GrDhuline> knDhulineList(List<GrDhuline> data) {
        return modelService.saveDtls(grDhulineRepo, data);
    }

	public Object knCuttableList(List<GrDhucuttable> data) {
		return modelService.saveDtls(knDhucuttableRepo, data);
	}

    //#API_SECTION#
}
