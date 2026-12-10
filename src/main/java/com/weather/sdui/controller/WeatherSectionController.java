package com.weather.sdui.controller;

import com.weather.sdui.dto.WeatherSectionResponse;
import com.weather.sdui.service.WeatherSectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/weather")
@RequiredArgsConstructor
public class WeatherSectionController {

  private final WeatherSectionService weatherSectionService;

  @GetMapping
  public WeatherSectionResponse getWeatherSection() {
    return weatherSectionService.getWeatherSection();
  }
}
