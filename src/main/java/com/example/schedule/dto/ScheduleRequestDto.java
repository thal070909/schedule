package com.example.schedule.dto;

import lombok.Getter;

@Getter // 데이터를 꺼내볼 수 있게 해줍니다.
public class ScheduleRequestDto {
    private String title;
    private String content;
    private String author;
    private String password;
}