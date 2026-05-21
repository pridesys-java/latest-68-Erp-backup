package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcStickerMst;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcStickerMstRepo extends JpaRepository<HcStickerMst, Long> {

}