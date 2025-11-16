package com.sg.media_inventory.dto;

import com.sg.media_inventory.enums.Animation;
import com.sg.media_inventory.enums.MediaGenre;
import com.sg.media_inventory.enums.MediaStatus;
import com.sg.media_inventory.enums.MediaType;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class MediaDto {

    private UUID id;

    private String name;

    private MediaType type;

    private List<MediaGenre> genre;

    private Animation isAnimated;

    private Double rating;

    private String description;

    private Integer totalEpisodes;

    private Integer completedEpisodes;

    private MediaStatus status;

    private String imageUrl;

    private String otherLinks;

    // Exposing timestamps to client only if needed
    private String createdAt;

    private String updatedAt;
}
