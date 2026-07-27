package com.learn.soap_prototype.mapper;

import java.time.ZoneId;
import java.util.GregorianCalendar;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;

import org.springframework.stereotype.Component;

import com.bank.cif.schema.CreateCIFResponse;
import com.learn.soap_prototype.entity.Cif;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class CifMapper {
	
	public CreateCIFResponse mapToCIFResponse(Cif cif) {
		CreateCIFResponse cifResponse = new CreateCIFResponse();
		cifResponse.setCIFId(cif.getCifId());
		try {
			cifResponse.setCreationDate(
					DatatypeFactory.newInstance()
			            .newXMLGregorianCalendar(GregorianCalendar.from(
			                cif.getCreatedAt().atZone(ZoneId.systemDefault())
			            )));
		} catch (DatatypeConfigurationException e) {
			log.error("error because {}", e.getMessage(),e);
			throw new RuntimeException("Error converting date");
		}
		cifResponse.setStatus(cif.getStatus());
		return cifResponse;
	}
}
