
package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InFaAsset;
import com.pridesyserp.in.jpa.entity.InFaAssetdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan on 24th Feb 2025
 */

@Repository
public interface InFaAssetRepo extends JpaRepository<InFaAsset, Long> {

}
