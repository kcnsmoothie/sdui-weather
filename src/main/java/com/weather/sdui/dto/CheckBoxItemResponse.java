package com.weather.sdui.dto;

import com.weather.sdui.entity.Todo;

public record CheckBoxItemResponse(
    String type, Long id, String title, boolean isCheck) {

  private static final String TYPE = "CHECK_BOX";

  public static CheckBoxItemResponse from(Todo todo) {
    return new CheckBoxItemResponse(TYPE, todo.getId(), todo.getTitle(), todo.isChecked());
  }
}
