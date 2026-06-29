package org.northernarc.springdata.dto;


import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CustomerRequestDTO {
    @NotBlank(message = "Customer name cannot be empty")
    private String customerName;
    @Column(unique = true)
    @NotBlank(message = "Customer mail cannot be empty")
    private String email;
}
