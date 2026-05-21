/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.QJournalDtls;
import com.pridesyserp.ac.model.QJournalSetup;
import com.pridesyserp.ac.model.Voucher;
import com.pridesyserp.ac.model.VoucherDtl;

import java.sql.Date;

import java.util.Map;
import org.springframework.stereotype.Repository;

/**
 *
 * @author pridesys
 */
@Repository
public interface AC1051Dao extends BaseDao {
	
	void checkInvoiceDuplicate(QJournalSetup setup, QJournalDtls dtl);

	QJournalSetup saveQJournalSetup(QJournalSetup qJournalSetup);

	QJournalDtls saveQJournalDtls(QJournalDtls qJType);

	Map createAutoVoucher(Long qjNo, Date postDate, Long vtypeNo, String desc, Long vBaNo, Long empNo, Long companyNo);

	String qJournalDelete(String qjNo);
}
