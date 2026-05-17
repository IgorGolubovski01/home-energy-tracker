package com.energy.device_service.service;

import com.energy.device_service.dto.DeviceDto;
import com.energy.device_service.entity.Device;
import com.energy.device_service.exception.DeviceNotFoundException;
import com.energy.device_service.repository.DeviceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeviceService {

    private final DeviceRepository deviceRepository;

    private DeviceDto mapToDto(Device device) {
        DeviceDto dto = new DeviceDto();
        dto.setId(device.getId());
        dto.setName(device.getName());
        dto.setType(device.getType());
        dto.setLocation(device.getLocation());
        dto.setUserId(device.getUserId());
        return dto;
    }

    public DeviceDto getDeviceById(Long id){
        Device device = deviceRepository.findById(id)
                .orElseThrow(() -> new DeviceNotFoundException("Device not found with id: " + id));
        return mapToDto(device);
    }

    public DeviceDto createDevice(DeviceDto request) {
        Device device = Device.builder()
                .name(request.getName())
                .type(request.getType())
                .location(request.getLocation())
                .userId(request.getUserId())
                .build();

        final Device savedDevice = deviceRepository.save(device);
        return mapToDto(savedDevice);
    }

    public DeviceDto updateDevice(Long id, DeviceDto request) {
        Device device = deviceRepository.findById(id)
                .orElseThrow(() -> new DeviceNotFoundException("Device not found with id: " + id));

        device.setName(request.getName());
        device.setType(request.getType());
        device.setLocation(request.getLocation());
        device.setUserId(request.getUserId());

        final Device updated = deviceRepository.save(device);
        return mapToDto(updated);
    }

    public void deleteDevice(Long id) {
        if(!deviceRepository.existsById(id))
            throw new DeviceNotFoundException("Device not found with id: " + id);
        deviceRepository.deleteById(id);
    }
}
