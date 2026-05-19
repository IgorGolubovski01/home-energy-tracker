package com.energy.ingestion_service.service;

import com.energy.ingestion_service.dto.EnergyUsageDto;
import kafka.event.EnergyUsageEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class IngestionService {

    private final KafkaTemplate<String, EnergyUsageEvent> kafkaTemplate;


    public void ingestEnergyUsage(EnergyUsageDto input) {
        EnergyUsageEvent event = EnergyUsageEvent.builder()
                .deviceId(input.deviceId())
                .energyConsumed((input.energyConsumed()))
                .timestamp(input.timestamp())
                .build();
        kafkaTemplate.send("energy_usage", event);
        log.info("Ingested Energy Usage Event: {}", event);
    }
}
