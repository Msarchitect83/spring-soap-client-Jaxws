package com.example.soapproxy.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CalculationLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int inputA;
    private int inputB;
    private int result;

    @Column(length = 8000)
    private String requestXml;

    @Column(length = 8000)
    private String responseXml;
}
