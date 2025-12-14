package com.ra.controller;

import com.ra.model.dto.ResponseWrapper;
import com.ra.model.dto.ScreenRoom.ScreenRoomRequestDto;
import com.ra.model.dto.ScreenRoom.ScreenRoomResponseDto;
import com.ra.service.ScreenRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/screen_room")
public class ScreenRoomController {
    @Autowired
    private ScreenRoomService screenRoomService;
    @GetMapping
    public ResponseEntity<?>  getScreenRoom(){
        List<ScreenRoomResponseDto> screenRoomResponseDtoList=screenRoomService.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(
                ResponseWrapper.builder().code(200).message("Success").data(screenRoomResponseDtoList).build()
        );
    }
    @PostMapping
    public ResponseEntity<?> create(@RequestBody ScreenRoomRequestDto screenRoomRequestDto){
        ScreenRoomResponseDto screenRoomResponseDto=screenRoomService.save(screenRoomRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(ResponseWrapper.builder().code(200).message("Success").data(screenRoomResponseDto).build());
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ScreenRoomRequestDto screenRoomRequestDto){
        ScreenRoomResponseDto screenRoomResponseDto=screenRoomService.update(screenRoomRequestDto,id);
        return ResponseEntity.status(HttpStatus.OK).body(ResponseWrapper.builder().code(200).message("Success").data(screenRoomResponseDto).build());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        screenRoomService.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(ResponseWrapper.builder().code(200).message("Success").build());
    }
}
