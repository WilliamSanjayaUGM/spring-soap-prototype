package com.learn.soap_prototype.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.learn.soap_prototype.entity.Cif;

@Repository
public interface CifRepository extends JpaRepository<Cif, String>{
	
	 Optional<Cif> findByTaxId(String taxId);
}
