package com.weather.sdui.repository;

import com.weather.sdui.entity.Todo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, Long> {

  List<Todo> findAllBySectionIdOrderByDisplayOrderAsc(Long sectionId);
}
