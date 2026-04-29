package com.cn.start.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

/**
 * Web客户端配置
 * 提供HTTP客户端相关Bean，包含超时设置
 * （这里主要用于调用deepseek的ai接口，向deepseek的接口发送请求）
 */
@Configuration
public class WebClientConfig {

    /**
     * 创建RestTemplate Bean，带有自定义的超时设置
     *
     * @return RestTemplate实例
     */
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate(clientHttpRequestFactory());
    }

    /**
     * 创建ClientHttpRequestFactory，设置连接超时和读取超时时间
     *
     * @return ClientHttpRequestFactory实例
     */
    private ClientHttpRequestFactory clientHttpRequestFactory() {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        // 设置连接超时时间（毫秒）
        factory.setConnectTimeout(180000); // 3分钟
        // 设置读取超时时间（毫秒）
        factory.setReadTimeout(300000);   // 5分钟
        return factory;
    }
}
