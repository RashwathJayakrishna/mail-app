package com.jktech.mailapp.embeddable;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@Data
public class RecipientRequest {
	
    @NotBlank(message = "Recipient name is required")
    private String name;

    @NotBlank(message = "Recipient email is required")
    @Email(message = "Invalid email address")
    private String email;

}
