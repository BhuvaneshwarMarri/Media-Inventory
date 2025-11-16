package com.sg.media_inventory.converter;

import com.sg.media_inventory.enums.MediaGenre;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Converter
public class MediaGenreListConverter implements AttributeConverter<List<MediaGenre>, String> {

    @Override
    public String convertToDatabaseColumn(List<MediaGenre> genreList) {
        if (genreList == null || genreList.isEmpty()) return "";
        return genreList.stream()
                .map(Enum::name)
                .collect(Collectors.joining(","));
    }

    @Override
    public List<MediaGenre> convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isBlank()) return List.of();
        return Arrays.stream(dbData.split(","))
                .map(MediaGenre::valueOf)
                .collect(Collectors.toList());
    }
}
