package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrHmArticles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface GrHmArticlesRepo extends JpaRepository<GrHmArticles, Long> {
	@Query(value = " SELECT S_GR_HM_ARTICLES.NEXTVAL  FROM DUAL ", nativeQuery = true)
	Long getPrimaryKey();
}