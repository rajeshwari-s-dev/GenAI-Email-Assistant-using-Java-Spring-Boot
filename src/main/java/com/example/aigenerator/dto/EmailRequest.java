
package com.example.aigenerator.dto;

import lombok.Data;

@Data
public class EmailRequest {

	private String emailType;
	private String tone;
	private String purpose;
	private int days;
}
