package com.ra.controller;

import com.ra.model.dto.ResponseWrapper;
import com.ra.model.dto.cinema.CinemaRequestDto;
import com.ra.model.dto.cinema.CinemaResponseDto;
import com.ra.model.entity.Cinema;
import com.ra.service.CinemaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cinema")
public class CinemaController {
    @Autowired
    private CinemaService cinemaService;
    @GetMapping
    public ResponseEntity<?> getCinemas(){
        List<CinemaResponseDto> cinemaResponseDtoList=cinemaService.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(ResponseWrapper.builder()
                .code(200).message("success").data(cinemaResponseDtoList).build());
    }
    @PostMapping
    public ResponseEntity<?> saveCinema(@RequestBody CinemaRequestDto cinemaRequestDto){
        CinemaResponseDto cinemaResponseDto=cinemaService.save(cinemaRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(ResponseWrapper.builder()
                .code(200).message("success").data(cinemaResponseDto).build());
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody CinemaRequestDto cinemaRequestDto){
        CinemaResponseDto cinemaResponseDto=cinemaService.update(cinemaRequestDto,id);
        return ResponseEntity.status(HttpStatus.OK).body(ResponseWrapper.builder()
                .code(200).message("success").data(cinemaResponseDto).build());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCinema(@PathVariable Long id){
        cinemaService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("success");
    }

}
