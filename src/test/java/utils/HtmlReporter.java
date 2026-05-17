package utils;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class HtmlReporter {
    private BufferedWriter writer;
    private String filePath;

    public HtmlReporter(String filePath) throws IOException {
        this.filePath = filePath;
        writer = new BufferedWriter(new FileWriter(filePath));
        writer.write("<html><head><title>Test Report</title></head><body>");
        writer.write("<h1>Test Execution Report</h1>");
        writer.write("<table border='1'><tr><th>Time</th><th>Test</th><th>Status</th><th>Details</th></tr>");
    }

    public void log(String testName, String status, String details) throws IOException {
        writer.write("<tr><td>" + LocalDateTime.now() + "</td><td>" + testName + "</td><td>" + status + "</td><td>" + details + "</td></tr>");
    }

    public void close() throws IOException {
        writer.write("</table></body></html>");
        writer.close();
    }
}

