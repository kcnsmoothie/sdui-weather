package com.weather.sdui.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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

// 외부 날씨 API를 붙이기 전까지 정해진 값을 내려주기 위한 임시 엔티티
@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Weather {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(
      name = "section_id",
      nullable = false,
      foreignKey = @ForeignKey(name = "fk_weather_section"))
  private Section section;

  @Column(nullable = false, length = 10)
  private String dayLabel;

  // condition은 MySQL 예약어라 컬럼 이름을 weather_condition으로 둔다
  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 20)
  private WeatherCondition weatherCondition;

  @Column(nullable = false)
  private int temperature;

  @Column(nullable = false)
  private int displayOrder;
}
