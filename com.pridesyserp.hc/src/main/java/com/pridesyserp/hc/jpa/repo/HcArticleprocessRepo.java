package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.PrArticleprocess;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcArticleprocessRepo extends JpaRepository<PrArticleprocess, Long> {

}