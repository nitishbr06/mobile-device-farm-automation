package com.mobilefarm.tests;

import com.mobilefarm.config.DeviceConfig;
import com.mobilefarm.config.DeviceConfigProvider;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;

import org.testng.annotations.DataProvider;

import java.util.List;

public class DeviceDataProvider {

    @DataProvider(name = "deviceConfigurations", parallel = true)
    public static Object[][] getDeviceConfigurations() {

        List<DeviceConfig> configuredDevices =
                DeviceConfigProvider.getLocalDeviceConfigs();

        List<DeviceConfig> connectedDevices = new ArrayList<>();

        for (DeviceConfig device : configuredDevices) {

            if (isAndroidDeviceConnected(device.getUdid())) {
                connectedDevices.add(device);

                System.out.println(
                        "Connected device added: " + device.getDeviceName()
                );
            } else {
                System.out.println(
                        "Skipping unavailable device: " + device.getDeviceName()
                );
            }
        }

        Object[][] data = new Object[connectedDevices.size()][1];

        for (int i = 0; i < connectedDevices.size(); i++) {
            data[i][0] = connectedDevices.get(i);
        }

        return data;
    }

    private static boolean isAndroidDeviceConnected(String udid) {

        try {
            Process process = new ProcessBuilder(
                    "adb", "-s", udid, "get-state"
            ).redirectErrorStream(true).start();

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream()))) {

                String output = reader.readLine();

                return process.waitFor() == 0
                        && "device".equalsIgnoreCase(output);
            }

        } catch (Exception e) {
            return false;
        }
    }
}