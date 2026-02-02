package com.healthadvisor.repository;

import com.healthadvisor.model.Advice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdviceRepository extends JpaRepository<Advice, Long> {
    Optional<Advice> findByKeywordIgnoreCase(String keyword);
}
