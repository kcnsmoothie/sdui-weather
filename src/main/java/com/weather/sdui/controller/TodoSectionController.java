package com.weather.sdui.controller;

import com.weather.sdui.dto.TodoSectionResponse;
import com.weather.sdui.service.TodoSectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/todo")
@RequiredArgsConstructor
public class TodoSectionController {

  private final TodoSectionService todoSectionService;

  @GetMapping
  public TodoSectionResponse getTodoSection() {
    return todoSectionService.getTodoSection();
  }
}
