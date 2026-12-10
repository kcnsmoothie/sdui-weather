package com.weather.sdui.repository;

import com.weather.sdui.entity.Section;
import com.weather.sdui.entity.SectionType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SectionRepository extends JpaRepository<Section, Long> {

  Section findByType(SectionType type);
}
