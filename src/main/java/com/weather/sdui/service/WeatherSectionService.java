package com.weather.sdui.service;

import com.weather.sdui.dto.WeatherSectionResponse;
import com.weather.sdui.entity.Section;
import com.weather.sdui.entity.SectionType;
import com.weather.sdui.entity.Weather;
import com.weather.sdui.repository.SectionRepository;
import com.weather.sdui.repository.WeatherRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class WeatherSectionService {

  private final SectionRepository sectionRepository;
  private final WeatherRepository weatherRepository;

  public WeatherSectionResponse getWeatherSection() {
    Section section = sectionRepository.findByType(SectionType.LIST_SECTION);
    List<Weather> weathers =
        weatherRepository.findAllBySectionIdOrderByDisplayOrderAsc(section.getId());
    return WeatherSectionResponse.of(section, weathers);
  }
}
