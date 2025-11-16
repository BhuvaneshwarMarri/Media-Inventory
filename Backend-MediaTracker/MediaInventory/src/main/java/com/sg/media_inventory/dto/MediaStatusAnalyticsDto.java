package com.sg.media_inventory.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MediaStatusAnalyticsDto {
    private String genre;
    public long count;
}
