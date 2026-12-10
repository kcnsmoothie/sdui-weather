package com.weather.sdui.repository;

import com.weather.sdui.entity.Weather;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WeatherRepository extends JpaRepository<Weather, Long> {

  List<Weather> findAllBySectionIdOrderByDisplayOrderAsc(Long sectionId);
}
