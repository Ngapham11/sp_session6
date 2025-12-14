package com.ra.model.dto.movie;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class MovieResponseDto {
    private Long id;
    private String title;
    private String description;
    private Integer duration;
}
