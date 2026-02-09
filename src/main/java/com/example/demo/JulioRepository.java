package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface JulioRepository extends JpaRepository<Julio, Long>, JpaSpecificationExecutor<Julio> {
}
