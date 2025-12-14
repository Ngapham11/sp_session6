package com.ra.model.dto.ScreenRoom;

import com.ra.model.entity.Cinema;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ScreenRoomRequestDto {
    private String name;
    private Integer capacity;
    private String type;
    private Long cinema_id;
}
