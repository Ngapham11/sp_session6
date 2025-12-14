package com.ra.service;

import com.ra.model.dto.ScreenRoom.ScreenRoomRequestDto;
import com.ra.model.dto.ScreenRoom.ScreenRoomResponseDto;
import com.ra.model.entity.ScreenRoom;
import com.ra.repository.CinemaRepository;
import com.ra.repository.ScreenRoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScreenRoomService {
    @Autowired
    private ScreenRoomRepository screenRoomRepository;
    @Autowired
    private CinemaRepository cinemaRepository;
    public List<ScreenRoomResponseDto>  findAll() {
       return screenRoomRepository.findAll().stream()
               .map(this::convertToResponseDto).toList();
    }
    public ScreenRoomResponseDto findById(Long id) {
       ScreenRoom screenRoom=screenRoomRepository.findById(id).orElseThrow(() ->new RuntimeException("Khong tim thay"));
       return convertToResponseDto(screenRoom);
    }
    public ScreenRoomResponseDto save(ScreenRoomRequestDto screenRoomRequestDto) {
        return convertToResponseDto(screenRoomRepository.save(convertToScreenRoom(screenRoomRequestDto)));
    }
    public ScreenRoomResponseDto update(ScreenRoomRequestDto screenRoomRequestDto,Long id) {
        ScreenRoom screenRoom=screenRoomRepository.findById(id).orElseThrow(() ->new RuntimeException("Khong tim thay"));
        screenRoom.setName(screenRoomRequestDto.getName());
        screenRoom.setType(screenRoomRequestDto.getType());
        screenRoom.setCapacity(screenRoomRequestDto.getCapacity());
        screenRoom.setCinema(cinemaRepository.findById(screenRoomRequestDto.getCinema_id()).orElseThrow(() ->new RuntimeException("Khong tim thay")));
        return convertToResponseDto(screenRoomRepository.save(screenRoom));
    }
    public void deleteById(Long id) {
        ScreenRoom screenRoom=screenRoomRepository.findById(id).orElseThrow(() ->new RuntimeException("Khong tim thay"));
        screenRoomRepository.delete(screenRoom);
    }
    public ScreenRoomResponseDto convertToResponseDto(ScreenRoom screenRoom) {
        return ScreenRoomResponseDto.builder()
                .id(screenRoom.getId())
                .name(screenRoom.getName())
                .cinema(screenRoom.getCinema())
                .type(screenRoom.getType())
                .capacity(screenRoom.getCapacity())
                .build();
    }
    public ScreenRoom convertToScreenRoom(ScreenRoomRequestDto screenRoomRequestDto) {
        return ScreenRoom.builder()
                .capacity(screenRoomRequestDto.getCapacity())
                .name(screenRoomRequestDto.getName())
                .type(screenRoomRequestDto.getType())
                .cinema(cinemaRepository.findById(screenRoomRequestDto.getCinema_id()).orElseThrow(() ->new RuntimeException("Khong tim thay")))
                .build();
    }
}
