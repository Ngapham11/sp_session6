package com.ra.model.dto.ScreenRoom;

import com.ra.model.entity.Cinema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ScreenRoomResponseDto {
    private Long id;
    private Cinema cinema;
    private String name;
    private Integer capacity;
    private String type;

}
