package com.ex.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto {
	@NotBlank(message = "Name Should not be blank")
	private String name;
	@NotBlank(message = "Adress should not be blank")
	private String adress;
	

}
