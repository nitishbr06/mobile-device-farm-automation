
package com.mobilefarm.tests;

import com.mobilefarm.config.DeviceConfig;
import com.mobilefarm.config.DeviceConfigProvider;
import com.mobilefarm.config.ExecutionTarget;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.testng.annotations.DataProvider;

public class DeviceDataProvider {

    // Original provider retained for DeviceConfig-based tests.
    @DataProvider(name = "deviceConfigurations")
    public static Object[][] getDeviceConfigurations() {

        List<DeviceConfig> devices =
                DeviceConfigProvider.getLocalDeviceConfigs();


        Object[][] data = new Object[devices.size()][1];

        for (int i = 0; i < devices.size(); i++) {
            data[i][0] = devices.get(i);
        }

        return data;
    }

    // Hybrid provider for local and BrowserStack execution.
    @DataProvider(name = "executionTargets", parallel = true)
    public static Object[][] getExecutionTargets() {

        List<ExecutionTarget> configuredTargets =
                DeviceConfigProvider.getExecutionTargets();

        List<ExecutionTarget> availableTargets = new ArrayList<>();

        for (ExecutionTarget target : configuredTargets) {

            if (target.isLocal()) {

                DeviceConfig device = target.getDeviceConfig();

                if (isAndroidDeviceConnected(device.getUdid())) {
                    availableTargets.add(target);
                    System.out.println(
                            "Connected local device added: "
                                    + target.getDeviceName()
                    );
                } else {
                    System.out.println(
                            "Skipping unavailable local device: "
                                    + target.getDeviceName()
                    );
                }

            } else if (target.isBrowserStack()) {

                availableTargets.add(target);
                System.out.println(
                        "BrowserStack target added: "
                                + target.getDeviceName()
                );
            }
        }
        if (availableTargets.isEmpty()) {
            throw new IllegalStateException(
                    "No available execution targets found. "
                            + "Check local Android devices or BrowserStack configuration."
            );
        }
        Object[][] data = new Object[availableTargets.size()][1];

        for (int i = 0; i < availableTargets.size(); i++) {
            data[i][0] = availableTargets.get(i);
        }

        return data;
    }
    private static boolean isAndroidDeviceConnected(String udid) {
        Process process = null;

        try {
            process = new ProcessBuilder(
                    "adb", "-s", udid, "get-state"
            ).redirectErrorStream(true).start();

            boolean completed = process.waitFor(
                    10, TimeUnit.SECONDS
            );

            if (!completed) {
                process.destroyForcibly();
                return false;
            }

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream()))) {

                String output = reader.readLine();

                return process.exitValue() == 0
                        && "device".equalsIgnoreCase(output);
            }

        } catch (Exception e) {
            return false;
        } finally {
            if (process != null && process.isAlive()) {
                process.destroyForcibly();
            }
        }
    }
}
