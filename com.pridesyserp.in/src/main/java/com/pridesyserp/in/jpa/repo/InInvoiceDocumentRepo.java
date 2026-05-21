package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InInvoiceDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InInvoiceDocumentRepo extends JpaRepository<InInvoiceDocument, Long> {
}