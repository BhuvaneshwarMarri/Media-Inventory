package com.sg.media_inventory.controller;

import com.sg.media_inventory.dto.CreateMediaRequest;
import com.sg.media_inventory.dto.MediaDto;
import com.sg.media_inventory.dto.UpdateMediaRequest;
import com.sg.media_inventory.enums.MediaGenre;
import com.sg.media_inventory.enums.MediaStatus;
import com.sg.media_inventory.enums.MediaType;
import com.sg.media_inventory.service.MediaService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/media")
@RequiredArgsConstructor
public class MediaController {

    private final MediaService mediaService;

    @PostMapping
    public ResponseEntity<MediaDto> createMedia(@RequestBody CreateMediaRequest request) {
        MediaDto response = mediaService.createMedia(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MediaDto> updateMedia(
            @PathVariable UUID id,
            @RequestBody UpdateMediaRequest request
    ) {
        MediaDto response = mediaService.updateMedia(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedia(@PathVariable UUID id) {
        mediaService.deleteMedia(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MediaDto> getMedia(@PathVariable UUID id) {
        MediaDto media = mediaService.getMedia(id);
        return ResponseEntity.ok(media);
    }

    @GetMapping("/search")
    public Page<MediaDto> searchMedia(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) MediaType type,
            @RequestParam(required = false) MediaStatus status,
            @RequestParam(required = false) MediaGenre genre,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "DESC") String direction,
            @RequestParam(defaultValue = "0") int page
    ) {
        return mediaService.searchMedia(
                name,
                type,
                status,
                genre,
                sortBy,
                direction,
                page
        );
    }

}
