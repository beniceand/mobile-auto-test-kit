package com.test.runner;

import com.test.adbkit.AdbLogUtil;
import com.test.parser.ExcelCaseParser;
import com.test.report.TestReportGenerator;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class AutoRunner {

    private static String repeat(char c, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(c);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("\n" + repeat('=', 60));
        System.out.println("🚗 车载自动化测试套件 v1.0.0");
        System.out.println(repeat('=', 60) + "\n");

        System.out.println("📱 步骤1：检测已连接安卓设备");
        System.out.println(repeat('-', 40));
        String deviceInfo = AdbLogUtil.queryDevices();
        System.out.println(deviceInfo);
        if (deviceInfo.contains("List of devices attached") && !deviceInfo.contains("device")) {
            System.out.println("⚠️ 提示：当前没有连接设备，请连接设备后重试\n");
        }

        System.out.println("\n📋 步骤2：读取Excel自动化测试用例");
        System.out.println(repeat('-', 40));
        String excelPath = "testcase.xlsx";
        List<String> testCaseList = ExcelCaseParser.readTestCase(excelPath);
        if (testCaseList.isEmpty()) {
            System.out.println("❌ 未读取到测试用例");
        } else {
            System.out.println("✅ 成功读取 " + testCaseList.size() + " 条测试用例");
            for (int i = 0; i < testCaseList.size(); i++) {
                String[] parts = testCaseList.get(i).split("\t");
                System.out.println(String.format("  [%d] %s - %s", i + 1, 
                    parts.length > 1 ? parts[1] : "未知", 
                    parts.length > 2 ? parts[2] : ""));
            }
        }

        System.out.println("\n⚠️ 步骤3：抓取设备崩溃异常日志");
        System.out.println(repeat('-', 40));
        System.out.println("⏭️ 日志抓取功能（需连接设备后启用）");
        String errorLog = "";

        System.out.println("\n📊 步骤4：生成可视化测试报告");
        System.out.println(repeat('-', 40));
        String reportPath = "test-report-" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")) + ".html";
        TestReportGenerator.generateReport(testCaseList, deviceInfo, errorLog, reportPath);

        System.out.println("\n" + repeat('=', 60));
        System.out.println("🎉 测试流程执行完成！");
        System.out.println("📖 请打开 " + reportPath + " 查看详细测试报告");
        System.out.println(repeat('=', 60));
    }
}