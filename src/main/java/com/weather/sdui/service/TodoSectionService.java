package com.weather.sdui.service;

import com.weather.sdui.dto.TodoSectionResponse;
import com.weather.sdui.entity.Section;
import com.weather.sdui.entity.SectionType;
import com.weather.sdui.entity.Todo;
import com.weather.sdui.repository.SectionRepository;
import com.weather.sdui.repository.TodoRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TodoSectionService {

  private final SectionRepository sectionRepository;
  private final TodoRepository todoRepository;

  public TodoSectionResponse getTodoSection() {
    Section section = sectionRepository.findByType(SectionType.TODO_SECTION);
    List<Todo> todos = todoRepository.findAllBySectionIdOrderByDisplayOrderAsc(section.getId());
    return TodoSectionResponse.of(section, todos);
  }
}
