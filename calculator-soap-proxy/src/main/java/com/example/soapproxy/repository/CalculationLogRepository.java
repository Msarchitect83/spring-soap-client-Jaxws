package com.example.soapproxy.repository;

import com.example.soapproxy.entity.CalculationLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CalculationLogRepository extends JpaRepository<CalculationLog, Long> {
}

