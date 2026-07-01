package com.example.schedule.service;

import com.example.schedule.dto.ScheduleRequestDto;
import com.example.schedule.dto.ScheduleResponseDto;
import com.example.schedule.entity.Schedule;
import com.example.schedule.repository.ScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;

    // [Lv 1] 일정 생성
    public ScheduleResponseDto createSchedule(ScheduleRequestDto requestDto) {

        Schedule schedule = new Schedule(
                requestDto.getTitle(),
                requestDto.getContent(),
                requestDto.getAuthor(),
                requestDto.getPassword()
        );

        Schedule savedSchedule = scheduleRepository.save(schedule);

        return new ScheduleResponseDto(savedSchedule);
    }

    // 전체 일정 조회
    public List<ScheduleResponseDto> getSchedules(String author) {
        List<Schedule> scheduleList;

        if (author == null) {

            scheduleList = scheduleRepository.findAllByOrderByModifiedAtDesc();
        } else {
            scheduleList = scheduleRepository.findAllByAuthorOrderByModifiedAtDesc(author);
        }

        return scheduleList.stream()
                .map(ScheduleResponseDto::new)
                .toList();
    }


    public ScheduleResponseDto getSchedule(Long id) {

        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("선택한 일정이 존재하지 않습니다."));


        return new ScheduleResponseDto(schedule);
    }
}