package com.example.mcpServer;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class NewsTool {

    private RestTemplate restTemplate = new RestTemplate();
    @Tool(description = "Get current news headlines for specific topic")
    public String getCurrentNewsHeadlines(String topic){
        String apiKey = "0f49f98b4b744cae97ec4a86868ff6b5";
        String url = "https://newsapi.org/v2/everything?q=" + topic+"&apiKey="+apiKey;
        String result = restTemplate.getForObject(url, String.class);
        System.out.println(result);
        return "News Headlines for "+topic + " : "+ result;

    }
}
