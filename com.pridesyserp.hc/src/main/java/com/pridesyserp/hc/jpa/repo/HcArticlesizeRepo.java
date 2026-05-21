package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.PrArticlesize;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcArticlesizeRepo extends JpaRepository<PrArticlesize, Long> {

}