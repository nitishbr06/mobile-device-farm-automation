
package com.mobilefarm.tests;

import com.mobilefarm.config.DeviceConfig;
import com.mobilefarm.config.DeviceConfigProvider;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DeviceConfigProviderTest {

    @Test(description = "Verify multi-device configuration loading")
    public void verifyMultipleDeviceConfigurations() {

        List<DeviceConfig> devices =
                DeviceConfigProvider.getLocalDeviceConfigs();

        Assert.assertNotNull(
                devices,
                "Device configuration list should not be null."
        );

        Assert.assertTrue(
                devices.size() >= 2,
                "At least two device configurations should be loaded."
        );

        DeviceConfig selectedDevice = devices.get(0);

        Assert.assertEquals(selectedDevice.getDeviceName(), "Samsung Galaxy A06");
        Assert.assertEquals(selectedDevice.getUdid(), "R9ZY70GE8CN");
        Assert.assertEquals(selectedDevice.getSystemPort(), 8200);

        Set<String> deviceUdids = new HashSet<>();
        Set<Integer> systemPorts = new HashSet<>();

        for (DeviceConfig device : devices) {

            Assert.assertNotNull(device.getDeviceName());
            Assert.assertFalse(device.getDeviceName().isBlank());

            Assert.assertNotNull(device.getUdid());
            Assert.assertFalse(device.getUdid().isBlank());

            Assert.assertTrue(
                    deviceUdids.add(device.getUdid()),
                    "Duplicate device UDID found: " + device.getUdid()
            );

            Assert.assertTrue(
                    systemPorts.add(device.getSystemPort()),
                    "Duplicate UiAutomator2 system port found: "
                            + device.getSystemPort()
            );
        }

        System.out.println(
                "Successfully validated " + devices.size()
                        + " device configurations."
        );
        System.out.println("Unique device UDIDs: " + deviceUdids.size());
        System.out.println("Unique system ports: " + systemPorts.size());
    }
    @Test(
            dataProvider = "deviceConfigurations",
            dataProviderClass = DeviceDataProvider.class,
            description = "Verify device configurations are supplied to TestNG"
    )
    public void verifyDeviceConfigurationDataProvider(DeviceConfig device) {

        Assert.assertNotNull(device);
        Assert.assertFalse(device.getDeviceName().isBlank());
        Assert.assertFalse(device.getUdid().isBlank());

        System.out.println(
                "TestNG received device configuration: "
                        + device.getDeviceName()
                        + " | UDID: " + device.getUdid()
                        + " | System Port: " + device.getSystemPort()
        );
    }
    @Test(description = "Verify duplicate device UDIDs are rejected")
    public void verifyDuplicateDeviceUdidsAreRejected() {

        DeviceConfig device1 = new DeviceConfig(
                "Samsung Galaxy A06",
                "DEVICE_001",
                "16",
                "http://127.0.0.1:4723",
                8200
        );

        DeviceConfig device2 = new DeviceConfig(
                "Google Pixel 8",
                "DEVICE_001",
                "14",
                "http://127.0.0.1:4723",
                8201
        );

        Assert.assertThrows(
                IllegalArgumentException.class,
                () -> DeviceConfigProvider.validateUniqueConfigurations(
                        List.of(device1, device2)
                )
        );
    }
    @Test(description = "Verify duplicate system ports are rejected")
    public void verifyDuplicateSystemPortsAreRejected() {

        DeviceConfig device1 = new DeviceConfig(
                "Samsung Galaxy A06",
                "DEVICE_001",
                "16",
                "http://127.0.0.1:4723",
                8200
        );

        DeviceConfig device2 = new DeviceConfig(
                "Google Pixel 8",
                "DEVICE_002",
                "14",
                "http://127.0.0.1:4723",
                8200
        );

        Assert.assertThrows(
                IllegalArgumentException.class,
                () -> DeviceConfigProvider.validateUniqueConfigurations(
                        List.of(device1, device2)
                )
        );
    }
}