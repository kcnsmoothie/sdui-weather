package com.weather.sdui.repository;

import com.weather.sdui.entity.Ad;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdRepository extends JpaRepository<Ad, Long> {

  List<Ad> findAllBySectionIdOrderByDisplayOrderAsc(Long sectionId);
}
