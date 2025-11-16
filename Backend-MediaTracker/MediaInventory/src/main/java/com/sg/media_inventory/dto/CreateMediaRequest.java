package com.sg.media_inventory.dto;

import com.sg.media_inventory.enums.Animation;
import com.sg.media_inventory.enums.MediaGenre;
import com.sg.media_inventory.enums.MediaStatus;
import com.sg.media_inventory.enums.MediaType;
import lombok.Data;

import java.util.List;

@Data
public class CreateMediaRequest {

    private String name;

    private MediaType type;

    private List<MediaGenre> genre;

    private Animation isAnimated = Animation.NO;

    private Double rating = 0.0;

    private String description = "";

    private Integer totalEpisodes = 0;

    private Integer completedEpisodes = 0;

    private MediaStatus status = MediaStatus.PLANNED;

    private String imageUrl = "";

    private String otherLinks = "";
}