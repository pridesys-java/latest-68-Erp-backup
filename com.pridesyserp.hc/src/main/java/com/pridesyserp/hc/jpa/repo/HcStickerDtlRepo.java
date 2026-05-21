package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcStickerDtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcStickerDtlRepo extends JpaRepository<HcStickerDtl, Long> {

}