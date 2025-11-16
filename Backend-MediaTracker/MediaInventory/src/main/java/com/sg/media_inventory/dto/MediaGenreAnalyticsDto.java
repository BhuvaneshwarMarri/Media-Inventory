package com.sg.media_inventory.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MediaGenreAnalyticsDto {
    private String genre;
    private long count;
}
