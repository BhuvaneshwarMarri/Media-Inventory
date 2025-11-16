package com.sg.media_inventory.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MediaTypeAnalyticsDto {
    private String type;
    private long count;
}
