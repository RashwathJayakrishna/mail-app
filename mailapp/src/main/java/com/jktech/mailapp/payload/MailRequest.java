package com.jktech.mailapp.payload;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.jktech.mailapp.embeddable.RecipientRequest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MailRequest {

	 @NotEmpty(message = "Recipients are required")
	    @Valid
	    private List<RecipientRequest> recipients;

	    @NotBlank(message = "Subject is required")
	    private String subject;

	    @NotBlank(message = "Content is required")
	    private String content;

	   
	    private MultipartFile file;
}
