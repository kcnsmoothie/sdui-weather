package com.weather.sdui.dto;

import com.weather.sdui.entity.Weather;

public record ListItemResponse(
    String type, Long id, String day, String condition, int temperature) {

  private static final String TYPE = "LIST_ITEM";

  public static ListItemResponse from(Weather weather) {
    return new ListItemResponse(
        TYPE,
        weather.getId(),
        weather.getDayLabel(),
        weather.getWeatherCondition().name(),
        weather.getTemperature());
  }
}
