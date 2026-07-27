package com.learn.soap_prototype.controller;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.bank.account.schema.AccountStatusEnum;
import com.bank.account.schema.AccountType;
import com.bank.account.schema.GetAccountDetailsRequest;
import com.bank.account.schema.GetAccountDetailsResponse;
import com.bank.cif.schema.CreateCIFRequest;
import com.bank.cif.schema.CreateCIFResponse;
import com.learn.soap_prototype.service.CifService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Endpoint
@RequiredArgsConstructor
@Slf4j
public class CIFController {
	// should be the same with targetNamespace in our XSD
	private static final String NAMESPACE_URI = "http://bank.com";
	
	private final CifService cifService;
	
	@PayloadRoot(namespace = NAMESPACE_URI+"/cif", localPart = "CreateCIFRequest")
	@ResponsePayload
	public CreateCIFResponse createCIF(@RequestPayload CreateCIFRequest request) {
		log.info("Accept CIF Request for: {}",request.getFirstName());
		
        return cifService.createCif(request);
	}
	
	@PayloadRoot(namespace = NAMESPACE_URI+"/account", localPart = "GetAccountDetailsRequest")
	@ResponsePayload
	public GetAccountDetailsResponse createAccount(@RequestPayload GetAccountDetailsRequest request) {
		log.info("Accept ACCOUNT Request for acountNumber: {}",request.getAccountNumber());
		
        GetAccountDetailsResponse response = new GetAccountDetailsResponse();
        AccountType accountType = new AccountType();
        accountType.setAccountName("test");
        accountType.setAccountNumber(request.getAccountNumber());
        accountType.setAccountStatus(AccountStatusEnum.ACTIVE);
        accountType.setCIFNumber("CIF-TESTING");
        
        response.setStatus("SUCCESS");
        response.setAccountDetails(accountType);
        return response;
	}
}
