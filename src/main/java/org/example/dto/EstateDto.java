package org.example.dto;


import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EstateDto {
    private UUID id;
    private String cadastr;
    private String type;
    private double square;
    private double price;
    private String source;
}