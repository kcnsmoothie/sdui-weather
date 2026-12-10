package com.weather.sdui.dto;

import com.weather.sdui.entity.Ad;
import com.weather.sdui.entity.Section;
import java.util.List;

public record AdSectionResponse(
    String type, Long id, int order, int totalCount, List<CardItemResponse> itemList) {

  public static AdSectionResponse of(Section section, List<Ad> ads) {
    List<CardItemResponse> itemList = ads.stream().map(CardItemResponse::from).toList();
    return new AdSectionResponse(
        section.getType().name(),
        section.getId(),
        section.getDisplayOrder(),
        itemList.size(),
        itemList);
  }
}
