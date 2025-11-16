package com.sg.media_inventory.dto;

import com.sg.media_inventory.enums.Animation;
import com.sg.media_inventory.enums.MediaGenre;
import com.sg.media_inventory.enums.MediaStatus;
import com.sg.media_inventory.enums.MediaType;
import lombok.Data;

import java.util.List;

@Data
public class UpdateMediaRequest {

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
}
