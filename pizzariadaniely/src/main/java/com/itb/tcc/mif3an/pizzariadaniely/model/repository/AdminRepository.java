package com.itb.tcc.mif3an.pizzariadaniely.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.itb.tcc.mif3an.pizzariadaniely.model.entity.Admin;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {
}
