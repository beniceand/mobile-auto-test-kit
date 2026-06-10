package com.test.adbkit;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class AdbLogUtil {

    private static String adbPath = "adb";

    static {
        String[] possiblePaths = {
            "adb",
            System.getenv("ANDROID_HOME") != null
                ? System.getenv("ANDROID_HOME") + "\\platform-tools\\adb.exe" : null,
            System.getenv("ANDROID_SDK_ROOT") != null
                ? System.getenv("ANDROID_SDK_ROOT") + "\\platform-tools\\adb.exe" : null
        };

        for (String path : possiblePaths) {
            if (path != null && isAdbAvailable(path)) {
                adbPath = path;
                System.out.println("检测到 ADB 路径: " + adbPath);
                break;
            }
        }
    }

    private static boolean isAdbAvailable(String path) {
        try {
            Process process = Runtime.getRuntime().exec(path + " version");
            consumeStream(process.getInputStream());
            consumeStream(process.getErrorStream());
            if (!process.waitFor(3, java.util.concurrent.TimeUnit.SECONDS)) {
                process.destroyForcibly();
                return false;
            }
            return process.exitValue() == 0;
        } catch (Exception e) {
            return false;
        }
    }

    private static void consumeStream(InputStream stream) {
        try {
            byte[] buf = new byte[1024];
            while (stream.read(buf) != -1) { }
        } catch (Exception ignored) {
        }
    }

    public static String getAdbPath() {
        return adbPath;
    }

    public static String execCmd(String cmd) {
        StringBuilder out = new StringBuilder();
        StringBuilder err = new StringBuilder();
        try {
            String fullCmd = cmd.replace("adb ", adbPath + " ");
            Process process = Runtime.getRuntime().exec(fullCmd);

            Thread errThread = new Thread(() -> {
                try (BufferedReader br = new BufferedReader(
                        new InputStreamReader(process.getErrorStream(), StandardCharsets.UTF_8))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        err.append(line).append("\n");
                    }
                } catch (Exception ignored) {
                }
            });
            errThread.start();

            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = br.readLine()) != null) {
                    out.append(line).append("\n");
                }
            }

            if (!process.waitFor(5, java.util.concurrent.TimeUnit.SECONDS)) {
                process.destroyForcibly();
                out.append("命令执行超时\n");
            }

            errThread.join(2000);
        } catch (Exception e) {
            out.append("执行命令失败：").append(e.getMessage()).append("\n");
        }
        out.append(err);
        return out.toString();
    }

    public static String queryDevices() {
        return execCmd("adb devices");
    }

    public static String getErrorLog() {
        String alllog = execCmd("adb logcat -d");
        StringBuilder errorsb = new StringBuilder();
        String[] loglines = alllog.split("\n");
        for (String singleline : loglines) {
            singleline = singleline.toLowerCase();
            if (singleline.contains("error") || singleline.contains("anr") || singleline.contains("crash")) {
                errorsb.append(singleline).append("\n");
            }
        }
        return errorsb.toString();
    }
}
