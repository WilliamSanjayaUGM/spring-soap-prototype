package com.learn.soap_prototype.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.bank.cif.schema.CreateCIFRequest;
import com.bank.cif.schema.CreateCIFResponse;
import com.learn.soap_prototype.entity.Cif;
import com.learn.soap_prototype.mapper.CifMapper;
//import com.learn.soap_prototype.repository.CifRepository;
import com.learn.soap_prototype.repository.CifRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CifService {
	
	private final CifRepository cifRepository;
	private final CifMapper cifMapper;
	
	@Transactional
	public CreateCIFResponse createCif(CreateCIFRequest request) {
		cifRepository.findByTaxId(request.getTaxId()).ifPresent(cif -> {
			throw new RuntimeException("CIF already exists for TaxId");
		});
		
		Cif cif = new Cif();
		cif.setCifId(generateCifId());
        cif.setFirstName(request.getFirstName());
        cif.setLastName(request.getLastName());
        cif.setDob(request.getDOB().toGregorianCalendar().toZonedDateTime().toLocalDate());
        cif.setEmail(request.getEmail());
        cif.setAddress(request.getAddress());
        cif.setTaxId(request.getTaxId());
        cif.setStatus("ACTIVE");
        cif.setCreatedAt(LocalDateTime.now());
        
        return cifMapper.mapToCIFResponse(cifRepository.save(cif));
	}
	
	private String generateCifId() {
		return "CIF-" + System.currentTimeMillis(); // for temporary mock
	}
}
