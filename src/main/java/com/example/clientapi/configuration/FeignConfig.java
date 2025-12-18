package com.example.clientapi.configuration;

import com.fasterxml.jackson.databind.ObjectMapper;
import feign.Feign;
import feign.Logger;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;
import feign.okhttp.OkHttpClient;
import jakarta.inject.Inject;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.TimeUnit;

@Configuration
public class FeignConfig {

  private okhttp3.OkHttpClient getOkHttpClient() {
    var okHttpClient = new okhttp3.OkHttpClient.Builder();
    okHttpClient.connectTimeout(10000, TimeUnit.MILLISECONDS);
    okHttpClient.readTimeout(10000, TimeUnit.MILLISECONDS);
    return okHttpClient.build();
  }

}