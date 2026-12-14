package com.app.ecom.model;


import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity(name = "addresses")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "seq_name1")
    @SequenceGenerator(name = "seq_name1" ,sequenceName = "seq_name1", allocationSize = 50)
    private Long Id;
    private String street;
    private String city;
    private String state;
    private String country;
    private String zipcode;


}
