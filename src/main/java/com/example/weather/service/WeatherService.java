package com.example.weather.service;

import com.example.weather.model.Weather;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {

    @Value("${weather.api.key}")
    private String apiKey;

    private static final String BASE_URL =
            "https://api.openweathermap.org/data/2.5/weather?q=%s&appid=%s&units=metric";

    public Weather getWeather(String city) {
        try {
            String url = String.format(BASE_URL, city, apiKey);
            RestTemplate restTemplate = new RestTemplate();
            String jsonResponse = restTemplate.getForObject(url, String.class);

            JSONObject json = new JSONObject(jsonResponse);
            String description = json.getJSONArray("weather")
                                     .getJSONObject(0)
                                     .getString("description");
            double temperature = json.getJSONObject("main").getDouble("temp");

            return new Weather(city, description, temperature);
        } catch (HttpClientErrorException e) {
            return new Weather(city, "City not found", 0.0);
        }
    }
}
