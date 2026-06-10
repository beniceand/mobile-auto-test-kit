import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;

public class TestSimple {
    public static void main(String[] args) {
        try (Writer writer = new OutputStreamWriter(
                new FileOutputStream("test-output.html"), StandardCharsets.UTF_8)) {
            String html = "<!DOCTYPE html>\n"
                    + "<html lang=\"zh-CN\">\n"
                    + "<head><meta charset=\"UTF-8\"><title>测试报告</title></head>\n"
                    + "<body><h1>测试报告</h1><p>时间: " + LocalDateTime.now() + "</p></body>\n"
                    + "</html>";
            writer.write(html);
            System.out.println("报告生成成功: test-output.html");
        } catch (Exception e) {
            System.out.println("生成失败: " + e.getMessage());
        }
    }
}
