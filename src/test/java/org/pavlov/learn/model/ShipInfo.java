package org.pavlov.learn.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ShipInfo {
    private String firstName;
    private String lastName;
    private String zip;

}
