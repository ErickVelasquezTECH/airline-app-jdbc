package org.airlineApp.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Map;

@Data
@AllArgsConstructor
public class Flight {
    private Long id;
    private Long airlineId;
    private Long numberFlight;
    private String origin;
    private String destination;
    private String boardingGate;

}
