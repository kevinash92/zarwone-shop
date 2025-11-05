package com.zarwone.customerservice.domain.model;

import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(of = {"id"})
public class Customer {
    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private Address address;
}
