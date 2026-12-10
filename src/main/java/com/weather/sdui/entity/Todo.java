package com.weather.sdui.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Todo {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(
      name = "section_id",
      nullable = false,
      foreignKey = @ForeignKey(name = "fk_todo_section"))
  private Section section;

  @Column(nullable = false, length = 100)
  private String title;

  // ddl-auto=update는 DEFAULT 절을 만들지 않으므로 기본값을 필드 초기값으로 둔다
  @Column(nullable = false)
  private boolean isChecked = false;

  @Column(nullable = false)
  private int displayOrder;

}
