package com.weather.sdui.dto;

import com.weather.sdui.entity.Ad;

public record CardItemResponse(String type, Long id, String image) {

  private static final String TYPE = "CARD_TYPE";

  public static CardItemResponse from(Ad ad) {
    return new CardItemResponse(TYPE, ad.getId(), ad.getImageUrl());
  }
}
