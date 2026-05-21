package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrAitPol;
import com.pridesyserp.hr.jpa.entity.HrAitPolDtl;
import com.pridesyserp.hr.jpa.entity.HrElementPolDtl;
import com.pridesyserp.hr.jpa.entity.HrElementPolMst;
import com.pridesyserp.hr.jpa.repo.HrAitPolDtlRepo;
import com.pridesyserp.hr.jpa.repo.HrAitPolRepo;
import com.pridesyserp.hr.jpa.repo.HrElementPolDtlRepo;
import com.pridesyserp.hr.jpa.repo.HrElementPolMstRepo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author rajuan
 */
@Service
public class HR1180Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrElementPolMstRepo masterRepo;

    @Autowired
    HrElementPolDtlRepo hrElementPolDtlRepo;

    @Autowired
    HrAitPolRepo hrAitPolRepo;

    @Autowired
    HrAitPolDtlRepo hrAitPolDtlRepo;

    @Transactional
    public HrElementPolMst save(HrElementPolMst master) {

        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {

            modelService.bindAccessInfoWithNoWhenInsert(master);
            master.ELEMENT_POL_MST_ID = master.pickNo().toString();
            master.LOOKUPDTL_NO = 10970005L;
        }
        master = modelService.save(masterRepo, master);

        // HrElementPolDtl start
        if (master.DTL_LIST != null) {
            for (HrElementPolDtl dtl : master.DTL_LIST) {

                if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {

                    modelService.bindAccessInfoWithNoWhenInsert(dtl);
                    dtl.ELEMENT_POL_MST_NO = master.pickNo();
                    dtl.ELEMENT_POL_DTL_ID = dtl.pickNo().toString();
                    dtl = modelService.save(hrElementPolDtlRepo, dtl);
                } else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {

                    dtl = modelService.save(hrElementPolDtlRepo, dtl);
                } else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
                    hrElementPolDtlRepo.deleteById(dtl.ELEMENT_POL_DTL_NO);
                }
                // HrAitPol start

                if (dtl.DTL_LIST_AIT != null) {
                    for (HrAitPol ait : dtl.DTL_LIST_AIT) {

                        if (ait.SQL_STATE == Model.SQL_STATE_INSERT) {

                            modelService.bindAccessInfoWithNoWhenInsert(ait);
                            ait.ELEMENT_POL_DTL_NO = dtl.pickNo();
                            ait.AIT_POL_ID = ait.pickNo().toString();
                            ait = modelService.save(hrAitPolRepo, ait);

                        } else if (ait.SQL_STATE == Model.SQL_STATE_UPDATE) {

                            ait = modelService.save(hrAitPolRepo, ait);
                        } else if (ait.SQL_STATE == Model.SQL_STATE_DELETE) {
                            hrAitPolRepo.deleteById(ait.AIT_POL_NO);
                        }

                        // HrAitPolDtl start
                        if (ait.AIT_DTL_LIST != null) {
                            for (HrAitPolDtl aitDtl : ait.AIT_DTL_LIST) {

                                if (aitDtl.SQL_STATE == Model.SQL_STATE_INSERT) {

                                    modelService.bindAccessInfoWithNoWhenInsert(aitDtl);
                                    aitDtl.AIT_POL_NO = ait.pickNo();
                                    aitDtl.AIT_POL_DTL_ID = aitDtl.pickNo().toString();
                                    aitDtl = modelService.save(hrAitPolDtlRepo, aitDtl);

                                } else if (aitDtl.SQL_STATE == Model.SQL_STATE_UPDATE) {

                                    aitDtl = modelService.save(hrAitPolDtlRepo, aitDtl);
                                } else if (aitDtl.SQL_STATE == Model.SQL_STATE_DELETE) {
                                    hrAitPolDtlRepo.deleteById(aitDtl.AIT_POL_DTL_NO);
                                }
                            }
                        }
                        // HrAitPolDtl end

                    }
                }

                /// HrAitPol end
            }
        }
        // HrElementPolDtl end

        return master;
    }

    @Transactional
    public boolean removeAitPolDtl(HrAitPolDtl data) {
        hrAitPolDtlRepo.deleteById(data.AIT_POL_DTL_NO);
        return true;
    }

    @Transactional
    public boolean removeAitPol(HrAitPol data) {

        List<HrAitPolDtl> aitPolDtls = hrAitPolDtlRepo.findAllByPolNo(data.AIT_POL_NO);

        if (!aitPolDtls.isEmpty()) {
            for (HrAitPolDtl aitDtl : aitPolDtls) {
                removeAitPolDtl(aitDtl);
            }
        }

        hrAitPolRepo.deleteById(data.AIT_POL_NO);
        return true;
    }

    @Transactional
    public boolean removeElementPolDtl(HrElementPolDtl data) {

        List<HrAitPol> aitPols = hrAitPolRepo.findAllByPolDtlNo(data.ELEMENT_POL_DTL_NO);

        if (!aitPols.isEmpty()) {
            for (HrAitPol aitPol : aitPols) {    
                removeAitPol(aitPol);
            }
            
        }

        hrElementPolDtlRepo.deleteById(data.ELEMENT_POL_DTL_NO);
        return true;
    }

    @Transactional
    public boolean removeElementPolMaster(HrElementPolMst data) {

        List<HrElementPolDtl> elementPolDtls = hrElementPolDtlRepo.findAllPolicies(data.ELEMENT_POL_MST_NO);

        if (!elementPolDtls.isEmpty()) {
            for (HrElementPolDtl elementPolDtl : elementPolDtls) {    
                removeElementPolDtl(elementPolDtl);
            }
            
        }

        masterRepo.deleteById(data.ELEMENT_POL_MST_NO);
        return true;
    }

}
