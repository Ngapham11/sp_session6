package com.ra.service;

import com.ra.model.dto.movie.MovieRequestDto;
import com.ra.model.dto.movie.MovieResponseDto;
import com.ra.model.entity.Movie;
import com.ra.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {
    @Autowired
    private MovieRepository movieRepository;
  public  List<MovieResponseDto> findAll(){
   return movieRepository.findAll().stream().map(this::convertToMovieResponseDto).toList();
  }
  public MovieResponseDto update(MovieRequestDto movieRequestDto,Long id) {
   Movie movie = movieRepository.findById(id).orElseThrow(() -> new RuntimeException("Khong tim thay Movie muon update"));
   movie.setTitle(movieRequestDto.getTitle());
   movie.setDescription(movieRequestDto.getDescription());
   movie.setDuration(movieRequestDto.getDuration());
   movieRepository.save(movie);
   return convertToMovieResponseDto(movie);
  }
  public MovieResponseDto create(MovieRequestDto movieRequestDto) {
      return convertToMovieResponseDto(movieRepository.save(convertToMovie(movieRequestDto))) ;
  }
  public void delete(Long id) {
      movieRepository.deleteById(id);
  }
  public MovieResponseDto findById(Long id){
      Movie movie = movieRepository.findById(id).orElseThrow(() -> new RuntimeException("Khong tim thay"));
      return convertToMovieResponseDto(movie);
  }
  public MovieResponseDto convertToMovieResponseDto(Movie movie){
      return MovieResponseDto.builder()
              .id(movie.getId())
              .title(movie.getTitle())
              .description(movie.getDescription())
              .duration(movie.getDuration())
              .build();
  }
  public Movie convertToMovie(MovieRequestDto movieRequestDto){
      return Movie.builder()
              .description(movieRequestDto.getDescription())
              .title(movieRequestDto.getTitle())
              .duration(movieRequestDto.getDuration())
              .build();
  }
}
