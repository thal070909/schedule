package com.example.schedule.service;

import com.example.schedule.dto.ScheduleRequestDto;
import com.example.schedule.dto.ScheduleResponseDto;
import com.example.schedule.entity.Schedule;
import com.example.schedule.repository.ScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;

    public ScheduleResponseDto createSchedule(ScheduleRequestDto requestDto) {
        // 1. 요청받은 데이터로 새로운 일정(Entity) 생성
        Schedule schedule = new Schedule(
                requestDto.getTitle(),
                requestDto.getContent(),
                requestDto.getAuthor(),
                requestDto.getPassword()
        );

        // 2. DB에 일정 저장
        Schedule savedSchedule = scheduleRepository.save(schedule);

        // 3. 저장된 일정을 응답용 DTO로 변환하여 반환 (비밀번호 제외됨)
        return new ScheduleResponseDto(savedSchedule);
    }
}