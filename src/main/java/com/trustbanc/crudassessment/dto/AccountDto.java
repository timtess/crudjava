package com.trustbanc.crudassessment.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import javax.persistence.Column;
import javax.validation.constraints.NotNull;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountDto {

        private Long id;
        @JsonProperty("customer_name")
        private String customerName;
        @JsonProperty("customer_account_number")
        private String accountNumber;
        @JsonProperty("customer_address")
        private String customerAddress;
        @JsonProperty("customer_email")
        private String customerEmail;
        @JsonProperty("customer_phone")
        private String customerPhone;
}

