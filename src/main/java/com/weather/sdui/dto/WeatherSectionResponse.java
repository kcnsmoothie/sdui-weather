package com.weather.sdui.dto;

import com.weather.sdui.entity.Section;
import com.weather.sdui.entity.Weather;
import java.util.List;

public record WeatherSectionResponse(
    String type, Long id, int order, int totalCount, List<ListItemResponse> itemList) {

  public static WeatherSectionResponse of(Section section, List<Weather> weathers) {
    List<ListItemResponse> itemList = weathers.stream().map(ListItemResponse::from).toList();
    return new WeatherSectionResponse(
        section.getType().name(),
        section.getId(),
        section.getDisplayOrder(),
        itemList.size(),
        itemList);
  }
}
