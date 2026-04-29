package com.cn.start.utils;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

/**
 * AI分析
 */
@Service
public class AiSearch {

    private Gson gson = new Gson();

    // DeepSeek API相关配置
    @Value("${deep-seek.url}")
    private String url;

    @Value("${deep-seek.token}")
    private String token;

    //发送请求
    @Resource
    private RestTemplate restTemplate;

    /**
     * 根据相关请求进行分析
     */
    public Map<String, Object> recommendJobPosition(String thing,String salary,String weekendsOff,String background,String education,String technologyStack) {
        // 1. 准备发送给AI的提示数据
        String promptData = prepareJobPromptData(thing,salary,weekendsOff,background,education,technologyStack);

        // 2. 调用DeepSeek API进行分析
        Map<String, Object> analysisResult = callDeepSeekApi(promptData);

        // 3. 返回结果
        return analysisResult;
    }

    /**
     * 准备职位推荐的提示数据
     */
    private String prepareJobPromptData(String thing,String salary,String weekendsOff,String background,String education,String technologyStack) {
        StringBuilder prompt = new StringBuilder();

        prompt.append("你是一个专业的职业顾问，请为以下求职因素提供详细的职业规划，行业分析。\n\n");
        prompt.append("期望职业: ").append(thing).append("\n\n");
        prompt.append("期望薪资: ").append(salary).append("\n\n");
        prompt.append("是否双休: ").append(weekendsOff).append("\n\n");
        prompt.append("学历: ").append(background).append("\n\n");
        prompt.append("毕业院校: ").append(education).append("\n\n");
        prompt.append("技术栈: ").append(technologyStack).append("\n\n");
        prompt.append("请按照以下格式返回JSON数据:\n");
        prompt.append("{\n");
        prompt.append("  \"jobTitle\": \"推荐的职位名称\",\n");
        prompt.append("  \"jobDescription\": \"职位的主要职责和日常工作内容\",\n");
        prompt.append("  \"requiredSkills\": [\"技能1\", \"技能2\", \"技能3\"],\n");
        prompt.append("  \"averageSalary\": \"薪资范围\",\n");
        prompt.append("  \"careerPath\": \"职业发展路径\",\n");
        prompt.append("  \"relatedPositions\": [\"相关职位1\", \"相关职位2\"]\n");
        prompt.append("}\n");

        return prompt.toString();
    }

    /**
     * 调用DeepSeek API
     */
    private Map<String, Object> callDeepSeekApi(String promptData) {
        try {
            // 构建请求体
            JsonObject requestBody = new JsonObject();
            requestBody.addProperty("model", "deepseek-chat");

            JsonArray messagesArray = new JsonArray();
            JsonObject message = new JsonObject();
            message.addProperty("role", "user");
            message.addProperty("content", promptData);
            messagesArray.add(message);

            requestBody.add("messages", messagesArray);

            // 设置请求头
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "Bearer " + token);
            headers.set("Content-Type", "application/json");

            // 发送请求
            HttpEntity<String> entity = new HttpEntity<>(requestBody.toString(), headers);
            String response = restTemplate.postForObject(url, entity, String.class);

            // 解析响应
            JsonObject jsonResponse = gson.fromJson(response, JsonObject.class);
            String aiResponse = jsonResponse.getAsJsonArray("choices")
                    .get(0).getAsJsonObject()
                    .getAsJsonObject("message")
                    .get("content").getAsString();

            // 提取JSON部分
            int startIndex = aiResponse.indexOf("{");
            int endIndex = aiResponse.lastIndexOf("}") + 1;
            String jsonPart = aiResponse.substring(startIndex, endIndex);

            // 解析为Map
            Type type = new TypeToken<Map<String, Object>>(){}.getType();
            return gson.fromJson(jsonPart, type);

        } catch (Exception e) {
            // 如果出错，返回一个包含错误信息的默认响应
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", "Failed to get AI recommendation");
            errorResponse.put("message", e.getMessage());
            return errorResponse;
        }
    }

//    @PostConstruct
//    void init() {
//        Map<String, Object> test = recommendJobPosition("软件工程师");
//        System.out.println(test);
//    }
}