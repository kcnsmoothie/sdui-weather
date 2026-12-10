package com.weather.sdui.dto;

import com.weather.sdui.entity.Section;
import com.weather.sdui.entity.Todo;
import java.util.List;

public record TodoSectionResponse(
    String type, Long id, int order, int totalCount, List<CheckBoxItemResponse> itemList) {

  public static TodoSectionResponse of(Section section, List<Todo> todos) {
    List<CheckBoxItemResponse> itemList = todos.stream().map(CheckBoxItemResponse::from).toList();
    return new TodoSectionResponse(
        section.getType().name(),
        section.getId(),
        section.getDisplayOrder(),
        itemList.size(),
        itemList);
  }
}
