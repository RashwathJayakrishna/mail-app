package com.jktech.mailapp.controller;

import java.io.IOException;
import java.util.Map;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.jktech.mailapp.payload.ApiResponse;
import com.jktech.mailapp.payload.MailRequest;
import com.jktech.mailapp.service.MailService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

import com.fasterxml.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/mail")
@AllArgsConstructor
public class MailController {
	
	
	
	   private final  MailService service;
	
	
	   
	   @PostMapping(value = "/send", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	   public ResponseEntity<ApiResponse<Map<String, String>>>sendMail(
	           @RequestPart("mailRequest") String mailRequest,
	           @RequestPart("file") MultipartFile file) throws IOException {

	       ObjectMapper mapper = new ObjectMapper();
	       MailRequest request = mapper.readValue(mailRequest, MailRequest.class);

	       request.setFile(file);
	       Map<String, String> map=service.sendEmail(request);
	       return ResponseEntity.ok(
	    		   new ApiResponse<>("status", map)
	    		   );
	   }
	   
	   
@GetMapping("/test")
public String test() {
	return "Mail application working";
	
}

}
