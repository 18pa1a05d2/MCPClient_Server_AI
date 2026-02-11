package com.example.mcpServer;


import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class DateTimeTool {

    @Tool(description = "Get current date and time for user's time zone")
    public String getCurrentDateTime() {
        System.out.println("Get current date and time for user's time zone");
        return java.time.LocalDateTime.now().toString();
    }

    @Tool(description = "Get Current date and time for specified timezone")
    public String getCurrentDateTimeZoned(String timeZone) {
        System.out.println("Get current date and time for specified timezone");
        return java.time.ZonedDateTime.now(java.time.ZoneId.of(timeZone)).toString();
    }
}
