package com.weather.sdui.service;

import com.weather.sdui.dto.AdSectionResponse;
import com.weather.sdui.entity.Ad;
import com.weather.sdui.entity.Section;
import com.weather.sdui.entity.SectionType;
import com.weather.sdui.repository.AdRepository;
import com.weather.sdui.repository.SectionRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AdSectionService {

  private final SectionRepository sectionRepository;
  private final AdRepository adRepository;

  public AdSectionResponse getAdSection() {
    Section section = sectionRepository.findByType(SectionType.AD_SECTION);
    List<Ad> ads = adRepository.findAllBySectionIdOrderByDisplayOrderAsc(section.getId());
    return AdSectionResponse.of(section, ads);
  }
}
