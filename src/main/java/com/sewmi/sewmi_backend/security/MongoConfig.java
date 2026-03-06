package com.sewmi.sewmi_backend.security;  // adjust to match your structure

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.mongodb.core.MongoTemplate;

@Configuration
public class MongoConfig {

    @Bean
    @Primary  // Ensures this overrides any auto-configured client
    public MongoClient mongoClient() {
        String uri = "mongodb+srv://sewmi:5bU4NSnCKmqLsTpy@sewmi.ku8ou9v.mongodb.net/sewmi?retryWrites=true&w=majority";
        System.out.println(">>> FORCING Atlas MongoDB URI: " + uri);  // Log to confirm it's used

        ConnectionString connectionString = new ConnectionString(uri);
        MongoClientSettings settings = MongoClientSettings.builder()
                .applyConnectionString(connectionString)
                .build();

        return MongoClients.create(settings);
    }

    @Bean
    public MongoTemplate mongoTemplate(MongoClient mongoClient) {
        return new MongoTemplate(mongoClient, "sewmi");  // database name
    }
}