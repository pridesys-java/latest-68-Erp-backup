
package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InItemBarcode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan on 24th Feb 2025
 */

@Repository
public interface InItemBarcodeRepo extends JpaRepository<InItemBarcode, Long> {

}
