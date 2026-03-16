package com.evidencia2.iac.repository;

import com.evidencia2.iac.model.RegistroIAC;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IACRepository extends JpaRepository<RegistroIAC, Long> {
}
