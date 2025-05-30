package com.trustbanc.crudassessment.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;


@Data
@Entity
@Table(name = "customer_account_number")
public class CustomerAccount extends BaseModel {

    @Column(length = 100)
    @JsonProperty("customer_name")
    @NotNull(message = "Name is required")
    private String name;

    @JsonProperty("customer_account_number")
    @Column(name = "customer_account", length = 10)
    private String accountNumber;

    @JsonProperty("customer_address")
    @Column(name = "customer_Address", length = 100)
    private String customerAddress;

    @JsonProperty("customer_email")
    private String customerEmail;

    @NotNull(message = "Phone Number is required")
    @JsonProperty("customer_phone")
    @Column(name = "customer_phone", length = 15)
    private String customerPhone;

    private boolean status=true;

}
