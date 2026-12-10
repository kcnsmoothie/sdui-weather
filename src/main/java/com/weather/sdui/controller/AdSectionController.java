package com.weather.sdui.controller;

import com.weather.sdui.dto.AdSectionResponse;
import com.weather.sdui.service.AdSectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/ad")
@RequiredArgsConstructor
public class AdSectionController {

  private final AdSectionService adSectionService;

  @GetMapping
  public AdSectionResponse getAdSection() {
    return adSectionService.getAdSection();
  }
}
