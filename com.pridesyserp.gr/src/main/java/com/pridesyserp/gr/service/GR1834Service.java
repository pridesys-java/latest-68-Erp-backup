/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.gr.dao.GR1834Dao;
import com.pridesyserp.gr.jpa.entity.GrDocnameSetup;
import com.pridesyserp.gr.jpa.entity.GrPiDiscount;
import com.pridesyserp.gr.jpa.entity.GrSuppdoc;
import com.pridesyserp.gr.jpa.entity.GrSuppdocAttach;
import com.pridesyserp.gr.jpa.entity.GrSuppinvoice;
import com.pridesyserp.gr.jpa.entity.GrSuppinvoicedtl;
import com.pridesyserp.gr.jpa.repo.GrDocnameSetupRepo;
import com.pridesyserp.gr.jpa.repo.GrPiDiscountRepo;
import com.pridesyserp.gr.jpa.repo.GrSuppdocAttachRepo;
import com.pridesyserp.gr.jpa.repo.GrSuppdocRepo;
import com.pridesyserp.gr.jpa.repo.GrSuppinvoiceRepo;
import com.pridesyserp.gr.jpa.repo.GrSuppinvoicedtlRepo;
import com.pridesyserp.gr.jpa.repo.GrSuppinvoicemrrRepo;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class GR1834Service {

	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	GrSuppdocRepo masterRepo;

	@Autowired
	GrSuppdocAttachRepo suppdocAttachRepo;

	@Autowired
	GrSuppinvoiceRepo suppinvoiceRepo;

	@Autowired
	GrSuppinvoicedtlRepo dtlsuppinvoiceRepo;

	@Autowired
	GrPiDiscountRepo piDiscountRepo;

	@Autowired
	GrSuppinvoicemrrRepo suppinvoicemrrRepo;

	@Autowired
	GrDocnameSetupRepo docnameSetupRepo;

	@Autowired
	GR1834Dao dao;

	@Autowired
	KeyDao keyDao;

	@Transactional
	public GrSuppdoc saveSupDoc(GrSuppdoc master) {

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {

			master.SUPPDOC_ID = keyDao.getId("GR_SUPPDOC", "SUPPDOC_ID", null, master.DOC_RCV_DATE, "GR_1834", null);
		}

		modelService.bindAccessInfoWithNoWhenInsert(master);
		master = modelService.save(masterRepo, master);
		DateFormat formatter = new SimpleDateFormat("dd/MM/yy");
		String keyDate = formatter.format(master.DOC_RCV_DATE);
		master.DOC_LISTS = master.SUPPDOC_ID + " " + "(" + keyDate + ")";
		if (master.DTL_LIST_SUPPINVOICE != null) {

			master.DTL_LIST_SUPPINVOICE = modelService.saveDtls(suppinvoiceRepo, master, master.DTL_LIST_SUPPINVOICE);

			for (GrSuppinvoice invoice : master.DTL_LIST_SUPPINVOICE) {

				if (invoice.DTL_LIST != null) {

					modelService.bindAccessInfoWithNoWhenInsert(invoice);
					// invoice = modelService.save(dtlsuppinvoiceRepo, invoice);
					invoice.DTL_LIST = modelService.saveDtls(dtlsuppinvoiceRepo, invoice, invoice.DTL_LIST);

					for (GrSuppinvoicedtl dtlInvoice : invoice.DTL_LIST) {
						if (dtlInvoice.DTL_LIST_PI_DISCOUNT != null) {
							dtlInvoice.DTL_LIST_PI_DISCOUNT = modelService.saveDtls(piDiscountRepo, dtlInvoice,
									dtlInvoice.DTL_LIST_PI_DISCOUNT);

						}
						if (dtlInvoice.DTL_LIST_SUPPINVOICEMRR != null) {
							dtlInvoice.DTL_LIST_SUPPINVOICEMRR = modelService.saveDtls(suppinvoicemrrRepo, dtlInvoice,
									dtlInvoice.DTL_LIST_SUPPINVOICEMRR);

						}

					}

				}

			}

			if (master.DTL_LIST_SUPPDOC_ATTACH != null) {

				master.DTL_LIST_SUPPDOC_ATTACH = modelService.saveDtls(suppdocAttachRepo, master,
						master.DTL_LIST_SUPPDOC_ATTACH);
			}

		}
		return master;
	}

	@Transactional
	public boolean deleteWBysupDocNo(Long supDocNo) {
		suppinvoicemrrRepo.delete(supDocNo);
		piDiscountRepo.delete(supDocNo);
		dtlsuppinvoiceRepo.delete(supDocNo);
		suppinvoiceRepo.delete(supDocNo);
		suppdocAttachRepo.delete(supDocNo);
		masterRepo.deleteById(supDocNo);
		return true;
		// SUPPDOC_NO
	}

	@Transactional
	public boolean deleteBySuppInvoiceNo(Long supInvoiceNo) {
		suppinvoicemrrRepo.deleteBySuppInvoiceNo(supInvoiceNo);
		piDiscountRepo.deleteBySuppInvoiceNo(supInvoiceNo);
		dtlsuppinvoiceRepo.deleteBySuppInvoiceNo(supInvoiceNo);
		suppinvoiceRepo.deleteById(supInvoiceNo);
		return true;
		// SUPPINVOICE_NO
	}

	@Transactional
	public boolean deleteByDtlSuppInvoiceNo(Long supInvoiceNo) {
		suppinvoicemrrRepo.deleteBySuppInvoiceNo(supInvoiceNo);
		piDiscountRepo.deleteBySuppInvoiceNo(supInvoiceNo);

		dtlsuppinvoiceRepo.deleteById(supInvoiceNo);
		return true;
		// SUPPINVOICEDTL_NO
	}

	@Transactional
	public List<GrSuppdocAttach> saveSuppdocAttach(List<GrSuppdocAttach> masterList) {

		return modelService.saveDtls(suppdocAttachRepo, masterList);
	}

	@Transactional
	public List<GrPiDiscount> savePiDiscount(List<GrPiDiscount> masterList) {

		return modelService.saveDtls(piDiscountRepo, masterList);
	}

	@Transactional
	public List<GrDocnameSetup> saveSetup(List<GrDocnameSetup> masterList) {

		return modelService.saveDtls(docnameSetupRepo, masterList);
	}

	@Transactional
	public Map savePostVoucher(GrSuppdoc master) {
		Map result = dao.savePostVoucher(master);
		return result;

	}

	@Transactional
	public Map procPSuppDocStatus(GrSuppdoc master) {

		Map result = dao.procPSuppDocStatus(master);
		return result;

	}

}
