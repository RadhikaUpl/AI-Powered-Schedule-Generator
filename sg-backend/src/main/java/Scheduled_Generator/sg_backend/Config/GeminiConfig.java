package Scheduled_Generator.sg_backend.Config;

import com.google.genai.Client;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GeminiConfig
{
    @Value("${GEMINI_API_KEY}")
    private String APIKEY;

    @Bean
    public Client init()
    {
        return Client.builder().apiKey(APIKEY).build();
    }
}
