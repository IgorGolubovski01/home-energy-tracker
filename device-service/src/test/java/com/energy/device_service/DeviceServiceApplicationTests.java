package com.energy.device_service;

import com.energy.device_service.entity.Device;
import com.energy.device_service.model.DeviceType;
import com.energy.device_service.repository.DeviceRepository;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@Slf4j
@SpringBootTest
class DeviceServiceApplicationTests {
	@Autowired
	private DeviceRepository deviceRepository;

	public static final int NUMBER_OF_DEVICES = 200;
	public static final int USERS = 10;

	@Test
	void contextLoads() {
	}
	@Disabled
	@Test
	void createDevice() {
		for(int i = 1 ; i <= NUMBER_OF_DEVICES ; i++){
			var device = Device.builder()
					.name("Device " + i)
					.type(DeviceType.values()[ i % DeviceType.values().length ])
					.location("Location " + (( i % 3 ) + 1))
					.userId((long) (( i % USERS ) + 3 ))
					.build();
			deviceRepository.save(device);
		}
		log.info("Device repo has been populated");
	}

}
