package com.ra.service;

import com.ra.model.dto.cinema.CinemaRequestDto;
import com.ra.model.dto.cinema.CinemaResponseDto;
import com.ra.model.entity.Cinema;
import com.ra.repository.CinemaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CinemaService {
    @Autowired
    private CinemaRepository cinemaRepository;
    public CinemaResponseDto findById(Long id){
        Cinema  cinema = cinemaRepository.findById(id).orElseThrow(() ->new RuntimeException("Khong tim thay"));
        return convertToCinemaResponseDto(cinema);
    }
    public List<CinemaResponseDto> findAll(){
        return cinemaRepository.findAll().stream().map(this::convertToCinemaResponseDto).toList();
    }
    public CinemaResponseDto save(CinemaRequestDto cinemaRequestDto){
        return convertToCinemaResponseDto(cinemaRepository.save(convertToCinema(cinemaRequestDto)));
    }
    public CinemaResponseDto update(CinemaRequestDto cinemaRequestDto,Long id){
        Cinema cinema=cinemaRepository.findById(id).orElseThrow(() ->new RuntimeException("Khong tim thay"));
        cinema.setName(cinemaRequestDto.getName());
        cinema.setLocation(cinemaRequestDto.getLocation());
        cinema.setCapacity(cinemaRequestDto.getCapacity());
        return convertToCinemaResponseDto(cinemaRepository.save(cinema));
    }
    public void delete(Long id){
        cinemaRepository.deleteById(id);
    }
    public CinemaResponseDto convertToCinemaResponseDto(Cinema cinema) {
        return  CinemaResponseDto.builder()
                .capacity(cinema.getCapacity())
                .name(cinema.getName())
                .location(cinema.getLocation())
                .id(cinema.getId())
                .build();
    }
    public Cinema convertToCinema(CinemaRequestDto cinemaRequestDto) {
        return Cinema.builder().capacity(cinemaRequestDto.getCapacity())
                .name(cinemaRequestDto.getName())
                .location(cinemaRequestDto.getLocation())
                .build();
    }
}
