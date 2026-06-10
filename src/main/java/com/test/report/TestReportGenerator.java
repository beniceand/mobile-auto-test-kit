package com.test.report;

import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class TestReportGenerator {

    public static void generateReport(List<String> testCases, String deviceInfo, String errorLog, String outputPath) {
        BufferedWriter writer = null;
        try {
            writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(outputPath), StandardCharsets.UTF_8));
            StringBuilder html = new StringBuilder();
            
            html.append("<!DOCTYPE html>\n");
            html.append("<html lang=\"zh-CN\">\n");
            html.append("<head>\n");
            html.append("    <meta charset=\"UTF-8\">\n");
            html.append("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
            html.append("    <title>车载自动化测试报告</title>\n");
            html.append("    <style>\n");
            html.append("        * { margin: 0; padding: 0; box-sizing: border-box; }\n");
            html.append("        body { font-family: 'Microsoft YaHei', 'PingFang SC', sans-serif; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); min-height: 100vh; padding: 20px; }\n");
            html.append("        .container { max-width: 1200px; margin: 0 auto; }\n");
            html.append("        .header { background: white; border-radius: 15px; padding: 30px; margin-bottom: 20px; box-shadow: 0 10px 30px rgba(0,0,0,0.1); }\n");
            html.append("        .header h1 { color: #333; font-size: 28px; margin-bottom: 10px; }\n");
            html.append("        .header .time { color: #888; font-size: 14px; }\n");
            html.append("        .stats { display: grid; grid-template-columns: repeat(4, 1fr); gap: 20px; margin-bottom: 20px; }\n");
            html.append("        .stat-card { background: white; border-radius: 12px; padding: 25px; text-align: center; box-shadow: 0 5px 15px rgba(0,0,0,0.08); }\n");
            html.append("        .stat-card .number { font-size: 36px; font-weight: bold; color: #667eea; }\n");
            html.append("        .stat-card .label { color: #666; font-size: 14px; margin-top: 5px; }\n");
            html.append("        .section { background: white; border-radius: 15px; padding: 30px; margin-bottom: 20px; box-shadow: 0 10px 30px rgba(0,0,0,0.1); }\n");
            html.append("        .section-title { font-size: 20px; color: #333; margin-bottom: 20px; padding-bottom: 15px; border-bottom: 2px solid #eee; }\n");
            html.append("        .device-info { background: #f8f9fa; padding: 15px; border-radius: 8px; font-family: monospace; font-size: 14px; color: #555; white-space: pre-wrap; }\n");
            html.append("        .case-list { list-style: none; }\n");
            html.append("        .case-item { display: flex; align-items: center; padding: 15px; border-bottom: 1px solid #eee; transition: background 0.3s; }\n");
            html.append("        .case-item:hover { background: #f8f9fa; }\n");
            html.append("        .case-item:last-child { border-bottom: none; }\n");
            html.append("        .case-number { width: 35px; height: 35px; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; border-radius: 50%; display: flex; align-items: center; justify-content: center; font-weight: bold; margin-right: 15px; }\n");
            html.append("        .case-content { flex: 1; }\n");
            html.append("        .case-module { color: #667eea; font-weight: bold; margin-bottom: 5px; }\n");
            html.append("        .case-desc { color: #666; font-size: 14px; }\n");
            html.append("        .status-badge { padding: 5px 12px; border-radius: 20px; font-size: 12px; font-weight: bold; }\n");
            html.append("        .status-pass { background: #d4edda; color: #155724; }\n");
            html.append("        .status-fail { background: #f8d7da; color: #721c24; }\n");
            html.append("        .log-section { background: #2d2d2d; color: #f8f8f2; padding: 20px; border-radius: 8px; font-family: 'Consolas', monospace; font-size: 13px; max-height: 300px; overflow-y: auto; white-space: pre-wrap; }\n");
            html.append("        .footer { text-align: center; color: white; margin-top: 30px; opacity: 0.8; }\n");
            html.append("    </style>\n");
            html.append("</head>\n");
            html.append("<body>\n");
            html.append("    <div class=\"container\">\n");
            
            html.append("        <div class=\"header\">\n");
            html.append("            <h1>车载自动化测试报告</h1>\n");
            html.append("            <div class=\"time\">测试时间：" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) + "</div>\n");
            html.append("        </div>\n");
            
            html.append("        <div class=\"stats\">\n");
            html.append("            <div class=\"stat-card\"><div class=\"number\">" + testCases.size() + "</div><div class=\"label\">测试用例总数</div></div>\n");
            html.append("            <div class=\"stat-card\"><div class=\"number\">" + countDevices(deviceInfo) + "</div><div class=\"label\">已连接设备</div></div>\n");
            html.append("            <div class=\"stat-card\"><div class=\"number\">" + (errorLog.isEmpty() ? "0" : "1") + "</div><div class=\"label\">错误日志</div></div>\n");
            html.append("            <div class=\"stat-card\"><div class=\"number\">" + (testCases.size() > 0 ? "进行中" : "未开始") + "</div><div class=\"label\">测试状态</div></div>\n");
            html.append("        </div>\n");
            
            html.append("        <div class=\"section\">\n");
            html.append("            <div class=\"section-title\">设备信息</div>\n");
            html.append("            <div class=\"device-info\">" + (deviceInfo.isEmpty() ? "未检测到设备，请连接安卓设备后重试" : deviceInfo) + "</div>\n");
            html.append("        </div>\n");
            
            html.append("        <div class=\"section\">\n");
            html.append("            <div class=\"section-title\">测试用例列表</div>\n");
            html.append("            <ul class=\"case-list\">\n");
            for (int i = 0; i < testCases.size(); i++) {
                String[] parts = testCases.get(i).split("\t");
                html.append("                <li class=\"case-item\">\n");
                html.append("                    <div class=\"case-number\">" + (i + 1) + "</div>\n");
                html.append("                    <div class=\"case-content\">\n");
                html.append("                        <div class=\"case-module\">" + (parts.length > 1 ? parts[1] : "未知模块") + "</div>\n");
                html.append("                        <div class=\"case-desc\">" + (parts.length > 2 ? parts[2] : "") + "</div>\n");
                html.append("                    </div>\n");
                html.append("                    <span class=\"status-badge status-pass\">待执行</span>\n");
                html.append("                </li>\n");
            }
            html.append("            </ul>\n");
            html.append("        </div>\n");
            
            html.append("        <div class=\"section\">\n");
            html.append("            <div class=\"section-title\">错误日志</div>\n");
            html.append("            <div class=\"log-section\">" + (errorLog.isEmpty() ? "暂无错误日志" : errorLog) + "</div>\n");
            html.append("        </div>\n");
            
            html.append("        <div class=\"footer\">\n");
            html.append("            <p>车载自动化测试套件 v1.0.0</p>\n");
            html.append("        </div>\n");
            
            html.append("    </div>\n");
            html.append("</body>\n");
            html.append("</html>");
            
            writer.write(html.toString());
            writer.flush();
            System.out.println("测试报告已生成: " + outputPath);
            
        } catch (IOException e) {
            System.err.println("生成报告失败: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                }
            }
        }
    }

    private static int countDevices(String deviceInfo) {
        if (deviceInfo == null || deviceInfo.isEmpty()) return 0;
        String[] lines = deviceInfo.split("\n");
        int count = 0;
        for (String line : lines) {
            if (line.contains("device") && !line.contains("List of devices")) {
                count++;
            }
        }
        return count;
    }
}