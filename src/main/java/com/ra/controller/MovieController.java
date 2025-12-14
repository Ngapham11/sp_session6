package com.ra.controller;

import com.ra.model.dto.movie.MovieRequestDto;
import com.ra.model.dto.movie.MovieResponseDto;
import com.ra.model.dto.ResponseWrapper;
import com.ra.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movie")
public class MovieController {
    @Autowired
    private MovieService movieService;
    @GetMapping
    public ResponseEntity<?> findAll() {
        List<MovieResponseDto> movieResponseDtoList = movieService.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(ResponseWrapper.builder()
                .code(200).message("success").data(movieResponseDtoList).build());
    }
    @PostMapping
    public ResponseEntity<?> save(@RequestBody MovieRequestDto movieRequestDto) {
        MovieResponseDto movieResponseDto=movieService.create(movieRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(ResponseWrapper.builder()
                .code(200).message("success").data(movieResponseDto).build());
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@RequestBody MovieRequestDto movieRequestDto,@PathVariable Long id) {
        MovieResponseDto movieResponseDto=movieService.update(movieRequestDto,id);
        return ResponseEntity.status(HttpStatus.OK).body(ResponseWrapper.builder()
                .code(200).message("success").data(movieResponseDto).build());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        movieService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("success");
    }
}
