package org.airlineApp.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Passenger {
    private Long id;
    private String nif;
    private String name;
    private String surname;

}
